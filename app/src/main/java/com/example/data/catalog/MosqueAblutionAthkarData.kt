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
        DhikrItem(
            id = "mosque_adhan_reply",
            category = DhikrCategory.MOSQUE,
            titleAr = "الذكر عند سماع الأذان",
            titleEn = "Responding to the Adhan",
            titleFr = "Répondre à l'appel à la prière (Adhan)",
            arabicText = "يقول مثل ما يقول المؤذن، إلا في «حَيَّ عَلَى الصَّلَاةِ» و«حَيَّ عَلَى الْفَلَاحِ» فيقول:\nلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ.\n\nثم يقول بعده: وَأَنَا أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، رَضِيتُ بِاللَّهِ رَبًّا، وَبِمُحَمَّدٍ رَسُولًا، وَبِالْإِسْلَامِ دِينًا.",
            transliteration = "La hawla wa la quwwata illa billah... Raditu billahi Rabban wa bi-Muhammadin Rasulan wa bil-Islami dina.",
            translationEn = "Repeat after the Mu'adhdhin except at Hayya 'alas-Salah / Hayya 'alal-Falah where you say La hawla wa la quwwata illa billah, then affirm the Shahadah and contentment with Allah.",
            translationFr = "Répéter après le muezzin sauf aux appels où l'on dit La hawla wa la quwwata illa billah, puis témoigner de la foi.",
            virtueAr = "من قالها بصدق حين يسمع المؤذن غفر الله له ذنبه.",
            virtueEn = "Forgives sins when answered sincerely (Sahih Muslim).",
            virtueFr = "Efface les péchés lorsqu'on répond sincèrement (Sahih Muslim).",
            targetCount = 1
        ),
        DhikrItem(
            id = "mosque_adhan_between",
            category = DhikrCategory.MOSQUE,
            titleAr = "الصلاة على النبي والدعاء بين الأذان والإقامة",
            titleEn = "Supplicating Between Adhan & Iqamah",
            titleFr = "Invocation entre l'Adhan et l'Iqama",
            arabicText = "اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ... ثم يدعو بما شاء من خير الدنيا والآخرة.",
            transliteration = "Allahumma salli 'ala Muhammadin wa 'ala ali Muhammad...",
            translationEn = "Send blessings upon the Prophet after answering the Adhan, then supplicate freely before the Iqamah.",
            translationFr = "Prier sur le Prophète après l'Adhan, puis invoquer Allah librement avant l'Iqama.",
            virtueAr = "الدعاء لا يُرد بين الأذان والإقامة.",
            virtueEn = "Supplication between Adhan and Iqamah is never rejected.",
            virtueFr = "L'invocation entre l'Adhan et l'Iqama n'est pas rejetée.",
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
