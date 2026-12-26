package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.ChangeHistory
import androidx.compose.material.icons.rounded.ColorLens
import androidx.compose.material.icons.rounded.Construction
import androidx.compose.material.icons.rounded.DirectionsBoat
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.Train
import androidx.compose.material.icons.rounded.Diversity3
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Factory
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Forest
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Hexagon
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Looks
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Mood
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material.icons.rounded.PieChart
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.SquareFoot
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.TheaterComedy
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.WbTwilight
import androidx.compose.material.icons.rounded.Work
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId

enum class LessonVisualMotif {
    NUMBERS_FLOAT,
    PATTERNS_STEPS,
    FRACTION_PIES,
    DECIMAL_GRID,
    RATIO_PERCENT,
    SYMMETRY_MIRROR,
    ANGLES_PROTRACTOR,
    POLYGONS_SHAPE,
    CIRCLE_ORBIT,
    VOLUME_CUBES,
    BAR_CHARTS,
    PROBABILITY_WHEEL,
    LAB_SPINNERS,
    MATTER_BUBBLES,
    RAINBOW_PRISM,
    FOSSIL_LAYERS,
    BODY_MOTION,
    SENSORY_WAVES,
    SIMPLE_MACHINES,
    SOIL_PARTICLES,
    PLANT_SPROUT,
    ROOT_LEAF,
    THEATER_CURTAIN,
    POETRY_SPARKLES,
    SCHOLAR_QUILL,
    FABLE_LEAVES,
    HEROES_FLAG,
    RAIN_DROPS,
    WORK_GEARS,
    HEARTS_CONNECT,
    POPULATION_DOTS,
    WATER_WAVES,
    TRANSPORT_TRACK,
    EARTH_ORBIT,
    GLOBE_COMPASS,
    LANTERNS_GLOW,
    HISTORY_ARCH,
    FLOWERS_GIFT,
    DOVES_PEACE,
    SUN_CLOUDS,
    FESTIVAL_STARS,
    SCROLL_MAIL,
    COLOR_PALETTE,
    TILE_MOSAIC,
    POTTERY_SWIRL
}

@Immutable
data class LessonCoverSpec(
    @DrawableRes val imageRes: Int,
    val motif: LessonVisualMotif,
    val accentColor: Color,
    val secondaryColor: Color,
    val icon: ImageVector,
    val badgeFa: String,
    val seedPhase: Float
)

object LessonCoverRegistry {
    private const val MATH_NUM = 0
    private const val MATH_GEO = 1
    private const val MATH_STAT = 2
    private const val SCI_LAB = 3
    private const val SCI_FOSSIL = 4
    private const val SCI_BODY = 5
    private const val SCI_MACH = 6
    private const val SCI_NATURE = 7
    private const val PER_STORY = 8
    private const val PER_HERO = 9
    private const val PER_SCI = 10
    private const val SOC_GEO = 11
    private const val SOC_WATER = 12
    private const val SOC_HIST = 13
    private const val HED_LANE = 14
    private const val HED_NAT = 15
    private const val ART_MAIN = 16

    @DrawableRes
    private fun img(key: Int): Int = when (key) {
        MATH_NUM -> R.drawable.img_yoozi_lesson_math_1798282394956
        MATH_GEO -> R.drawable.img_yoozi_ch_math_geo_1798282480640
        MATH_STAT -> R.drawable.img_yoozi_topic_stats_percent_1798283338074
        SCI_LAB -> R.drawable.img_yoozi_lesson_science_1798282396021
        SCI_FOSSIL -> R.drawable.img_yoozi_ch_science_body_fossils_1798282482160
        SCI_BODY -> R.drawable.img_yoozi_topic_human_body_1798283337371
        SCI_MACH -> R.drawable.img_yoozi_ch_science_machines_1798282526570
        SCI_NATURE -> R.drawable.img_yoozi_ch_science_nature_1798282482691
        PER_STORY -> R.drawable.img_yoozi_lesson_persian_1798282397253
        PER_HERO -> R.drawable.img_yoozi_topic_persian_heroes_1798283339218
        PER_SCI -> R.drawable.img_yoozi_topic_persian_science_1798283339099
        SOC_GEO -> R.drawable.img_yoozi_lesson_social_1798282461955
        SOC_WATER -> R.drawable.img_yoozi_topic_social_water_1798283340105
        SOC_HIST -> R.drawable.img_yoozi_ch_social_history_1798282526035
        HED_LANE -> R.drawable.img_yoozi_lesson_hedieha_1798282460780
        HED_NAT -> R.drawable.img_yoozi_topic_hedieha_nature_1798283339742
        else -> R.drawable.img_yoozi_lesson_art_1798282460915
    }

