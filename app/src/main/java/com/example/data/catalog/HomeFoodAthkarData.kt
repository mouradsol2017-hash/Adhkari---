package com.example.data.catalog

import com.example.data.model.DhikrCategory
import com.example.data.model.DhikrItem

internal object HomeFoodAthkarData {

    val items: List<DhikrItem> = listOf(
        // Home, Travel & Clothing
        DhikrItem(
            id = "home_exit",
            category = DhikrCategory.HOME_TRAVEL,
            titleAr = "دعاء الخروج من المنزل",
            titleEn = "Leaving Home",
            titleFr = "Sortir de la maison",
            arabicText = "بِسْمِ اللَّهِ، تَوَكَّلْتُ عَلَى اللَّهِ، لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ.",
            transliteration = "Bismillahi, tawakkaltu 'alallah, wa la hawla wa la quwwata illa billah.",
            translationEn = "Placing trust in Allah and seeking His guidance when stepping out.",
            translationFr = "Placer sa confiance en Allah en sortant de chez soi.",
            virtueAr = "يُقال له: هُديت وكُفيت ووُقيت.",
            virtueEn = "Brings guidance and daily protection.",
            virtueFr = "Apporte guidance et protection.",
            targetCount = 1
        ),
        DhikrItem(
            id = "home_enter",
            category = DhikrCategory.HOME_TRAVEL,
            titleAr = "دعاء دخول المنزل",
            titleEn = "Entering Home",
            titleFr = "Entrer à la maison",
            arabicText = "بِسْمِ اللَّهِ وَلَجْنَا، وَبِسْمِ اللَّهِ خَرَجْنَا، وَعَلَى اللَّهِ رَبِّنَا تَوَكَّلْنَا.",
            transliteration = "Bismillahi walajna, wa bismillahi kharajna, wa 'alallahi Rabbina tawakkalna.",
            translationEn = "Entering the home with Allah's remembrance and peace.",
            translationFr = "Entrer chez soi avec le rappel d'Allah.",
            virtueAr = "يحفظ البيت ويجلب البركة لأهله.",
            virtueEn = "Brings serenity and blessing to the household.",
            virtueFr = "Apporte paix et bénédiction au foyer.",
            targetCount = 1
        ),
        DhikrItem(
            id = "travel_mount",
            category = DhikrCategory.HOME_TRAVEL,
            titleAr = "دعاء الركوب",
            titleEn = "Boarding a Vehicle",
            titleFr = "Monter en véhicule",
            arabicText = "بِسْمِ اللَّهِ، الْحَمْدُ لِلَّهِ، سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَىٰ رَبِّنَا لَمُنقَلِبُونَ.",
            transliteration = "Bismillah, alhamdulillah, Subhanal-ladhi sakhkhara lana hadha...",
            translationEn = "Praising Allah for making travel and transport possible.",
            translationFr = "Louer Allah pour la facilité du déplacement.",
            virtueAr = "يُقال عند ركوب السيارة أو الطائرة.",
            virtueEn = "Said at the start of any ride.",
            virtueFr = "Dit au départ de tout trajet.",
            targetCount = 1
        ),
        DhikrItem(
            id = "travel_full",
            category = DhikrCategory.HOME_TRAVEL,
            titleAr = "دعاء السفر كاملاً",
            titleEn = "Journey Supplication",
            titleFr = "Invocation du voyage",
            arabicText = "اللَّهُ أَكْبَرُ (ثلاثاً)، سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَىٰ رَبِّنَا لَمُنقَلِبُونَ، اللَّهُمَّ إِنَّا نَسْأَلُكَ فِي سَفَرِنَا هَٰذَا الْبِرَّ وَالتَّقْوَىٰ وَمِنَ الْعَمَلِ مَا تَرْضَىٰ، اللَّهُمَّ هَوِّنْ عَلَيْنَا سَفَرَنَا هَٰذَا وَاطْوِ عَنَّا بُعْدَهُ، اللَّهُمَّ أَنْتَ الصَّاحِبُ فِي السَّفَرِ وَالْخَلِيفَةُ فِي الْأَهْلِ.",
            transliteration = "Allahu Akbar (x3), Allahumma hawwin 'alayna safarana...",
            translationEn = "Asking Allah to ease the journey and guard loved ones back home.",
            translationFr = "Demander à Allah de faciliter le voyage et de veiller sur la famille.",
            virtueAr = "من أذكار السفر النبوية.",
            virtueEn = "Recited when beginning travel.",
            virtueFr = "Récité au début d'un voyage.",
            targetCount = 1
        ),
        DhikrItem(
            id = "clothing_wear",
            category = DhikrCategory.HOME_TRAVEL,
            titleAr = "دعاء لبس الثوب",
            titleEn = "Wearing Clothing",
            titleFr = "Mettre un vêtement",
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي كَسَانِي هَٰذَا الثَّوْبَ وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ.",
            transliteration = "Alhamdulillahil-ladhi kasani hadha...",
            translationEn = "Thanking Allah for clothing and provision.",
            translationFr = "Remercier Allah pour ce vêtement accordé.",
            virtueAr = "من قالها غُفر له ما تقدم من ذنبه.",
            virtueEn = "Gratitude when getting dressed.",
            virtueFr = "Gratitude en s'habillant.",
            targetCount = 1
        ),
        // Food & Fasting
        DhikrItem(
            id = "food_before",
            category = DhikrCategory.FOOD,
            titleAr = "التسمية قبل الطعام",
            titleEn = "Before Eating",
            titleFr = "Avant le repas",
            arabicText = "بِسْمِ اللَّهِ.\nفإن نسي في أوله: بِسْمِ اللَّهِ فِي أَوَّلِهِ وَآخِرِهِ.",
            transliteration = "Bismillah (Bismillahi fi awwalihi wa akhirih).",
            translationEn = "Mentioning Allah's name before eating or drinking.",
            translationFr = "Mentionner le nom d'Allah avant de manger ou boire.",
            virtueAr = "تُطرح البركة في الطعام.",
            virtueEn = "Brings blessing to meals.",
            virtueFr = "Bénit le repas.",
            targetCount = 1
        ),
        DhikrItem(
            id = "food_after",
            category = DhikrCategory.FOOD,
            titleAr = "الدعاء بعد الطعام",
            titleEn = "After Eating",
            titleFr = "Après le repas",
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنِي هَٰذَا وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ.",
            transliteration = "Alhamdulillahil-ladhi at'amani hadha...",
            translationEn = "Praising Allah gratefully after finishing a meal.",
            translationFr = "Louer Allah avec gratitude après le repas.",
            virtueAr = "شكر النعمة بعد الطعام.",
            virtueEn = "Gratitude after finishing food.",
            virtueFr = "Remerciement après avoir mangé.",
            targetCount = 1
        ),
        DhikrItem(
            id = "food_host",
            category = DhikrCategory.FOOD,
            titleAr = "دعاء الضيف للمضيف",
            titleEn = "Prayer for the Host",
            titleFr = "Invocation pour l'hôte",
            arabicText = "اللَّهُمَّ بَارِكْ لَهُمْ فِيمَا رَزَقْتَهُمْ، وَاغْفِرْ لَهُمْ وَارْحَمْهُمْ.",
            transliteration = "Allahumma barik lahum fima razaqtahum...",
            translationEn = "Asking Allah to bless and forgive those who served the meal.",
            translationFr = "Demander à Allah de bénir et pardonner aux hôtes.",
            virtueAr = "دعاء الضيف لصاحب الطعام.",
            virtueEn = "For someone who invites and feeds you.",
            virtueFr = "Pour celui qui vous accueille.",
            targetCount = 1
        ),
        DhikrItem(
            id = "food_iftar",
            category = DhikrCategory.FOOD,
            titleAr = "دعاء الإفطار للصائم",
            titleEn = "Breaking the Fast",
            titleFr = "Rupture du jeûne",
            arabicText = "ذَهَبَ الظَّمَأُ، وَابْتَلَّتِ الْعُرُوقُ، وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللَّهُ.",
            transliteration = "Dhahabaz-zama'u wabtallatil-'uruq...",
            translationEn = "Said upon breaking the daily fast.",
            translationFr = "Dit au moment de rompre le jeûne.",
            virtueAr = "دعاء الصائم عند فطره.",
            virtueEn = "Supplication at Iftar time.",
            virtueFr = "Invocation au moment de l'Iftar.",
            targetCount = 1
        )
    )
}
