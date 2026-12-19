package com.example.data.catalog

import com.example.data.model.DhikrItem
import com.example.data.model.TasbihPhrase

object BuiltInAthkarCatalog {

    val tasbihPhrases: List<TasbihPhrase> = MorningEveningAthkarData.tasbihPhrases

    val builtInAthkar: List<DhikrItem> =
        MorningEveningAthkarData.morningAthkar +
            MorningEveningAthkarData.eveningAthkar +
            PrayerSleepWakeAthkarData.afterPrayerAthkar +
            PrayerSleepWakeAthkarData.sleepAthkar +
            PrayerSleepWakeAthkarData.wakingUpAthkar +
            MosqueAblutionAthkarData.items +
            HomeFoodAthkarData.items +
            DistressGeneralAthkarData.items
}