    private fun s(
        imgKey: Int,
        motif: LessonVisualMotif,
        accent: Long,
        secondary: Long,
        icon: ImageVector,
        badge: String,
        phase: Float
    ) = LessonCoverSpec(
        imageRes = img(imgKey),
        motif = motif,
        accentColor = Color(accent),
        secondaryColor = Color(secondary),
        icon = icon,
        badgeFa = badge,
        seedPhase = phase
    )

    private val specs: Map<String, LessonCoverSpec> = mapOf(
        // ==================== ریاضی (۲۸ درس) ====================
        "math_ch1_l1" to s(MATH_NUM, LessonVisualMotif.NUMBERS_FLOAT, 0xFF1565C0, 0xFFFFCA28, Icons.Rounded.Calculate, "دنیای عددها با یوزی", 0.05f),
        "math_ch1_l2" to s(MATH_NUM, LessonVisualMotif.NUMBERS_FLOAT, 0xFF0D47A1, 0xFF42A5F5, Icons.Rounded.TrendingUp, "ماجرای میلیارد با یوزی", 0.14f),
        "math_ch1_l3" to s(MATH_NUM, LessonVisualMotif.PATTERNS_STEPS, 0xFF1E88E5, 0xFF26C6DA, Icons.Rounded.CalendarMonth, "عددهای مرکّب با یوزی", 0.23f),
        "math_ch1_l4" to s(MATH_GEO, LessonVisualMotif.PATTERNS_STEPS, 0xFF283593, 0xFFFFB300, Icons.Rounded.GridView, "الگوهای جادویی با یوزی", 0.31f),

        "math_ch2_l1" to s(MATH_NUM, LessonVisualMotif.FRACTION_PIES, 0xFFE65100, 0xFFFFB74D, Icons.Rounded.PieChart, "کسرهای بزرگ‌تر از واحد", 0.09f),
        "math_ch2_l2" to s(MATH_NUM, LessonVisualMotif.FRACTION_PIES, 0xFFD84315, 0xFFFFD54F, Icons.Rounded.Functions, "جمع و تفریق مخلوط‌ها", 0.18f),
        "math_ch2_l3" to s(MATH_NUM, LessonVisualMotif.FRACTION_PIES, 0xFFAD1457, 0xFFFF80AB, Icons.Rounded.Calculate, "ضرب کسرها با یوزی", 0.27f),
        "math_ch2_l4" to s(MATH_NUM, LessonVisualMotif.FRACTION_PIES, 0xFF6A1B9A, 0xFFCE93D8, Icons.Rounded.Balance, "تقسیم کسرها با یوزی", 0.36f),
        "math_ch2_l5" to s(MATH_NUM, LessonVisualMotif.FRACTION_PIES, 0xFF00695C, 0xFF80CBC4, Icons.Rounded.AutoAwesome, "ضرب عددهای مخلوط", 0.45f),

        "math_ch3_l1" to s(MATH_STAT, LessonVisualMotif.RATIO_PERCENT, 0xFF00838F, 0xFF4DD0E1, Icons.Rounded.Balance, "نسبت و نرخ واحد", 0.12f),
        "math_ch3_l2" to s(MATH_STAT, LessonVisualMotif.RATIO_PERCENT, 0xFF0277BD, 0xFF81D4FA, Icons.Rounded.Timeline, "نسبت‌های مساوی", 0.21f),
        "math_ch3_l3" to s(MATH_STAT, LessonVisualMotif.BAR_CHARTS, 0xFF1565C0, 0xFFFFD54F, Icons.Rounded.GridView, "تناسب و جدول تناسب", 0.33f),
        "math_ch3_l4" to s(MATH_STAT, LessonVisualMotif.RATIO_PERCENT, 0xFFEF6C00, 0xFFFFEE58, Icons.Rounded.Percent, "درصدها با یوزی", 0.42f),

        "math_ch4_l1" to s(MATH_GEO, LessonVisualMotif.SYMMETRY_MIRROR, 0xFF3949AB, 0xFF9FA8DA, Icons.Rounded.Architecture, "تقارن محوری با یوزی", 0.16f),
        "math_ch4_l2" to s(MATH_GEO, LessonVisualMotif.SYMMETRY_MIRROR, 0xFF5E35B1, 0xFFFFB74D, Icons.Rounded.AutoAwesome, "تقارن مرکزی با یوزی", 0.26f),
        "math_ch4_l3" to s(MATH_GEO, LessonVisualMotif.ANGLES_PROTRACTOR, 0xFF00796B, 0xFF80DEEA, Icons.Rounded.SquareFoot, "زاویه و نیمساز با یوزی", 0.38f),
        "math_ch4_l4" to s(MATH_GEO, LessonVisualMotif.POLYGONS_SHAPE, 0xFF2E7D32, 0xFFFFCA28, Icons.Rounded.Hexagon, "چندضلعی‌ها با یوزی", 0.49f),

        "math_ch5_l1" to s(MATH_NUM, LessonVisualMotif.DECIMAL_GRID, 0xFF00695C, 0xFF4DB6AC, Icons.Rounded.Straighten, "عددهای اعشاری با یوزی", 0.07f),
        "math_ch5_l2" to s(MATH_NUM, LessonVisualMotif.DECIMAL_GRID, 0xFF1976D2, 0xFF64B5F6, Icons.Rounded.Calculate, "جمع اعشاری‌ها", 0.19f),
        "math_ch5_l3" to s(MATH_NUM, LessonVisualMotif.DECIMAL_GRID, 0xFF00838F, 0xFFFFCC80, Icons.Rounded.Functions, "تفریق اعشاری‌ها", 0.32f),
        "math_ch5_l4" to s(MATH_NUM, LessonVisualMotif.DECIMAL_GRID, 0xFF512DA8, 0xFFB39DDB, Icons.Rounded.AutoAwesome, "ضرب اعشاری‌ها", 0.44f),

        "math_ch6_l1" to s(MATH_GEO, LessonVisualMotif.POLYGONS_SHAPE, 0xFFE65100, 0xFFFFE082, Icons.Rounded.ChangeHistory, "مساحت لوزی و ذوزنقه", 0.11f),
        "math_ch6_l2" to s(MATH_GEO, LessonVisualMotif.CIRCLE_ORBIT, 0xFF1565C0, 0xFF4DD0E1, Icons.Rounded.RadioButtonUnchecked, "محیط دایره با یوزی", 0.24f),
        "math_ch6_l3" to s(MATH_GEO, LessonVisualMotif.VOLUME_CUBES, 0xFF6A1B9A, 0xFFFFB74D, Icons.Rounded.ViewInAr, "حجم مکعب‌ها با یوزی", 0.37f),
        "math_ch6_l4" to s(MATH_GEO, LessonVisualMotif.WATER_WAVES, 0xFF0277BD, 0xFF80DEEA, Icons.Rounded.WaterDrop, "گنجایش با یوزی", 0.51f),

        "math_ch7_l1" to s(MATH_STAT, LessonVisualMotif.BAR_CHARTS, 0xFF2E7D32, 0xFFFFD54F, Icons.Rounded.BarChart, "نمودار و داده‌ها", 0.15f),
        "math_ch7_l2" to s(MATH_STAT, LessonVisualMotif.PATTERNS_STEPS, 0xFF1565C0, 0xFFFFAB91, Icons.Rounded.Balance, "میانگین با یوزی", 0.29f),
        "math_ch7_l3" to s(MATH_STAT, LessonVisualMotif.PROBABILITY_WHEEL, 0xFFD84315, 0xFFFFEE58, Icons.Rounded.Casino, "احتمال و چرخ شانس", 0.47f),

        // ==================== علوم تجربی (۱۲ درس) ====================
        "sci_ch1_l1" to s(SCI_LAB, LessonVisualMotif.LAB_SPINNERS, 0xFF00838F, 0xFFFFCA28, Icons.Rounded.Air, "فرفره و آزمایش علوم", 0.06f),
        "sci_ch1_l2" to s(SCI_LAB, LessonVisualMotif.MATTER_BUBBLES, 0xFF6A1B9A, 0xFF4DD0E1, Icons.Rounded.Science, "تغییرهای ماده با یوزی", 0.17f),
        "sci_ch1_l3" to s(SCI_LAB, LessonVisualMotif.RAINBOW_PRISM, 0xFF1565C0, 0xFFFF80AB, Icons.Rounded.Looks, "منشور و رنگین‌کمان", 0.28f),

        "sci_ch2_l4" to s(SCI_FOSSIL, LessonVisualMotif.FOSSIL_LAYERS, 0xFF6D4C41, 0xFFFFCC80, Icons.Rounded.Landscape, "فسیل و تاریخ زمین", 0.39f),
        "sci_ch2_l5" to s(SCI_BODY, LessonVisualMotif.BODY_MOTION, 0xFF2E7D32, 0xFF81C784, Icons.Rounded.DirectionsRun, "حرکت بدن و ماهیچه‌ها", 0.48f),
        "sci_ch2_l6" to s(SCI_BODY, LessonVisualMotif.SENSORY_WAVES, 0xFF0277BD, 0xFFFFD54F, Icons.Rounded.Hearing, "چشم و گوش با یوزی", 0.56f),
        "sci_ch2_l7" to s(SCI_BODY, LessonVisualMotif.MATTER_BUBBLES, 0xFFD84315, 0xFFFFAB91, Icons.Rounded.Psychology, "بو، مزه و لامسه", 0.64f),

        "sci_ch3_l8" to s(SCI_MACH, LessonVisualMotif.SIMPLE_MACHINES, 0xFFEF6C00, 0xFFFFE082, Icons.Rounded.Balance, "اهرم‌ها و تعادل", 0.13f),
        "sci_ch3_l9" to s(SCI_MACH, LessonVisualMotif.WORK_GEARS, 0xFF37474F, 0xFF4DD0E1, Icons.Rounded.Construction, "قرقره، پیچ و چرخ", 0.25f),

        "sci_ch4_l10" to s(SCI_NATURE, LessonVisualMotif.SOIL_PARTICLES, 0xFF795548, 0xFFD7CCC8, Icons.Rounded.Grain, "خاک باارزش زمین", 0.34f),
        "sci_ch4_l11" to s(SCI_NATURE, LessonVisualMotif.PLANT_SPROUT, 0xFF388E3C, 0xFFFFEE58, Icons.Rounded.LocalFlorist, "بکارید و بخورید", 0.43f),
        "sci_ch4_l12" to s(SCI_NATURE, LessonVisualMotif.ROOT_LEAF, 0xFF1B5E20, 0xFFA5D6A7, Icons.Rounded.Eco, "از ریشه تا برگ", 0.52f),

        // ==================== فارسی (۱۷ درس) ====================
        "per_ch1_l1" to s(PER_STORY, LessonVisualMotif.THEATER_CURTAIN, 0xFFC2185B, 0xFFFFD54F, Icons.Rounded.TheaterComedy, "نمایش تماشاخانه", 0.04f),
        "per_ch1_l2" to s(PER_STORY, LessonVisualMotif.POETRY_SPARKLES, 0xFF00695C, 0xFFFFCA28, Icons.Rounded.WbSunny, "ستایش و فضل خدا", 0.12f),

        "per_ch2_l3" to s(PER_SCI, LessonVisualMotif.SCHOLAR_QUILL, 0xFF00838F, 0xFF80DEEA, Icons.Rounded.LocalHospital, "رازی و بیمارستان کهن", 0.20f),
        "per_ch2_l4" to s(PER_STORY, LessonVisualMotif.SCROLL_MAIL, 0xFF6D4C41, 0xFFFFCC80, Icons.Rounded.MenuBook, "قصه‌ی بازرگان و پسران", 0.28f),
        "per_ch2_l5" to s(PER_STORY, LessonVisualMotif.FABLE_LEAVES, 0xFF2E7D32, 0xFFFFB74D, Icons.Rounded.Park, "حکایت چنار و کدوبن", 0.36f),

        "per_ch3_l6" to s(PER_HERO, LessonVisualMotif.HEROES_FLAG, 0xFF1B5E20, 0xFFEF5350, Icons.Rounded.Flag, "سرود ملّی ایران", 0.44f),
        "per_ch3_l7" to s(PER_HERO, LessonVisualMotif.FLOWERS_GIFT, 0xFF8E24AA, 0xFFFFD54F, Icons.Rounded.Diversity3, "فرهنگ بومی ایران", 0.52f),
        "per_ch3_l8" to s(PER_HERO, LessonVisualMotif.HEROES_FLAG, 0xFF1565C0, 0xFFFF8A65, Icons.Rounded.Shield, "دفاع از میهن", 0.60f),

        "per_ch4_l9" to s(PER_HERO, LessonVisualMotif.FESTIVAL_STARS, 0xFFB71C1C, 0xFFFFD54F, Icons.Rounded.MilitaryTech, "نام‌آوران ایران‌زمین", 0.08f),
        "per_ch4_l10" to s(PER_STORY, LessonVisualMotif.POETRY_SPARKLES, 0xFF5D4037, 0xFFFFE082, Icons.Rounded.AutoStories, "نام نیکو در ادب پارسی", 0.16f),
        "per_ch4_l11" to s(PER_SCI, LessonVisualMotif.SCHOLAR_QUILL, 0xFF283593, 0xFFFFCA28, Icons.Rounded.Lightbulb, "نقش خردمندان", 0.24f),
        "per_ch4_l12" to s(PER_HERO, LessonVisualMotif.TILE_MOSAIC, 0xFF00796B, 0xFFFFCC80, Icons.Rounded.HistoryEdu, "آداب و فرهنگ بومی", 0.35f),

        "per_ch5_l13" to s(PER_STORY, LessonVisualMotif.RAIN_DROPS, 0xFF0277BD, 0xFFB3E5FC, Icons.Rounded.WaterDrop, "روزی که باران می‌بارید", 0.41f),
        "per_ch5_l14" to s(PER_HERO, LessonVisualMotif.DOVES_PEACE, 0xFF3949AB, 0xFFFFB74D, Icons.Rounded.Star, "داستان شجاعت", 0.49f),
        "per_ch5_l15" to s(PER_STORY, LessonVisualMotif.FABLE_LEAVES, 0xFF2E7D32, 0xFFA5D6A7, Icons.Rounded.Forest, "شعر زیبای کاجستان", 0.57f),

        "per_ch6_l16" to s(PER_SCI, LessonVisualMotif.SCHOLAR_QUILL, 0xFF4527A0, 0xFFFFD54F, Icons.Rounded.Biotech, "کودکی بوعلی‌سینا", 0.63f),
        "per_ch6_l17" to s(PER_SCI, LessonVisualMotif.WORK_GEARS, 0xFFE65100, 0xFFFFEE58, Icons.Rounded.Work, "ارزش کار و تلاش", 0.71f),

        // ==================== مطالعات اجتماعی (۲۱ درس) ====================
        "soc_ch1_l1" to s(SOC_GEO, LessonVisualMotif.HEARTS_CONNECT, 0xFF00838F, 0xFFFFD54F, Icons.Rounded.Forum, "ارتباط با دیگران", 0.05f),
        "soc_ch1_l2" to s(HED_NAT, LessonVisualMotif.POETRY_SPARKLES, 0xFFD81B60, 0xFFFFB74D, Icons.Rounded.Mood, "شناخت احساسات ما", 0.14f),
        "soc_ch1_l3" to s(HED_NAT, LessonVisualMotif.HEARTS_CONNECT, 0xFFC62828, 0xFFF8BBD0, Icons.Rounded.Favorite, "همدلی با دیگران", 0.22f),
        "soc_ch1_l4" to s(SOC_GEO, LessonVisualMotif.POPULATION_DOTS, 0xFF2E7D32, 0xFF81C784, Icons.Rounded.Groups, "من عضو گروه هستم", 0.30f),

        "soc_ch2_l5" to s(SOC_GEO, LessonVisualMotif.POPULATION_DOTS, 0xFF1565C0, 0xFF90CAF9, Icons.Rounded.Diversity3, "جمعیت ایران با یوزی", 0.38f),
        "soc_ch2_l6" to s(SOC_WATER, LessonVisualMotif.WATER_WAVES, 0xFF0277BD, 0xFF4DD0E1, Icons.Rounded.Waves, "منابع آب ایران", 0.46f),
        "soc_ch2_l7" to s(SOC_WATER, LessonVisualMotif.WORK_GEARS, 0xFF455A64, 0xFFFFB74D, Icons.Rounded.Factory, "نواحی صنعتی ایران", 0.54f),
        "soc_ch2_l8" to s(SOC_WATER, LessonVisualMotif.TRANSPORT_TRACK, 0xFFEF6C00, 0xFFFFE082, Icons.Rounded.Train, "جاده و راه‌آهن ایران", 0.62f),
        "soc_ch2_l9" to s(SOC_WATER, LessonVisualMotif.TRANSPORT_TRACK, 0xFF00695C, 0xFF80DEEA, Icons.Rounded.Flight, "سفر هوایی و دریایی", 0.70f),
        "soc_ch2_l10" to s(SOC_HIST, LessonVisualMotif.HISTORY_ARCH, 0xFF283593, 0xFFFFCA28, Icons.Rounded.AccountBalance, "اداره‌ی کشور ما", 0.78f),

        "soc_ch3_l11" to s(SOC_GEO, LessonVisualMotif.GLOBE_COMPASS, 0xFF00838F, 0xFFFFCC80, Icons.Rounded.Public, "کشورهای همسایه", 0.11f),
        "soc_ch3_l12" to s(SOC_GEO, LessonVisualMotif.EARTH_ORBIT, 0xFF1A237E, 0xFFFFEE58, Icons.Rounded.WbSunny, "حرکت‌های زمین", 0.21f),
        "soc_ch3_l13" to s(SOC_GEO, LessonVisualMotif.GLOBE_COMPASS, 0xFF2E7D32, 0xFF4FC3F7, Icons.Rounded.Landscape, "زندگی در جهان", 0.31f),

        "soc_ch4_l14" to s(HED_LANE, LessonVisualMotif.LANTERNS_GLOW, 0xFF00695C, 0xFFFFD54F, Icons.Rounded.Mosque, "بازگشت از سفر حج", 0.41f),
        "soc_ch4_l15" to s(HED_LANE, LessonVisualMotif.DOVES_PEACE, 0xFF1B5E20, 0xFFFFE082, Icons.Rounded.Star, "مدینه، شهر پیامبر", 0.51f),
        "soc_ch4_l16" to s(HED_LANE, LessonVisualMotif.LANTERNS_GLOW, 0xFFB71C1C, 0xFFFFAB91, Icons.Rounded.WbTwilight, "سفر به کربلا (۱)", 0.61f),
        "soc_ch4_l17" to s(HED_LANE, LessonVisualMotif.LANTERNS_GLOW, 0xFF880E4F, 0xFFFFD54F, Icons.Rounded.DirectionsBoat, "سفر به کربلا (۲)", 0.71f),

        "soc_ch5_l18" to s(SOC_HIST, LessonVisualMotif.HISTORY_ARCH, 0xFF6D4C41, 0xFFFFCA28, Icons.Rounded.AccountBalance, "حکومت ایرانیان مسلمان", 0.18f),
        "soc_ch5_l19" to s(SOC_HIST, LessonVisualMotif.TILE_MOSAIC, 0xFF00796B, 0xFFFFCC80, Icons.Rounded.School, "وزیران کاردان و شهرها", 0.29f),
        "soc_ch5_l20" to s(SOC_HIST, LessonVisualMotif.HISTORY_ARCH, 0xFF4E342E, 0xFFFF8A65, Icons.Rounded.Shield, "مقاومت در برابر هجوم", 0.40f),
        "soc_ch5_l21" to s(SOC_HIST, LessonVisualMotif.POTTERY_SWIRL, 0xFF1565C0, 0xFFFFD54F, Icons.Rounded.Construction, "بازسازی ویرانه‌ها", 0.53f),

        // ==================== هدیه‌های آسمان (۱۷ درس) ====================
        "hed_ch1_l1" to s(HED_NAT, LessonVisualMotif.FLOWERS_GIFT, 0xFFD81B60, 0xFFFFD54F, Icons.Rounded.CardGiftcard, "دسته‌گلی از آسمان", 0.03f),
        "hed_ch1_l2" to s(HED_LANE, LessonVisualMotif.SUN_CLOUDS, 0xFF00695C, 0xFFFFEE58, Icons.Rounded.WbSunny, "تنها او مهربان است", 0.11f),
        "hed_ch1_l3" to s(HED_LANE, LessonVisualMotif.DOVES_PEACE, 0xFF0277BD, 0xFFB3E5FC, Icons.Rounded.Spa, "الگوی بانوان مؤمن", 0.19f),
        "hed_ch1_l4" to s(HED_LANE, LessonVisualMotif.FESTIVAL_STARS, 0xFF283593, 0xFFFFD54F, Icons.Rounded.AutoAwesome, "معجزه‌ی الهی", 0.27f),
        "hed_ch1_l5" to s(HED_NAT, LessonVisualMotif.FLOWERS_GIFT, 0xFFC2185B, 0xFFF48FB1, Icons.Rounded.LocalFlorist, "گل صدبرگ دوستی", 0.35f),

        "hed_ch2_l6" to s(HED_NAT, LessonVisualMotif.HEARTS_CONNECT, 0xFF2E7D32, 0xFFFFCC80, Icons.Rounded.Handshake, "امانت‌داری و مال مردم", 0.43f),
        "hed_ch2_l7" to s(HED_NAT, LessonVisualMotif.RAINBOW_PRISM, 0xFF1565C0, 0xFFFF80AB, Icons.Rounded.Looks, "رنگین‌کمان جمعه", 0.51f),
        "hed_ch2_l8" to s(HED_LANE, LessonVisualMotif.SCROLL_MAIL, 0xFF6D4C41, 0xFFFFD54F, Icons.Rounded.Mail, "دو نامه و مهربانی", 0.59f),
        "hed_ch2_l9" to s(HED_NAT, LessonVisualMotif.FESTIVAL_STARS, 0xFFEF6C00, 0xFFFFEE58, Icons.Rounded.Celebration, "یک جهان جشن!", 0.67f),

        "hed_ch3_l10" to s(HED_LANE, LessonVisualMotif.WATER_WAVES, 0xFF00838F, 0xFF80DEEA, Icons.Rounded.WaterDrop, "در ساحل دجله", 0.15f),
        "hed_ch3_l11" to s(HED_LANE, LessonVisualMotif.FABLE_LEAVES, 0xFF1B5E20, 0xFFA5D6A7, Icons.Rounded.Park, "سروِ سربلند سامرا", 0.25f),
        "hed_ch3_l12" to s(HED_LANE, LessonVisualMotif.SUN_CLOUDS, 0xFFF57F17, 0xFFFFEE58, Icons.Rounded.WbSunny, "خورشید پشت ابر", 0.37f),

        "hed_ch4_l13" to s(HED_NAT, LessonVisualMotif.DOVES_PEACE, 0xFF00796B, 0xFFFFD54F, Icons.Rounded.Favorite, "کوچک‌های بزرگ!", 0.45f),
        "hed_ch4_l14" to s(HED_NAT, LessonVisualMotif.THEATER_CURTAIN, 0xFF8E24AA, 0xFFFFCC80, Icons.Rounded.TheaterComedy, "نمایش واقعی", 0.55f),
        "hed_ch4_l15" to s(HED_LANE, LessonVisualMotif.POETRY_SPARKLES, 0xFF5D4037, 0xFFFFE082, Icons.Rounded.MenuBook, "داستان پندآموز", 0.65f),
        "hed_ch4_l16" to s(HED_NAT, LessonVisualMotif.SCROLL_MAIL, 0xFF0277BD, 0xFFFFD54F, Icons.Rounded.Newspaper, "روزنامه‌های دیواری", 0.73f),
        "hed_ch4_l17" to s(HED_LANE, LessonVisualMotif.LANTERNS_GLOW, 0xFF3949AB, 0xFFFFEE58, Icons.Rounded.Edit, "نیایش و امید", 0.81f),

        // ==================== هنر (۳ درس) ====================
        "art_l1" to s(ART_MAIN, LessonVisualMotif.COLOR_PALETTE, 0xFFE91E63, 0xFFFFCA28, Icons.Rounded.Palette, "چرخه رنگ با یوزی", 0.10f),
        "art_l2_sym" to s(ART_MAIN, LessonVisualMotif.TILE_MOSAIC, 0xFF00838F, 0xFFFFB74D, Icons.Rounded.Brush, "کاشی‌کاری و تقارن", 0.34f),
        "art_l3_craft" to s(ART_MAIN, LessonVisualMotif.POTTERY_SWIRL, 0xFFBF360C, 0xFFFFD54F, Icons.Rounded.ColorLens, "سفال و صنایع دستی", 0.62f)
    )

