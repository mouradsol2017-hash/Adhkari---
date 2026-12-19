package com.example.data.catalog

import com.example.data.model.DhikrCategory
import com.example.data.model.DhikrItem

internal object MosqueAblutionAthkarData {

    val items: List<DhikrItem> = listOf(
        // Mosque & Adhan
        DhikrItem(
            id = "mosque_going",
            category = DhikrCategory.MOSQUE,
            titleAr = "دعاء الذهاب إلى المسجد",
            titleEn = "Heading to Prayer",
            titleFr = "Vers la mosquée",
            arabicText = "اللَّهُمَّ اجْعَلْ فِي قَلْبِي نُورًا، وَفِي لِسَانِي نُورًا، وَاجْعَلْ فِي سَمْعِي نُورًا، وَاجْعَلْ فِي بَصَرِي نُورًا، وَاجْعَلْ مِنْ خَلْفِي نُورًا، وَمِنْ أَمَامِي نُورًا، وَاجْعَلْ مِنْ فَوْقِي نُورًا، وَمِنْ تَحْتِي نُورًا، اللَّهُمَّ أَعْطِنِي نُورًا.",
            transliteration = "Allahummaj-'al fi qalbi nuran...",
            translationEn = "Asking Allah to fill the heart, speech, senses, and surroundings with guidance and light.",
            translationFr = "Demander à Allah d'illuminer le cœur, la parole et les sens.",
            virtueAr = "دعاء نور القلب والجوارح عند التوجه للصلاة.",
            virtueEn = "Recited on the way to the mosque.",
            virtueFr = "Récité en chemin vers la mosquée.",
            targetCount = 1
        ),
        DhikrItem(
            id = "mosque_enter",
            category = DhikrCategory.MOSQUE,
            titleAr = "دعاء دخول المسجد",
            titleEn = "Entering the Mosque",
            titleFr = "Entrée à la mosquée",
            arabicText = "بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَىٰ رَسُولِ اللَّهِ، اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ.",
            transliteration = "Bismillahi was-salatu was-salamu 'ala Rasulillah, Allahummaf-tah li abwaba rahmatik.",
            translationEn = "Invoking Allah's name, sending peace on the Messenger, and asking for His gates of mercy.",
            translationFr = "Évoquer Allah, saluer le Prophète et demander les portes de Sa miséricorde.",
            virtueAr = "يُقال عند الدخول بالقدم اليمنى.",
            virtueEn = "Said upon stepping inside.",
            virtueFr = "Dit en entrant dans la mosquée.",
            targetCount = 1
        ),
        DhikrItem(
            id = "mosque_leave",
            category = DhikrCategory.MOSQUE,
            titleAr = "دعاء الخروج من المسجد",
            titleEn = "Exiting the Mosque",
            titleFr = "Sortie de la mosquée",
            arabicText = "بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَىٰ رَسُولِ اللَّهِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ، اللَّهُمَّ اعْصِمْنِي مِنَ الشَّيْطَانِ الرَّجِيمِ.",
            transliteration = "Allahumma inni as'aluka min fadlik...",
            translationEn = "Asking Allah for His bounty and protection upon leaving the house of worship.",
            translationFr = "Demander la grâce et la protection d'Allah en sortant.",
            virtueAr = "يُقال عند الخروج بالقدم اليسرى.",
            virtueEn = "Said upon exiting.",
            virtueFr = "Dit en sortant.",
            targetCount = 1
        ),
        DhikrItem(
            id = "mosque_adhan",
            category = DhikrCategory.MOSQUE,
            titleAr = "الدعاء بعد الأذان",
            titleEn = "After the Call to Prayer",
            titleFr = "Après l'appel à la prière",
            arabicText = "اللَّهُمَّ رَبَّ هَٰذِهِ الدَّعْوَةِ التَّامَّةِ، وَالصَّلَاةِ الْقَائِمَةِ، آتِ مُحَمَّدًا الْوَسِيلَةَ وَالْفَضِيلَةَ، وَابْعَثْهُ مَقَامًا مَحْمُودًا الَّذِي وَعَدْتَهُ.",
            transliteration = "Allahumma Rabba hadhihid-da'watit-tammah...",
            translationEn = "Supplicating after the Adhan for the Prophet's honored station and intercession.",
            translationFr = "Invocation après l'Adhan pour le rang élevé du Prophète.",
            virtueAr = "من قالها حين يسمع النداء حلت له شفاعة النبي ﷺ يوم القيامة.",
            virtueEn = "Brings the Prophet's intercession on the Day of Judgment.",
            virtueFr = "Apporte l'intercession du Prophète.",
            targetCount = 1
        ),
        // Ablution & Restroom
        DhikrItem(
            id = "ablution_start",
            category = DhikrCategory.ABLUTION,
            titleAr = "الذكر قبل الوضوء",
            titleEn = "Starting Ablution",
            titleFr = "Début des ablutions",
            arabicText = "بِسْمِ اللَّهِ.",
            transliteration = "Bismillah.",
            translationEn = "Beginning purification in Allah's name.",
            translationFr = "Commencer les ablutions au nom d'Allah.",
            virtueAr = "التسمية عند بدء الوضوء.",
            virtueEn = "Mentioned before washing.",
            virtueFr = "Prononcé avant les ablutions.",
            targetCount = 1
        ),
        DhikrItem(
            id = "ablution_end",
            category = DhikrCategory.ABLUTION,
            titleAr = "الذكر بعد الفراغ من الوضوء",
            titleEn = "Finishing Ablution",
            titleFr = "Fin des ablutions",
            arabicText = "أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ.",
            transliteration = "Ashhadu an la ilaha illallah... Allahummaj-'alni minat-tawwabin...",
            translationEn = "Affirming faith and asking to be counted among the repentant and pure.",
            translationFr = "Attester de l'unicité d'Allah et demander la purification.",
            virtueAr = "فُتحت له أبواب الجنة الثمانية يدخل من أيها شاء.",
            virtueEn = "Opens all eight gates of Paradise.",
            virtueFr = "Ouvre les huit portes du Paradis.",
            targetCount = 1
        ),
        DhikrItem(
            id = "restroom_enter",
            category = DhikrCategory.ABLUTION,
            titleAr = "دعاء دخول الخلاء",
            titleEn = "Before Entering Restroom",
            titleFr = "Entrée aux toilettes",
            arabicText = "بِسْمِ اللَّهِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ.",
            transliteration = "Bismillah, Allahumma inni a'udhu bika minal-khubuthi wal-khaba'ith.",
            translationEn = "Seeking Allah's shield from harm and impurity.",
            translationFr = "Chercher refuge auprès d'Allah contre toute impureté.",
            virtueAr = "يُقال قبل الدخول.",
            virtueEn = "Said prior to entering.",
            virtueFr = "Dit avant d'entrer.",
            targetCount = 1
        ),
        DhikrItem(
            id = "restroom_leave",
            category = DhikrCategory.ABLUTION,
            titleAr = "دعاء الخروج من الخلاء",
            titleEn = "Exiting Restroom",
            titleFr = "Sortie des toilettes",
            arabicText = "غُفْرَانَكَ.",
            transliteration = "Ghufranak.",
            translationEn = "Asking Allah for forgiveness.",
            translationFr = "Demander pardon à Allah.",
            virtueAr = "يُقال عند الخروج.",
            virtueEn = "Said upon leaving.",
            virtueFr = "Dit en sortant.",
            targetCount = 1
        )
    )
}
