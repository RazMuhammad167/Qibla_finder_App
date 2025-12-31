package com.example.qiblafinderapp.views.activities

import AllahNamesAdapter
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.qiblafinderapp.R
import com.example.qiblafinderapp.models.NameType
import com.example.qiblafinderapp.models.Names99


class AllahNamesActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: AllahNamesAdapter
    private lateinit var tvNamesOfAllah: TextView
    private lateinit var btnShowMuhammadNames: Button
    private lateinit var btnShowAllahNames: Button


    private val allahNames: List<Names99> = listOf(
        Names99(NameType.ALLAH, "الله", "Allah", "اللہ", 1),
        Names99(NameType.ALLAH, "اَلرَّحْمٰنُ", "The Most Gracious", "الرحمن", 2),
        Names99(NameType.ALLAH, "اَلرَّحِیْمُ", "The Most Merciful", "الرحیم", 3),
        Names99(NameType.ALLAH, "اَلْمَلِکُ", "The Sovereign", "الملك", 4),
        Names99(NameType.ALLAH, "اَلْقُدُّوْسُ", "The Absolute Pure", "القدوس", 5),
        Names99(NameType.ALLAH, "اَلسَّلَامُ", "The Source of Peace", "السلام", 6),
        Names99(NameType.ALLAH, "اَلْمُؤْمِنُ", "The Infuser of Faith", "المؤمن", 7),
        Names99(NameType.ALLAH, "اَلْمُھَیْمِنُ", "The Preserver of Safety", "المهيمن", 8),
        Names99(NameType.ALLAH, "اَلْعَزِیْزُ", "The Almighty", "العزيز", 9),
        Names99(NameType.ALLAH, "اَلْجَبَّارُ", "The Compeller", "الجبار", 10),
        Names99(NameType.ALLAH, "اَلْمُتَکَبِّرُ", "The Supreme", "المتكبر", 11),
        Names99(NameType.ALLAH, "اَلْخَالِقُ", "The Creator", "الخالق", 12),
        Names99(NameType.ALLAH, "اَلْبَارِیُ", "The Evolver", "الباري", 13),
        Names99(NameType.ALLAH, "اَلْمُصَوِّرُ", "The Fashioner", "المصور", 14),
        Names99(NameType.ALLAH, "اَلْغَفَّارُ", "The Forgiving", "الغفار", 15),
        Names99(NameType.ALLAH, "اَلْقَہَّارُ", "The Subduer", "القہار", 16),
        Names99(NameType.ALLAH, "اَلْوَھَابُ", "The Supreme Bestower", "الوهّاب", 17),
        Names99(NameType.ALLAH, "اَلرَّزَّاقُ", "The Provider", "الرزاق", 18),
        Names99(NameType.ALLAH, "اَلْفَّتَّاحُ", "The Supreme Solver", "الفتاح", 19),
        Names99(NameType.ALLAH, "اَلْعَلِیْمُ", "The All-Knowing", "العليم", 20),
        Names99(NameType.ALLAH, "اَلْقَابِضُ", "The Withholder", "القابض", 21),
        Names99(NameType.ALLAH, "اَلْبَاسِطُ", "The Extender", "الباسط", 22),
        Names99(NameType.ALLAH, "اَلْخَافِضُ", "The Reducer", "الخافض", 23),
        Names99(NameType.ALLAH, "اَلرَّافِعُ", "The Exalter", "الرافِع", 24),
        Names99(NameType.ALLAH, "اَلْمُعِزُّ", "The Honourer", "المعز", 25),
        Names99(NameType.ALLAH, "اَلْمُذِلُّ", "The Dishonourer", "المذل", 26),
        Names99(NameType.ALLAH, "اَلسَّمِیْعُ", "The All-Hearing", "السميع", 27),
        Names99(NameType.ALLAH, "اَلْبَصِیْرُ", "The All-Seeing", "البصير", 28),
        Names99(NameType.ALLAH, "اَلْحَكَمُ", "The Impartial Judge", "الحكم", 29),
        Names99(NameType.ALLAH, "اَلْعَدَلُ", "The Utterly Just", "العدل", 30),
        Names99(NameType.ALLAH, "اَلَّطِیْفُ", "The Subtle", "اللطيف", 31),
        Names99(NameType.ALLAH, "اَلْخَبِیْرُ", "The All-Aware", "الخبير", 32),
        Names99(NameType.ALLAH, "اَلْحَلِیْمُ", "The Forbearing", "الحليم", 33),
        Names99(NameType.ALLAH, "اَلْعَظِیْمُ", "The Magnificent", "العظيم", 34),
        Names99(NameType.ALLAH, "اَلْغَفُورُ", "The Forgiving", "الغفور", 35),
        Names99(NameType.ALLAH, "اَلشَّكُورُ", "The Appreciative", "الشكور", 36),
        Names99(NameType.ALLAH, "اَلْعَلِیُّ", "The Most High", "العلي", 37),
        Names99(NameType.ALLAH, "اَلْكَبِیْرُ", "The Most Great", "الكبير", 38),
        Names99(NameType.ALLAH, "اَلْحَفِیْظُ", "The Preserver", "الحفيظ", 39),
        Names99(NameType.ALLAH, "اَلْمُقِیْتُ", "The Sustainer", "المقيت", 40),
        Names99(NameType.ALLAH, "اَلْحَسِیْبُ", "The Reckoner", "الحسيب", 41),
        Names99(NameType.ALLAH, "اَلْجَلِیْلُ", "The Majestic", "الجليل", 42),
        Names99(NameType.ALLAH, "اَلْكَرِیْمُ", "The Generous", "الكريم", 43),
        Names99(NameType.ALLAH, "اَلرَّقِیبُ", "The Watchful", "الرقیب", 44),
        Names99(NameType.ALLAH, "اَلْمُجِیْبُ", "The Responsive", "المجيب", 45),
        Names99(NameType.ALLAH, "اَلْوَاسِعُ", "The All-Encompassing", "الواسع", 46),
        Names99(NameType.ALLAH, "اَلْحَكِیْمُ", "The All-Wise", "الحكيم", 47),
        Names99(NameType.ALLAH, "اَلْوَدُوْدُ", "The Loving", "الودود", 48),
        Names99(NameType.ALLAH, "اَلْمَجِیْدُ", "The Illustrious", "المجيد", 49),
        Names99(NameType.ALLAH, "اَلْبَاعِثُ", "The Infuser of New Life", "الباعث", 50),
        Names99(NameType.ALLAH, "اَلشَّہِیْدُ", "The All Observing Witness", "الشهيد", 51),
        Names99(NameType.ALLAH, "اَلْحَقُّ", "The Absolute Truth", "الحق", 52),
        Names99(NameType.ALLAH, "اَلْوَكِیلُ", "The Trustee", "الوكيل", 53),
        Names99(NameType.ALLAH, "اَلْقَوِیُّ", "The All-Strong", "القوي", 54),
        Names99(NameType.ALLAH, "اَلْمَتِیْنُ", "The Firm", "المتين", 55),
        Names99(NameType.ALLAH, "اَلْوَلِیُّ", "The Protecting Associate", "الولي", 56),
        Names99(NameType.ALLAH, "اَلْحَمِیْدُ", "The Praiseworthy", "الحميد", 57),
        Names99(NameType.ALLAH, "اَلْمُحْصِیُّ", "The Counter", "المحصي", 58),
        Names99(NameType.ALLAH, "اَلْمُبْدِیُّ", "The Originator", "المبدي", 59),
        Names99(NameType.ALLAH, "اَلْمُعِیْدُ", "The Restorer", "المعيد", 60),
        Names99(NameType.ALLAH, "اَلْمُحْیِی", "The Giver of Life", "المحيي", 61),
        Names99(NameType.ALLAH, "اَلْمُمِیْتُ", "The Creator of Death", "المميت", 62),
        Names99(NameType.ALLAH, "اَلْحَیُّ", "The Ever-Living", "الحی", 63),
        Names99(NameType.ALLAH, "اَلْقَیُّوْمُ", "The Sustainer", "القيوم", 64),
        Names99(NameType.ALLAH, "اَلْوَاجِدُ", "The Perceiver", "الواجد", 65),
        Names99(NameType.ALLAH, "اَلْمَاجِدُ", "The Illustrious", "المجيد", 66),
        Names99(NameType.ALLAH, "اَلْواحِدُ", "The One", "الواحد", 67),
        Names99(NameType.ALLAH, "اَلْاَحَدُ", "The Unique", "الأحد", 68),
        Names99(NameType.ALLAH, "اَلصَّمَدُ", "The Eternal", "الصمد", 69),
        Names99(NameType.ALLAH, "اَلْقَادِرُ", "The Omnipotent", "القادر", 70),
        Names99(NameType.ALLAH, "اَلْمُقْتَدِرُ", "The Powerful", "المقتدر", 71),
        Names99(NameType.ALLAH, "اَلْمُقَدِّمُ", "The Expediter", "المقدم", 72),
        Names99(NameType.ALLAH, "اَلْمُؤّخِّرُ", "The Delayer", "المؤخر", 73),
        Names99(NameType.ALLAH, "اَلْاَوَّلُ", "The First", "الأول", 74),
        Names99(NameType.ALLAH, "اَلْآخِرُ", "The Last", "الآخر", 75),
        Names99(NameType.ALLAH, "اَلضَّآهِرُ", "The Manifest", "الظاهر", 76),
        Names99(NameType.ALLAH, "اَلْبَاطِنُ", "The Hidden", "الباطن", 77),
        Names99(NameType.ALLAH, "اَلْوَالِیُ", "The Sole Governor", "الولي", 78),
        Names99(NameType.ALLAH, "اَلْمُتَعَالُ", "The Transcendent", "المتعال", 79),
        Names99(NameType.ALLAH, "اَلْبَرُّ", "The Source of All Goodness", "البَرّ", 80),
        Names99(NameType.ALLAH, "اَلتَّوَابُ", "The Ever-Pardoning", "التواب", 81),
        Names99(NameType.ALLAH, "اَلْمُنْتَقِمُ", "The Avenger", "المنتقم", 82),
        Names99(NameType.ALLAH, "اَلْعَفُوُّ", "The Pardoner", "العفو", 83),
        Names99(NameType.ALLAH, "اَلرَّءُوْفُ", "The Compassionate", "الرؤوف", 84),
        Names99(NameType.ALLAH, "مَالِكُ الْمُلْكِ", "The Master of the Kingdom", "مالك الملك", 85),
        Names99(NameType.ALLAH, "ذُوالْجَلاَلِ وَالْاِكْرَامِ", "The Lord of Glory and Honour", "ذوالجلال والإكرام", 86),
        Names99(NameType.ALLAH, "اَلْمُقْسِطُ", "The Just", "المقسط", 87),
        Names99(NameType.ALLAH, "اَلْجَامِعُ", "The Gatherer", "الجامع", 88),
        Names99(NameType.ALLAH, "اَلْغَنِيُّ", "The Self-Sufficient", "الغني", 89),
        Names99(NameType.ALLAH, "اَلْمُغْنِيُّ", "The Enricher", "المغني", 90),
        Names99(NameType.ALLAH, "اَلْمَانِعُ", "The Withholder", "المانع", 91),
        Names99(NameType.ALLAH, "اَلضَّارَّ", "The Distresser", "الضار", 92),
        Names99(NameType.ALLAH, "اَلنَّافِعُ", "The Propitious", "النافع", 93),
        Names99(NameType.ALLAH, "اَلنُّوْرُ", "The Light", "النور", 94),
        Names99(NameType.ALLAH, "اَلْهَادِي", "The Guide", "الهادي", 95),
        Names99(NameType.ALLAH, "اَلْبَدِیْعُ", "The Incomparable", "البديع", 96),
        Names99(NameType.ALLAH, "اَلْبَاقِي", "The Everlasting", "الباقي", 97),
        Names99(NameType.ALLAH, "اَلْوَارِثُ", "The Inheritor", "الوارث", 98),
        Names99(NameType.ALLAH, "اَلرَّشِیْدُ", "The Guide to the Right Path", "الرشيد", 99),
        Names99(NameType.ALLAH, "اَلصَّبُورُ", "The Patient", "الصبور", 100)
    )




    private val muhammadNames: List<Names99> = listOf(
        Names99(NameType.MUHAMMAD, "مُحَمَّدٌ", "Muhammad", "محمد", 1),
        Names99(NameType.MUHAMMAD, "أَحْمَدٌ", "Ahmad", "أحمد", 2),
        Names99(NameType.MUHAMMAD, "حَامِدٌ", "The Praiser", "حامد", 3),
        Names99(NameType.MUHAMMAD, "مَحمُودٌ", "The Praised", "محمود", 4),
        Names99(NameType.MUHAMMAD, "قَاسِمٌ", "The Distributor", "قاسم", 5),
        Names99(NameType.MUHAMMAD, "عَاقِبٌ", "The Last", "عاقب", 6),
        Names99(NameType.MUHAMMAD, "فَاتِحٌ", "The Opener", "فاتح", 7),
        Names99(NameType.MUHAMMAD, "شَاهِدٌ", "The Witness", "شاہد", 8),
        Names99(NameType.MUHAMMAD, "حَاشِرٌ", "The Gatherer", "حاشر", 9),
        Names99(NameType.MUHAMMAD, "رَشِيدٌ", "The Rightly Guided", "رشید", 10),
        Names99(NameType.MUHAMMAD, "مَشهُودٌ", "The Witnessed", "مشہود", 11),
        Names99(NameType.MUHAMMAD, "بَشِيرٌ", "The Bringer of Good News", "بشیر", 12),
        Names99(NameType.MUHAMMAD, "نَزِيرٌ", "The Warner", "نذیر", 13),
        Names99(NameType.MUHAMMAD, "دَاعٍ", "The Caller", "داعی", 14),
        Names99(NameType.MUHAMMAD, "شَافٍ", "The Healer", "شافی", 15),
        Names99(NameType.MUHAMMAD, "ھَادٍ", "The Guide", "ہادی", 16),
        Names99(NameType.MUHAMMAD, "مَھدٍ", "The Guided", "مہدی", 17),
        Names99(NameType.MUHAMMAD, "مَاحٍ", "The Eraser", "ماحی", 18),
        Names99(NameType.MUHAMMAD, "مُنْجٍ", "The Savior", "منجی", 19),
        Names99(NameType.MUHAMMAD, "نَاهٍ", "The Forbidder", "ناہی", 20),
        Names99(NameType.MUHAMMAD, "رَسُولٌ", "The Messenger", "رسول", 21),
        Names99(NameType.MUHAMMAD, "نَبِىٌ", "The Prophet", "نبی", 22),
        Names99(NameType.MUHAMMAD, "اُمِّىٌ", "The Unlettered", "امّی", 23),
        Names99(NameType.MUHAMMAD, "تِهَامِىٌ", "The Tihama Native", "تہامہ", 24),
        Names99(NameType.MUHAMMAD, "هَاشَمِىٌ", "The Hashemite", "ہاشمی", 25),
        Names99(NameType.MUHAMMAD, "اَبطَحِىٌ", "The Abtahi", "بطحی", 26),
        Names99(NameType.MUHAMMAD, "عَزِيزٌ", "The Mighty", "عزیز", 27),
        Names99(NameType.MUHAMMAD, "حَرِيصٌ عَلَيكُم", "The Eager for Your Welfare", "حریص علیکم", 28),
        Names99(NameType.MUHAMMAD, "رَؤُف", "The Kind", "رؤوف", 29),
        Names99(NameType.MUHAMMAD, "رَحِيمٌ", "The Merciful", "رحیم", 30),
        Names99(NameType.MUHAMMAD, "طٰهٰ", "Ta-Ha", "طہ", 31),
        Names99(NameType.MUHAMMAD, "مُجتَبىٰ", "The Chosen", "مجتبے", 32),
        Names99(NameType.MUHAMMAD, "طٰسٓ", "Ta-Sin", "طس", 33),
        Names99(NameType.MUHAMMAD, "مُرتَضیٰ", "The Chosen One", "مرتضی", 34),
        Names99(NameType.MUHAMMAD, "حٰمٓ", "Ha-Mim", "حام", 35),
        Names99(NameType.MUHAMMAD, "مُصطَفىٰ", "The Selected", "مصطفی", 36),
        Names99(NameType.MUHAMMAD, "يٰسٓ", "Ya-Sin", "یس", 37),
        Names99(NameType.MUHAMMAD, "اَولىٰ", "The Foremost", "اولی", 38),
        Names99(NameType.MUHAMMAD, "مُزَّمِلٌ", "The Enshrouded", "مزمل", 39),
        Names99(NameType.MUHAMMAD, "وَلِىٌ", "The Protector", "ولی", 40),
        Names99(NameType.MUHAMMAD, "مُدَّثِّرٌ", "The Cloaked", "مدثر", 41),
        Names99(NameType.MUHAMMAD, "مَتِينٌ", "The Firm", "متین", 42),
        Names99(NameType.MUHAMMAD, "مُصَدِّقٌ", "The Confirming", "مصدق", 43),
        Names99(NameType.MUHAMMAD, "طَيِّبٌ", "The Pure", "طیب", 44),
        Names99(NameType.MUHAMMAD, "نَاصِرٌ", "The Helper", "ناصر", 45),
        Names99(NameType.MUHAMMAD, "مَنصُورٌ", "The Victorious", "منصور", 46),
        Names99(NameType.MUHAMMAD, "مِصبَاحٌ", "The Lamp", "مصباح", 47),
        Names99(NameType.MUHAMMAD, "اٰمِرٌ", "The Commander", "آمر", 48),
        Names99(NameType.MUHAMMAD, "حِجَازِىٌ", "The Hijazi", "حجاز", 49),
        Names99(NameType.MUHAMMAD, "نَزَارِىٌ", "The Nazarene", "نذاری", 50),
        Names99(NameType.MUHAMMAD, "قُرَیشِی", "The Quraishi", "قریشی", 51),
        Names99(NameType.MUHAMMAD, "مُضَرِىٌ", "The Mudarite", "مدری", 52),
        Names99(NameType.MUHAMMAD, "نَبِیُّ التَّوبَۃ", "The Prophet of Repentance", "نبی التوبہ", 53),
        Names99(NameType.MUHAMMAD, "حَافِظٌ", "The Preserver", "حافظ", 54),
        Names99(NameType.MUHAMMAD, "كَامِلٌ", "The Perfect", "کامل", 55),
        Names99(NameType.MUHAMMAD, "صَادِقٌ", "The Truthful", "صادق", 56),
        Names99(NameType.MUHAMMAD, "اَمِينٌ", "The Trustworthy", "امین", 57),
        Names99(NameType.MUHAMMAD, "عَبدُاللّٰه", "The Servant of Allah", "عبداللہ", 58),
        Names99(NameType.MUHAMMAD, "كَلِيمُ اللّٰه", "Speaks with Allah", "کلیم اللہ", 59),
        Names99(NameType.MUHAMMAD, "حَبِیبُ اللہ", "The Beloved of Allah", "حبیب اللہ", 60),
        Names99(NameType.MUHAMMAD, "نَجِيُّ اللہ", "The Confidential Advisor of Allah", "نجی اللہ", 61),
        Names99(NameType.MUHAMMAD, "صَفِیُّ اللہ", "The Pure of Allah", "صفی اللہ", 62),
        Names99(NameType.MUHAMMAD, "خَاتِمُ الانَبِيآء", "The Seal of the Prophets", "خاتم الانبیاء", 63),
        Names99(NameType.MUHAMMAD, "حَبِيبٌ", "The Beloved", "حبیب", 64),
        Names99(NameType.MUHAMMAD, "اَلرَّسُولُ النَّبِىُّ الاُمِّىُّ", "The Unlettered Prophet", "الرسول النبی الامی", 65),
        Names99(NameType.MUHAMMAD, "شَكُورٌ", "The Appreciative", "شکور", 66),
        Names99(NameType.MUHAMMAD, "مُقتَصِدٌ", "The Just", "مقتصد", 67),
        Names99(NameType.MUHAMMAD, "رَسُولُ الرَّحمَةِ", "The Messenger of Mercy", "رسول الرحمت", 68),
        Names99(NameType.MUHAMMAD, "قَوِىٌ", "The Strong", "قوی", 69),
        Names99(NameType.MUHAMMAD, "حَفِىٌ", "The Protective", "حفی", 70),
        Names99(NameType.MUHAMMAD, "مَامُونٌ", "The Trusted", "مامون", 71),
        Names99(NameType.MUHAMMAD, "مَعلُومٌ", "The Known", "معلوم", 72),
        Names99(NameType.MUHAMMAD, "حَقٌ", "The Truth", "حق", 73),
        Names99(NameType.MUHAMMAD, "مُبِينٌ", "The Clear", "مبین", 74),
        Names99(NameType.MUHAMMAD, "مُطِيعٌ", "The Obedient", "مطیع", 75),
        Names99(NameType.MUHAMMAD, "اَوَّلٌ", "The First", "اول", 76),
        Names99(NameType.MUHAMMAD, "اٰخِرٌ", "The Last", "آخِر", 77),
        Names99(NameType.MUHAMMAD, "ظَاهِرٌ", "The Manifest", "ظاہر", 78),
        Names99(NameType.MUHAMMAD, "بَاطِنٌ", "The Hidden", "باطن", 79),
        Names99(NameType.MUHAMMAD, "يَتِيمٌ", "The Orphan", "یتیم", 80),
        Names99(NameType.MUHAMMAD, "كَرِيمٌ", "The Generous", "کریم", 81),
        Names99(NameType.MUHAMMAD, "حَكِيمٌ", "The Wise", "حکیم", 82),
        Names99(NameType.MUHAMMAD, "سَيِّدٌ", "The Master", "سید", 83),
        Names99(NameType.MUHAMMAD, "سِرَاجٌ", "The Lamp", "سراج", 84),
        Names99(NameType.MUHAMMAD, "مُنِيرٌ", "The Illuminator", "منیر", 85),
        Names99(NameType.MUHAMMAD, "مُحَرَّمٌ", "The Sacred", "محرم", 86),
        Names99(NameType.MUHAMMAD, "مُكَرَّمٌ", "The Honorable", "مکرّم", 87),
        Names99(NameType.MUHAMMAD, "مُبَشِرٌ", "The Bearer of Glad Tidings", "مبشیر", 88),
        Names99(NameType.MUHAMMAD, "مُزَكِّرٌ", "The Admonisher", "مذکر", 89),
        Names99(NameType.MUHAMMAD, "مُطَهَّرٌ", "The Purified", "مطہر", 90),
        Names99(NameType.MUHAMMAD, "قَريِبٌ", "The Near", "قریب", 91),
        Names99(NameType.MUHAMMAD, "خَلِيلٌ", "The Intimate Friend", "خلیل", 92),
        Names99(NameType.MUHAMMAD, "مَدعُوٌ", "The Invited", "مدعو", 93),
        Names99(NameType.MUHAMMAD, "جَوَّادٌ", "The Generous", "جواد", 94),
        Names99(NameType.MUHAMMAD, "خَاتِمٌ", "The Seal", "خاتم", 95),
        Names99(NameType.MUHAMMAD, "عَادِلٌ", "The Just", "عادل", 96),
        Names99(NameType.MUHAMMAD, "شَھِیر", "The Famous", "شہیر", 97),
        Names99(NameType.MUHAMMAD, "شَھِید", "The Martyr", "شہید", 98),
        Names99(NameType.MUHAMMAD, "رَسُولُ اللّٰهِ", "The Messenger of Allah", "رسول اللہ", 99)
    )



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_allah_names)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        tvNamesOfAllah = findViewById(R.id.tvNamesOfAllah)
        btnShowMuhammadNames = findViewById(R.id.btnShowMuhammadNames)
        btnShowAllahNames = findViewById(R.id.btnShowAllahNames)
        viewPager = findViewById(R.id.viewPager)


        // Set initial adapter
        adapter = AllahNamesAdapter(allahNames)
        viewPager.adapter = adapter

        // Initialize data

        // Set up initial adapter
        adapter = AllahNamesAdapter(allahNames)
        viewPager.adapter = adapter

        // Initialize adapter with Allah names
        adapter = AllahNamesAdapter(allahNames)
        viewPager.adapter = adapter

        btnShowMuhammadNames.setOnClickListener {
            adapter.updateNames(muhammadNames)
            viewPager.currentItem = 0 // Reset to the first item
        }

        btnShowAllahNames.setOnClickListener {
            adapter.updateNames(allahNames)
            viewPager.currentItem = 0 // Reset to the first item
        }


    }
}