    fun specFor(lesson: LessonModel): LessonCoverSpec {
        specs[lesson.id]?.let { return it }
        val fallbackPhase = (lesson.id.hashCode().and(0xFF)) / 255f
        return when (lesson.subjectId) {
            SubjectId.MATH -> s(MATH_NUM, LessonVisualMotif.NUMBERS_FLOAT, 0xFF1565C0, 0xFFFFCA28, Icons.Rounded.Calculate, "ریاضی با یوزی", fallbackPhase)
            SubjectId.SCIENCE -> s(SCI_LAB, LessonVisualMotif.MATTER_BUBBLES, 0xFF00838F, 0xFFFFD54F, Icons.Rounded.Science, "علوم با یوزی", fallbackPhase)
            SubjectId.PERSIAN -> s(PER_STORY, LessonVisualMotif.POETRY_SPARKLES, 0xFFAD1457, 0xFFFFCA28, Icons.Rounded.MenuBook, "فارسی با یوزی", fallbackPhase)
            SubjectId.SOCIAL -> s(SOC_GEO, LessonVisualMotif.GLOBE_COMPASS, 0xFF2E7D32, 0xFF4DD0E1, Icons.Rounded.Public, "مطالعات با یوزی", fallbackPhase)
            SubjectId.HEDIEHA -> s(HED_LANE, LessonVisualMotif.LANTERNS_GLOW, 0xFF00695C, 0xFFFFEE58, Icons.Rounded.AutoAwesome, "هدیه‌های آسمان با یوزی", fallbackPhase)
            SubjectId.ART -> s(ART_MAIN, LessonVisualMotif.COLOR_PALETTE, 0xFFD81B60, 0xFFFFCA28, Icons.Rounded.Palette, "هنر با یوزی", fallbackPhase)
        }
    }
}
