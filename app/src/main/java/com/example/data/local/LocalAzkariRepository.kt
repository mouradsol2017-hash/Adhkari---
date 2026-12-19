package com.example.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.CustomDhikrDoc
import com.example.data.model.CustomTasbihPhraseDoc
import com.example.data.model.DailyLogDoc
import com.example.data.model.ReminderDoc
import com.example.data.model.UserSettingsDoc
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class LocalAzkariRepository(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _settings = MutableStateFlow(loadSettings())
    private val _customAthkar = MutableStateFlow(loadCustomAthkar())
    private val _customTasbihPhrases = MutableStateFlow(loadCustomTasbihPhrases())
    private val _dailyLogs = MutableStateFlow(loadDailyLogs())
    private val _reminders = MutableStateFlow(loadReminders())

    fun observeSettings(): Flow<UserSettingsDoc> = _settings.asStateFlow()
    fun observeCustomAthkar(): Flow<List<CustomDhikrDoc>> = _customAthkar.asStateFlow()
    fun observeCustomTasbihPhrases(): Flow<List<CustomTasbihPhraseDoc>> = _customTasbihPhrases.asStateFlow()
    fun observeDailyLogs(): Flow<List<DailyLogDoc>> = _dailyLogs.asStateFlow()
    fun observeReminders(): Flow<List<ReminderDoc>> = _reminders.asStateFlow()

    fun getRemindersSnapshot(): List<ReminderDoc> = _reminders.value

    fun updateSettings(transform: (UserSettingsDoc) -> UserSettingsDoc) {
        _settings.update { current ->
            val updated = transform(current)
            saveSettings(updated)
            updated
        }
    }

    fun addCustomDhikr(
        title: String,
        arabicText: String,
        translation: String,
        targetCount: Int
    ) {
        val cleanTitle = title.trim().take(120)
        val cleanText = arabicText.trim().take(1500)
        if (cleanTitle.isEmpty() || cleanText.isEmpty()) return
        val newItem = CustomDhikrDoc(
            id = UUID.randomUUID().toString(),
            title = cleanTitle,
            arabicText = cleanText,
            translation = translation.trim().take(1500),
            category = "custom",
            targetCount = targetCount.coerceIn(1, 1000).toLong(),
            favorited = false
        )
        _customAthkar.update { list ->
            val updated = list + newItem
            saveCustomAthkar(updated)
            updated
        }
    }

    fun updateCustomDhikr(
        dhikrId: String,
        title: String,
        arabicText: String,
        translation: String,
        targetCount: Int
    ) {
        val cleanTitle = title.trim().take(120)
        val cleanText = arabicText.trim().take(1500)
        if (cleanTitle.isEmpty() || cleanText.isEmpty()) return
        _customAthkar.update { list ->
            val updated = list.map { item ->
                if (item.id == dhikrId) {
                    item.copy(
                        title = cleanTitle,
                        arabicText = cleanText,
                        translation = translation.trim().take(1500),
                        targetCount = targetCount.coerceIn(1, 1000).toLong()
                    )
                } else {
                    item
                }
            }
            saveCustomAthkar(updated)
            updated
        }
    }

    fun deleteCustomDhikr(dhikrId: String) {
        _customAthkar.update { list ->
            val updated = list.filterNot { it.id == dhikrId }
            saveCustomAthkar(updated)
            updated
        }
    }

    fun addCustomTasbihPhrase(arabic: String, note: String, defaultTarget: Int): String? {
        val cleanArabic = arabic.trim().take(240)
        if (cleanArabic.isEmpty()) return null
        val id = "custom_tasbih_${UUID.randomUUID()}"
        val phrase = CustomTasbihPhraseDoc(
            id = id,
            arabic = cleanArabic,
            note = note.trim().take(240),
            defaultTarget = defaultTarget.coerceIn(0, 100000)
        )
        _customTasbihPhrases.update { list ->
            val updated = list + phrase
            saveCustomTasbihPhrases(updated)
            updated
        }
        return id
    }

    fun deleteCustomTasbihPhrase(phraseId: String) {
        _customTasbihPhrases.update { list ->
            val updated = list.filterNot { it.id == phraseId }
            saveCustomTasbihPhrases(updated)
            updated
        }
    }

    fun recordDailyProgress(
        dateKey: String,
        addAthkarCount: Long = 0L,
        addTasbihCount: Long = 0L,
        completedDhikrId: String? = null,
        completedCategoryId: String? = null
    ) {
        _dailyLogs.update { list ->
            val existing = list.firstOrNull { it.dateKey == dateKey }
            val updatedLog = if (existing == null) {
                DailyLogDoc(
                    id = dateKey,
                    dateKey = dateKey,
                    athkarCompletedCount = addAthkarCount.coerceIn(0L, 10000L),
                    tasbihCount = addTasbihCount.coerceIn(0L, 1000000L),
                    completedDhikrIds = if (completedDhikrId != null) listOf(completedDhikrId) else emptyList(),
                    completedCategories = if (completedCategoryId != null) listOf(completedCategoryId) else emptyList()
                )
            } else {
                val newDhikrIds = if (completedDhikrId != null && !existing.completedDhikrIds.contains(completedDhikrId)) {
                    (existing.completedDhikrIds + completedDhikrId).take(200)
                } else existing.completedDhikrIds

                val newCats = if (completedCategoryId != null && !existing.completedCategories.contains(completedCategoryId)) {
                    (existing.completedCategories + completedCategoryId).take(20)
                } else existing.completedCategories

                existing.copy(
                    athkarCompletedCount = (existing.athkarCompletedCount + addAthkarCount).coerceIn(0L, 10000L),
                    tasbihCount = (existing.tasbihCount + addTasbihCount).coerceIn(0L, 1000000L),
                    completedDhikrIds = newDhikrIds,
                    completedCategories = newCats
                )
            }
            val updated = list.filterNot { it.dateKey == dateKey } + updatedLog
            saveDailyLogs(updated)
            updated
        }
    }

    fun addReminder(
        title: String,
        categoryId: String,
        hour: Int,
        minute: Int,
        repeatDays: List<Long> = listOf(1L, 2L, 3L, 4L, 5L, 6L, 7L)
    ) {
        val cleanTitle = title.trim().take(100)
        if (cleanTitle.isEmpty()) return
        val safeDays = repeatDays.filter { it in 1L..7L }.distinct().ifEmpty { listOf(1L, 2L, 3L, 4L, 5L, 6L, 7L) }
        val newReminder = ReminderDoc(
            id = UUID.randomUUID().toString(),
            title = cleanTitle,
            categoryId = categoryId.take(40),
            hour = hour.coerceIn(0, 23).toLong(),
            minute = minute.coerceIn(0, 59).toLong(),
            enabled = true,
            repeatDays = safeDays
        )
        _reminders.update { list ->
            val updated = list + newReminder
            saveReminders(updated)
            updated
        }
    }

    fun toggleReminder(reminderId: String, enabled: Boolean) {
        _reminders.update { list ->
            val updated = list.map { if (it.id == reminderId) it.copy(enabled = enabled) else it }
            saveReminders(updated)
            updated
        }
    }

    fun deleteReminder(reminderId: String) {
        _reminders.update { list ->
            val updated = list.filterNot { it.id == reminderId }
            saveReminders(updated)
            updated
        }
    }

    // --- FULL DEVICE BACKUP EXPORT & RESTORE ---

    fun exportFullBackupJson(): String {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        return JSONObject().apply {
            put("app", "Azkari")
            put("version", 2)
            put("exportedAt", today)
            put("settings", settingsToJson(_settings.value))
            put("customAthkar", customAthkarToJson(_customAthkar.value))
            put("customTasbihPhrases", customTasbihToJson(_customTasbihPhrases.value))
            put("dailyLogs", dailyLogsToJson(_dailyLogs.value))
            put("reminders", remindersToJson(_reminders.value))
        }.toString(2)
    }

    fun importFullBackupJson(rawJson: String): Result<Unit> {
        return try {
            val root = JSONObject(rawJson)
            if (root.optString("app") != "Azkari") {
                return Result.failure(IllegalArgumentException("Invalid Azkari backup file"))
            }

            val settingsObj = root.optJSONObject("settings") ?: root
            val parsedSettings = parseSettings(settingsObj)
            val parsedCustomAthkar = root.optJSONArray("customAthkar")?.let { parseCustomAthkar(it) } ?: emptyList()
            val parsedCustomTasbih = root.optJSONArray("customTasbihPhrases")?.let { parseCustomTasbihPhrases(it) } ?: emptyList()
            val parsedLogs = root.optJSONArray("dailyLogs")?.let { parseDailyLogs(it) } ?: emptyList()
            val parsedReminders = root.optJSONArray("reminders")?.let { parseReminders(it) } ?: emptyList()

            _settings.value = parsedSettings
            saveSettings(parsedSettings)

            _customAthkar.value = parsedCustomAthkar
            saveCustomAthkar(parsedCustomAthkar)

            _customTasbihPhrases.value = parsedCustomTasbih
            saveCustomTasbihPhrases(parsedCustomTasbih)

            _dailyLogs.value = parsedLogs
            saveDailyLogs(parsedLogs)

            _reminders.value = parsedReminders
            saveReminders(parsedReminders)

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // --- JSON SERIALIZATION ---

    private fun loadSettings(): UserSettingsDoc {
        val raw = prefs.getString(KEY_SETTINGS, null) ?: return UserSettingsDoc()
        return try {
            parseSettings(JSONObject(raw))
        } catch (_: Exception) {
            UserSettingsDoc()
        }
    }

    private fun parseSettings(obj: JSONObject): UserSettingsDoc {
        val favArray = obj.optJSONArray("favoriteIds") ?: JSONArray()
        val favs = (0 until favArray.length()).mapNotNull { idx ->
            favArray.optString(idx).takeIf { it.isNotBlank() }
        }.take(200)
        val lang = obj.optString("languageCode", "ar").let { if (it in listOf("ar", "en", "fr")) it else "ar" }
        val theme = obj.optString("themeMode", "system").let { if (it in listOf("system", "light", "dark")) it else "system" }
        val palette = obj.optString("themePalette", "emerald_gold").let { code ->
            if (code in listOf(
                    "emerald_gold",
                    "makkah_night",
                    "andalusian_sapphire",
                    "madinah_olive",
                    "damascus_rose",
                    "desert_sand"
                )
            ) code else "emerald_gold"
        }
        val scale = obj.optString("fontScale", "medium").let { if (it in listOf("small", "medium", "large", "xlarge")) it else "medium" }
        return UserSettingsDoc(
            id = "main",
            languageCode = lang,
            themeMode = theme,
            themePalette = palette,
            fontScale = scale,
            hapticEnabled = obj.optBoolean("hapticEnabled", true),
            soundEnabled = obj.optBoolean("soundEnabled", true),
            keepScreenOn = obj.optBoolean("keepScreenOn", true),
            autoAdvanceReader = obj.optBoolean("autoAdvanceReader", true),
            favoriteIds = favs,
            tasbihTarget = obj.optLong("tasbihTarget", 33L).coerceIn(0L, 100000L),
            tasbihPhraseId = obj.optString("tasbihPhraseId", "subhanallah").ifBlank { "subhanallah" },
            tasbihCurrentCount = obj.optLong("tasbihCurrentCount", 0L).coerceAtLeast(0L),
            tasbihRoundCount = obj.optLong("tasbihRoundCount", 0L).coerceAtLeast(0L),
            tasbihTotalLifetime = obj.optLong("tasbihTotalLifetime", 0L).coerceAtLeast(0L)
        )
    }

    private fun settingsToJson(s: UserSettingsDoc): JSONObject = JSONObject().apply {
        put("languageCode", s.languageCode)
        put("themeMode", s.themeMode)
        put("themePalette", s.themePalette)
        put("fontScale", s.fontScale)
        put("hapticEnabled", s.hapticEnabled)
        put("soundEnabled", s.soundEnabled)
        put("keepScreenOn", s.keepScreenOn)
        put("autoAdvanceReader", s.autoAdvanceReader)
        put("favoriteIds", JSONArray(s.favoriteIds))
        put("tasbihTarget", s.tasbihTarget)
        put("tasbihPhraseId", s.tasbihPhraseId)
        put("tasbihCurrentCount", s.tasbihCurrentCount)
        put("tasbihRoundCount", s.tasbihRoundCount)
        put("tasbihTotalLifetime", s.tasbihTotalLifetime)
    }

    private fun saveSettings(s: UserSettingsDoc) {
        prefs.edit().putString(KEY_SETTINGS, settingsToJson(s).toString()).apply()
    }

    private fun loadCustomAthkar(): List<CustomDhikrDoc> {
        val raw = prefs.getString(KEY_CUSTOM_ATHKAR, null) ?: return emptyList()
        return try {
            parseCustomAthkar(JSONArray(raw))
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun parseCustomAthkar(arr: JSONArray): List<CustomDhikrDoc> =
        (0 until arr.length()).mapNotNull { idx ->
            val o = arr.optJSONObject(idx) ?: return@mapNotNull null
            val title = o.optString("title").take(120)
            val text = o.optString("arabicText").take(1500)
            if (title.isBlank() || text.isBlank()) return@mapNotNull null
            CustomDhikrDoc(
                id = o.optString("id").ifBlank { UUID.randomUUID().toString() },
                title = title,
                arabicText = text,
                translation = o.optString("translation").take(1500),
                category = o.optString("category", "custom"),
                targetCount = o.optLong("targetCount", 1L).coerceIn(1L, 1000L),
                favorited = o.optBoolean("favorited", false)
            )
        }

    private fun customAthkarToJson(items: List<CustomDhikrDoc>): JSONArray = JSONArray().apply {
        items.forEach { d ->
            put(
                JSONObject().apply {
                    put("id", d.id)
                    put("title", d.title)
                    put("arabicText", d.arabicText)
                    put("translation", d.translation)
                    put("category", d.category)
                    put("targetCount", d.targetCount)
                    put("favorited", d.favorited)
                }
            )
        }
    }

    private fun saveCustomAthkar(items: List<CustomDhikrDoc>) {
        prefs.edit().putString(KEY_CUSTOM_ATHKAR, customAthkarToJson(items).toString()).apply()
    }

    private fun loadCustomTasbihPhrases(): List<CustomTasbihPhraseDoc> {
        val raw = prefs.getString(KEY_CUSTOM_TASBIH, null) ?: return emptyList()
        return try {
            parseCustomTasbihPhrases(JSONArray(raw))
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun parseCustomTasbihPhrases(arr: JSONArray): List<CustomTasbihPhraseDoc> =
        (0 until arr.length()).mapNotNull { idx ->
            val o = arr.optJSONObject(idx) ?: return@mapNotNull null
            val arabic = o.optString("arabic").take(240)
            if (arabic.isBlank()) return@mapNotNull null
            CustomTasbihPhraseDoc(
                id = o.optString("id").ifBlank { "custom_tasbih_${UUID.randomUUID()}" },
                arabic = arabic,
                note = o.optString("note").take(240),
                defaultTarget = o.optInt("defaultTarget", 33).coerceIn(0, 100000)
            )
        }

    private fun customTasbihToJson(items: List<CustomTasbihPhraseDoc>): JSONArray = JSONArray().apply {
        items.forEach { p ->
            put(
                JSONObject().apply {
                    put("id", p.id)
                    put("arabic", p.arabic)
                    put("note", p.note)
                    put("defaultTarget", p.defaultTarget)
                }
            )
        }
    }

    private fun saveCustomTasbihPhrases(items: List<CustomTasbihPhraseDoc>) {
        prefs.edit().putString(KEY_CUSTOM_TASBIH, customTasbihToJson(items).toString()).apply()
    }

    private fun loadDailyLogs(): List<DailyLogDoc> {
        val raw = prefs.getString(KEY_DAILY_LOGS, null) ?: return emptyList()
        return try {
            parseDailyLogs(JSONArray(raw))
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun parseDailyLogs(arr: JSONArray): List<DailyLogDoc> =
        (0 until arr.length()).mapNotNull { idx ->
            val o = arr.optJSONObject(idx) ?: return@mapNotNull null
            val dateKey = o.optString("dateKey")
            if (dateKey.isBlank()) return@mapNotNull null
            val idsArr = o.optJSONArray("completedDhikrIds") ?: JSONArray()
            val catsArr = o.optJSONArray("completedCategories") ?: JSONArray()
            DailyLogDoc(
                id = dateKey,
                dateKey = dateKey,
                athkarCompletedCount = o.optLong("athkarCompletedCount", 0L).coerceAtLeast(0L),
                tasbihCount = o.optLong("tasbihCount", 0L).coerceAtLeast(0L),
                completedDhikrIds = (0 until idsArr.length()).mapNotNull { idsArr.optString(it).takeIf { s -> s.isNotBlank() } },
                completedCategories = (0 until catsArr.length()).mapNotNull { catsArr.optString(it).takeIf { s -> s.isNotBlank() } }
            )
        }

    private fun dailyLogsToJson(logs: List<DailyLogDoc>): JSONArray = JSONArray().apply {
        logs.forEach { log ->
            put(
                JSONObject().apply {
                    put("dateKey", log.dateKey)
                    put("athkarCompletedCount", log.athkarCompletedCount)
                    put("tasbihCount", log.tasbihCount)
                    put("completedDhikrIds", JSONArray(log.completedDhikrIds))
                    put("completedCategories", JSONArray(log.completedCategories))
                }
            )
        }
    }

    private fun saveDailyLogs(logs: List<DailyLogDoc>) {
        prefs.edit().putString(KEY_DAILY_LOGS, dailyLogsToJson(logs).toString()).apply()
    }

    private fun loadReminders(): List<ReminderDoc> {
        val raw = prefs.getString(KEY_REMINDERS, null) ?: return emptyList()
        return try {
            parseReminders(JSONArray(raw))
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun parseReminders(arr: JSONArray): List<ReminderDoc> =
        (0 until arr.length()).mapNotNull { idx ->
            val o = arr.optJSONObject(idx) ?: return@mapNotNull null
            val title = o.optString("title").take(100)
            if (title.isBlank()) return@mapNotNull null
            val daysArr = o.optJSONArray("repeatDays") ?: JSONArray()
            val days = (0 until daysArr.length()).map { daysArr.optLong(it, 1L) }
                .filter { it in 1L..7L }
                .ifEmpty { listOf(1L, 2L, 3L, 4L, 5L, 6L, 7L) }
            ReminderDoc(
                id = o.optString("id").ifBlank { UUID.randomUUID().toString() },
                title = title,
                categoryId = o.optString("categoryId", "morning"),
                hour = o.optLong("hour", 6L).coerceIn(0L, 23L),
                minute = o.optLong("minute", 30L).coerceIn(0L, 59L),
                enabled = o.optBoolean("enabled", true),
                repeatDays = days
            )
        }

    private fun remindersToJson(reminders: List<ReminderDoc>): JSONArray = JSONArray().apply {
        reminders.forEach { r ->
            put(
                JSONObject().apply {
                    put("id", r.id)
                    put("title", r.title)
                    put("categoryId", r.categoryId)
                    put("hour", r.hour)
                    put("minute", r.minute)
                    put("enabled", r.enabled)
                    put("repeatDays", JSONArray(r.repeatDays))
                }
            )
        }
    }

    private fun saveReminders(reminders: List<ReminderDoc>) {
        prefs.edit().putString(KEY_REMINDERS, remindersToJson(reminders).toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "azkari_local_store"
        private const val KEY_SETTINGS = "settings_json"
        private const val KEY_CUSTOM_ATHKAR = "custom_athkar_json"
        private const val KEY_CUSTOM_TASBIH = "custom_tasbih_json"
        private const val KEY_DAILY_LOGS = "daily_logs_json"
        private const val KEY_REMINDERS = "reminders_json"
    }
}
