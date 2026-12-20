package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.catalog.BuiltInAthkarCatalog
import com.example.data.local.LocalAzkariRepository
import com.example.data.model.DhikrCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class LocalAzkariRepositoryTest {

    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences("azkari_local_store", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
    }

    @Test
    fun `built in athkar catalog covers all hisn al-muslim categories and unique ids`() {
        val expectedCategories = listOf(
            DhikrCategory.MORNING,
            DhikrCategory.EVENING,
            DhikrCategory.PRAYER_SALAH,
            DhikrCategory.AFTER_PRAYER,
            DhikrCategory.SLEEP,
            DhikrCategory.WAKING_UP,
            DhikrCategory.MOSQUE,
            DhikrCategory.ABLUTION,
            DhikrCategory.HOME_TRAVEL,
            DhikrCategory.FOOD,
            DhikrCategory.WEATHER_NATURE,
            DhikrCategory.SOCIAL_FAMILY,
            DhikrCategory.SICKNESS_JANAZAH,
            DhikrCategory.DISTRESS,
            DhikrCategory.HAJJ_UMRAH,
            DhikrCategory.GENERAL
        )
        expectedCategories.forEach { cat ->
            assertTrue(
                "Expected items for category ${cat.id}",
                BuiltInAthkarCatalog.builtInAthkar.any { it.category == cat }
            )
        }
        val ids = BuiltInAthkarCatalog.builtInAthkar.map { it.id }
        assertEquals("All built-in dhikr IDs must be unique", ids.size, ids.toSet().size)
        assertTrue(BuiltInAthkarCatalog.builtInAthkar.size >= 115)
        assertTrue(BuiltInAthkarCatalog.tasbihPhrases.size >= 18)
        assertTrue(BuiltInAthkarCatalog.tasbihPhrases.any { it.defaultTarget == 0 })
    }

    @Test
    fun `custom dhikr add update and delete persist accurately`() = runBlocking {
        val repo = LocalAzkariRepository(context)
        repo.addCustomDhikr(
            title = "دعاء السفر",
            arabicText = "سبحان الذي سخر لنا هذا",
            translation = "Glory to Him who subjected this to us",
            targetCount = 3
        )

        val added = repo.observeCustomAthkar().first()
        assertEquals(1, added.size)
        val itemId = added.first().id
        assertEquals(3L, added.first().targetCount)

        repo.updateCustomDhikr(
            dhikrId = itemId,
            title = "دعاء الركوب",
            arabicText = "بسم الله الحمد لله",
            translation = "In the name of Allah",
            targetCount = 5
        )
        val updated = repo.observeCustomAthkar().first().first()
        assertEquals("دعاء الركوب", updated.title)
        assertEquals("بسم الله الحمد لله", updated.arabicText)
        assertEquals(5L, updated.targetCount)

        repo.deleteCustomDhikr(itemId)
        assertTrue(repo.observeCustomAthkar().first().isEmpty())
    }

    @Test
    fun `custom tasbih phrases validate input including open mode and persist`() = runBlocking {
        val repo = LocalAzkariRepository(context)
        assertNull(repo.addCustomTasbihPhrase("   ", "blank", 33))

        val id = repo.addCustomTasbihPhrase("لا حول ولا قوة إلا بالله", "Treasure of Paradise", 0)
        assertNotNull(id)

        val list = repo.observeCustomTasbihPhrases().first()
        assertEquals(1, list.size)
        assertEquals(0, list.first().defaultTarget)

        repo.deleteCustomTasbihPhrase(id!!)
        assertTrue(repo.observeCustomTasbihPhrases().first().isEmpty())
    }

    @Test
    fun `reminders normalize repeatDays and support toggle and delete`() = runBlocking {
        val repo = LocalAzkariRepository(context)
        repo.addReminder(
            title = "أذكار الصباح",
            categoryId = "morning",
            hour = 6,
            minute = 15,
            repeatDays = listOf(1L, 1L, 5L, 99L)
        )

        val reminders = repo.getRemindersSnapshot()
        assertEquals(1, reminders.size)
        assertEquals(listOf(1L, 5L), reminders.first().repeatDays)
        assertTrue(reminders.first().enabled)

        repo.toggleReminder(reminders.first().id, false)
        assertFalse(repo.getRemindersSnapshot().first().enabled)

        repo.deleteReminder(reminders.first().id)
        assertTrue(repo.getRemindersSnapshot().isEmpty())
    }

    @Test
    fun `full backup export and import restores themePalette, open tasbih, and all data`() = runBlocking {
        val sourceRepo = LocalAzkariRepository(context)
        sourceRepo.updateSettings {
            it.copy(
                languageCode = "en",
                themeMode = "dark",
                themePalette = "makkah_night",
                fontScale = "large",
                hapticEnabled = false,
                soundEnabled = false,
                keepScreenOn = false,
                autoAdvanceReader = false,
                favoriteIds = listOf("morning_kursi"),
                tasbihTarget = 0L,
                tasbihCurrentCount = 250L,
                tasbihRoundCount = 4L,
                tasbihTotalLifetime = 420L
            )
        }
        sourceRepo.addCustomDhikr("Custom Dua", "ربنا آتنا في الدنيا حسنة", "Our Lord grant us good", 7)
        sourceRepo.addCustomTasbihPhrase("حسبي الله", "Sufficient is Allah", 0)
        sourceRepo.recordDailyProgress("2026-12-19", addAthkarCount = 3L, addTasbihCount = 99L, completedDhikrId = "morning_kursi", completedCategoryId = "morning")
        sourceRepo.addReminder("Evening", "evening", 17, 30, listOf(2L, 4L))

        val backupJson = sourceRepo.exportFullBackupJson()

        context.getSharedPreferences("azkari_local_store", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()

        val restoredRepo = LocalAzkariRepository(context)
        assertTrue(restoredRepo.importFullBackupJson(backupJson).isSuccess)

        val settings = restoredRepo.observeSettings().first()
        assertEquals("en", settings.languageCode)
        assertEquals("dark", settings.themeMode)
        assertEquals("makkah_night", settings.themePalette)
        assertEquals(0L, settings.tasbihTarget)
        assertEquals(250L, settings.tasbihCurrentCount)
        assertEquals(false, settings.soundEnabled)
        assertEquals(false, settings.keepScreenOn)
        assertEquals(4L, settings.tasbihRoundCount)
        assertEquals(420L, settings.tasbihTotalLifetime)
        assertEquals(listOf("morning_kursi"), settings.favoriteIds)
        assertEquals(1, restoredRepo.observeCustomAthkar().first().size)
        assertEquals(1, restoredRepo.observeCustomTasbihPhrases().first().size)
        assertEquals(1, restoredRepo.observeDailyLogs().first().size)
        assertEquals(listOf(2L, 4L), restoredRepo.getRemindersSnapshot().first().repeatDays)

        assertTrue(restoredRepo.importFullBackupJson("""{"app":"OtherApp"}""").isFailure)
        assertTrue(restoredRepo.importFullBackupJson("not-json").isFailure)
    }
}
