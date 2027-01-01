package com.example.data

import com.example.R

/**
 * Single centralized file for Zarin Gallery branding, contact details,
 * 12 curated artworks, 4 exhibitions, represented artists, and EN/UR copy.
 * Replace any drawableRes or set imageUrl to swap in your own photography.
 */
object GalleryData {

    val galleryInfo = GalleryInfo(
        nameEn = "Zarin Gallery",
        nameUr = "زرین گیلری",
        taglineEn = "Contemporary Fine Art & Heritage",
        taglineUr = "عصری فنونِ لطیفہ اور ثقافتی ورثہ",
        cityEn = "Lahore, Pakistan",
        cityUr = "لاہور، پاکستان",
        addressEn = "14-B, MM Alam Road, Block K, Gulberg III, Lahore 54660",
        addressUr = "14-بی، ایم ایم عالم روڈ، بلاک کے، گلبرگ III، لاہور 54660",
        hoursEn = "Tuesday – Sunday  •  11:30 AM – 8:00 PM\nMonday: Private Appointments Only",
        hoursUr = "منگل تا اتوار  •  صبح 11:30 تا شام 8:00\nپیر: صرف نجی ملاقات کے لیے",
        phoneDisplay = "+92 300 458 2910",
        phoneDial = "+923004582910",
        whatsappDigits = "923004582910",
        email = "curator@zaringallery.pk",
        instagramUrl = "https://instagram.com/zaringallery.lahore",
        facebookUrl = "https://facebook.com/zaringallerylahore",
        tiktokUrl = "https://tiktok.com/@zaringallery",
        mapsUrl = "https://maps.google.com/?q=31.5092,74.3516",
        latitude = 31.5092,
        longitude = 74.3516
    )

    val heroSlides = listOf(
        HeroSlide(
            id = "hero-1",
            eyebrowEn = "AUTUMN CURATION • LAHORE",
            eyebrowUr = "خزاں نمائش • لاہور",
            titleEn = "Gold, Memory\n& Stillness",
            titleUr = "سونا، یادیں\nاور سکوت",
            subtitleEn = "Original oil paintings, monumental calligraphy, and luminous landscapes by Pakistani masters.",
            subtitleUr = "پاکستانی اساتذہ کی اصل آئل پینٹنگز، خطاطی اور دلکش مناظر کا منتخب مجموعہ۔",
            ctaEn = "Explore Collection",
            ctaUr = "مجموعہ دیکھیں",
            targetArtworkId = null,
            drawableRes = R.drawable.img_art_01
        ),
        HeroSlide(
            id = "hero-2",
            eyebrowEn = "FEATURED MASTERWORK",
            eyebrowUr = "نمایاں شاہکار",
            titleEn = "Nocturne at\nBadshahi Court",
            titleUr = "بادشاہی صحن\nکی شب",
            subtitleEn = "Kamran Siddiqui • Oil on Linen, 36 × 48 in",
            subtitleUr = "کامران صدیقی • کینوس پر آئل، 36 × 48 انچ",
            ctaEn = "View Artwork",
            ctaUr = "تصویر دیکھیں",
            targetArtworkId = "ZG-004",
            drawableRes = R.drawable.img_art_04
        ),
        HeroSlide(
            id = "hero-3",
            eyebrowEn = "NORTHERN LIGHT SERIES",
            eyebrowUr = "شمالی روشنی کا سلسلہ",
            titleEn = "Karakoram\nTwilight",
            titleUr = "قراقرم کا\nشفق",
            subtitleEn = "Impasto palette-knife visions of Hunza and the high glacial passes.",
            subtitleUr = "ہنزہ اور برف پوش دروں کے پُراثر رنگین مناظر۔",
            ctaEn = "Discover Piece",
            ctaUr = "مزید جانیں",
            targetArtworkId = "ZG-007",
            drawableRes = R.drawable.img_art_07
        )
    )

    val artworks: List<Artwork> = listOf(
        Artwork(
            id = "ZG-001",
            titleEn = "Nocturne in Gold Leaf",
            titleUr = "ورقِ زریں کی شب",
            artistEn = "Amina Farooq",
            artistUr = "آمنہ فاروق",
            category = ArtworkCategory.CALLIGRAPHY,
            mediumEn = "Oil & 24k Gold Leaf on Canvas",
            mediumUr = "کینوس پر آئل اور 24 قیراط ورقِ زریں",
            dimensionsInches = "36 × 48 in",
            areaSqInches = 1728,
            year = 2026,
            framingEn = "Hand-gilded walnut float frame",
            framingUr = "ہاتھ سے سنہرا اخروٹ فلوٹ فریم",
            pricePkr = 285000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = true,
            descriptionEn = "Sweeping abstract strokes inspired by classical Thuluth rhythm catch warm evening light against a velvety obsidian ground. Ideal as a focal piece for formal living rooms or executive studies.",
            descriptionUr = "ثُلث خطاطی کے آہنگ سے متاثر تجریدی لکیریں گہرے سیاہ پس منظر پر سنہری روشنی بکھیرتی ہیں۔ ڈرائنگ روم اور مطالعہ گاہ کے لیے نہایت موزوں۔",
            paletteTags = listOf("gold", "espresso", "ivory", "dark"),
            drawableRes = R.drawable.img_art_01
        ),
        Artwork(
            id = "ZG-002",
            titleEn = "Whispers of the Reed",
            titleUr = "قلم کی سرگوشیاں",
            artistEn = "Tariq Mahmood",
            artistUr = "طارق محمود",
            category = ArtworkCategory.CALLIGRAPHY,
            mediumEn = "Acrylic, Ink & Gold Pigment on Linen",
            mediumUr = "لینن پر ایکریلک، سیاہی اور سنہرا رنگ",
            dimensionsInches = "30 × 40 in",
            areaSqInches = 1200,
            year = 2025,
            framingEn = "Matte bronze shadow-box frame",
            framingUr = "میٹ برونز شیڈو باکس فریم",
            pricePkr = 195000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = false,
            descriptionEn = "Layered parchment ribbons weave across deep umber textures, evoking the timeless discipline of the reed pen in quiet contemplation.",
            descriptionUr = "گہرے بھورے رنگوں کے درمیان سنہری و بادامی تہیں روایتی قلم کی لطافت اور وقار کی عکاسی کرتی ہیں۔",
            paletteTags = listOf("amber", "ivory", "espresso", "warm"),
            drawableRes = R.drawable.img_art_02
        ),
        Artwork(
            id = "ZG-003",
            titleEn = "Sovereign Silence (Study III)",
            titleUr = "خاموشی کی شان (مطالعہ III)",
            artistEn = "Amina Farooq",
            artistUr = "آمنہ فاروق",
            category = ArtworkCategory.CALLIGRAPHY,
            mediumEn = "Monochrome Gilded Oil on Board",
            mediumUr = "بورڈ پر سنہری مونوکروم آئل",
            dimensionsInches = "24 × 30 in",
            areaSqInches = 720,
            year = 2026,
            framingEn = "Archival oak gallery frame",
            framingUr = "بلوط کا آرکائیول گیلری فریم",
            pricePkr = 128000,
            status = ArtworkStatus.RESERVED,
            isFeatured = false,
            descriptionEn = "An intimate bronze-toned meditation on sacred geometry and breath, scaled perfectly for hallways, foyers, or quiet reading corners.",
            descriptionUr = "مقدس جیومیٹری اور سکون پر مبنی ایک نفیس شاہکار، جو راہداری یا مطالعہ کے گوشے کے لیے بہترین انتخاب ہے۔",
            paletteTags = listOf("gold", "bronze", "minimal", "warm"),
            drawableRes = R.drawable.img_art_03
        ),
        Artwork(
            id = "ZG-004",
            titleEn = "Nocturne at Badshahi Court",
            titleUr = "بادشاہی صحن کی شب",
            artistEn = "Kamran Siddiqui",
            artistUr = "کامران صدیقی",
            category = ArtworkCategory.CITYSCAPES,
            mediumEn = "Impasto Oil on Belgian Linen",
            mediumUr = "بیلجیئن لینن پر امپاسٹو آئل",
            dimensionsInches = "48 × 36 in",
            areaSqInches = 1728,
            year = 2026,
            framingEn = "Deep antique-brass mitered frame",
            framingUr = "گہرا اینٹیک پیتل فریم",
            pricePkr = 360000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = true,
            descriptionEn = "Following monsoon rain, Lahore's grand marble courtyard becomes a mirror of twilight indigo and lantern amber. Thick palette-knife reflections shimmer across the lower plane.",
            descriptionUr = "بارش کے بعد بادشاہی مسجد کا سنگِ مرمر کا صحن نیلے شفق اور سنہری فانوسوں کا آئینہ بن جاتا ہے۔",
            paletteTags = listOf("indigo", "gold", "heritage", "lahore"),
            drawableRes = R.drawable.img_art_04
        ),
        Artwork(
            id = "ZG-005",
            titleEn = "Lanterns of the Inner Arch",
            titleUr = "اندرونِ محراب کے چراغ",
            artistEn = "Kamran Siddiqui",
            artistUr = "کامران صدیقی",
            category = ArtworkCategory.CITYSCAPES,
            mediumEn = "Oil on Stretched Canvas",
            mediumUr = "کینوس پر آئل پینٹنگ",
            dimensionsInches = "30 × 24 in",
            areaSqInches = 720,
            year = 2025,
            framingEn = "Dark espresso hardwood frame",
            framingUr = "گہرے اخروٹی لکڑی کا فریم",
            pricePkr = 165000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = false,
            descriptionEn = "An intimate nocturnal crop focusing on the glowing colonnade arches of the Walled City, balancing warmth and architectural mystery.",
            descriptionUr = "اندرون لاہور کے روشن محرابوں پر مرکوز ایک پُراسرار اور گرمجوش منظر۔",
            paletteTags = listOf("amber", "warm", "heritage", "dark"),
            drawableRes = R.drawable.img_art_05
        ),
        Artwork(
            id = "ZG-006",
            titleEn = "Monsoon Reflections, Lahore",
            titleUr = "مون سون کے عکس، لاہور",
            artistEn = "Nadia Qureshi",
            artistUr = "نادیہ قریشی",
            category = ArtworkCategory.OIL,
            mediumEn = "Heavy-Body Oil on Panel",
            mediumUr = "پینل پر گاڑھا آئل رنگ",
            dimensionsInches = "36 × 28 in",
            areaSqInches = 1008,
            year = 2024,
            framingEn = "Unframed gallery-wrapped edge",
            framingUr = "بغیر فریم گیلری ریپ کنارے",
            pricePkr = 210000,
            status = ArtworkStatus.SOLD,
            isFeatured = false,
            descriptionEn = "Softened dusk tones transform sandstone silhouettes into shimmering vertical ribbons of burnt sienna and slate blue.",
            descriptionUr = "شام کے نرم رنگ سرخ پتھر کے آثار کو عکسِ آب میں تحلیل کر دیتے ہیں۔",
            paletteTags = listOf("slate", "terracotta", "oil", "moody"),
            drawableRes = R.drawable.img_art_06
        ),
        Artwork(
            id = "ZG-007",
            titleEn = "Karakoram Twilight",
            titleUr = "قراقرم کا شفق",
            artistEn = "Salman Raza",
            artistUr = "سلمان رضا",
            category = ArtworkCategory.LANDSCAPES,
            mediumEn = "Palette-Knife Oil on Canvas",
            mediumUr = "کینوس پر پیلیٹ نائف آئل",
            dimensionsInches = "48 × 36 in",
            areaSqInches = 1728,
            year = 2026,
            framingEn = "Smoked teak gallery frame",
            framingUr = "اسموکڈ ٹیک گیلری فریم",
            pricePkr = 320000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = true,
            descriptionEn = "Autumn poplars blaze terracotta below jagged snow peaks kissed by the final amber light of Hunza. Built with sculptural impasto texture.",
            descriptionUr = "ہنزہ کی خزاں کے نارنجی درخت اور سنہری دھوپ میں نہائی برفیلے چوٹیاں، تہہ دار رنگوں کے ساتھ۔",
            paletteTags = listOf("mountain", "terracotta", "gold", "nature"),
            drawableRes = R.drawable.img_art_07
        ),
        Artwork(
            id = "ZG-008",
            titleEn = "Last Light on Rakaposhi",
            titleUr = "راکاپوشی پر آخری کرن",
            artistEn = "Salman Raza",
            artistUr = "سلمان رضا",
            category = ArtworkCategory.LANDSCAPES,
            mediumEn = "Oil on Archival Linen",
            mediumUr = "آرکائیول لینن پر آئل",
            dimensionsInches = "24 × 18 in",
            areaSqInches = 432,
            year = 2025,
            framingEn = "Slim champagne-gold leaf frame",
            framingUr = "پتلا شیمپین گولڈ فریم",
            pricePkr = 95000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = false,
            descriptionEn = "Focused strictly on the dramatic summit ridges rising through brooding cloud cover, ideal for contemporary offices or gifting.",
            descriptionUr = "بادلوں میں گھرے برف پوش سلسلوں کا دلفریب مطالعہ، جدید دفاتر کے لیے موزوں۔",
            paletteTags = listOf("ivory", "mountain", "compact", "gold"),
            drawableRes = R.drawable.img_art_08
        ),
        Artwork(
            id = "ZG-009",
            titleEn = "Sepia Pass, Hunza Valley",
            titleUr = "وادیِ ہنزہ کا سیپیا درہ",
            artistEn = "Farah Jabeen",
            artistUr = "فرح جبیں",
            category = ArtworkCategory.OIL,
            mediumEn = "Sepia Oil Glaze on Canvas",
            mediumUr = "کینوس پر سیپیا آئل گلیز",
            dimensionsInches = "36 × 24 in",
            areaSqInches = 864,
            year = 2024,
            framingEn = "Natural walnut bevel frame",
            framingUr = "قدرتی اخروٹ بیول فریم",
            pricePkr = 148000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = false,
            descriptionEn = "Treated like an archival nineteenth-century travel plate, this warm monochrome oil calms minimalist neutral interiors.",
            descriptionUr = "پرانی نایاب تصاویر کی یاد دلاتا یہ گرم مونوکروم شاہکار سادہ اور جدید کمروں میں سکون بھر دیتا ہے۔",
            paletteTags = listOf("sepia", "neutral", "minimal", "warm"),
            drawableRes = R.drawable.img_art_09
        ),
        Artwork(
            id = "ZG-010",
            titleEn = "Veil of Saffron & Clay",
            titleUr = "زعفران اور مٹی کا آنچل",
            artistEn = "Zoya Mansoor",
            artistUr = "زویا منصور",
            category = ArtworkCategory.ABSTRACT,
            mediumEn = "Mixed Media, Linen & Gold Leaf",
            mediumUr = "مکسڈ میڈیا، لینن اور ورقِ زریں",
            dimensionsInches = "40 × 54 in",
            areaSqInches = 2160,
            year = 2026,
            framingEn = "Museum dark ash float frame",
            framingUr = "میوزیم ڈارک ایش فلوٹ فریم",
            pricePkr = 420000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = true,
            descriptionEn = "A monumental sculptural canvas celebrating cracked gilded earth, burnt sienna drapes, and luminous parchment cream. Commands double-height walls.",
            descriptionUr = "قدرتی مٹی، تڑخے ہوئے سنہری ورق اور نرم کریم رنگوں کی یکجہتی سے تخلیق کردہ بڑا شاہکار۔",
            paletteTags = listOf("terracotta", "gold", "cream", "statement"),
            drawableRes = R.drawable.img_art_10
        ),
        Artwork(
            id = "ZG-011",
            titleEn = "Portrait of Autumn Light",
            titleUr = "روشنیِ خزاں کا مرقع",
            artistEn = "Zoya Mansoor",
            artistUr = "زویا منصور",
            category = ArtworkCategory.PORTRAITS,
            mediumEn = "Abstract Oil & Impasto on Linen",
            mediumUr = "لینن پر تجریدی آئل اور امپاسٹو",
            dimensionsInches = "28 × 36 in",
            areaSqInches = 1008,
            year = 2025,
            framingEn = "Brushed antique gold frame",
            framingUr = "برشڈ اینٹیک گولڈ فریم",
            pricePkr = 235000,
            status = ArtworkStatus.RESERVED,
            isFeatured = true,
            descriptionEn = "An evocative figurative abstraction hinting at traditional South Asian drapery, warmth, and poise without literal restraint.",
            descriptionUr = "مشرقی لباس اور وقار کی لطیف جھلک پیش کرتا ہوا ایک تجریدی پورٹریٹ۔",
            paletteTags = listOf("portrait", "warm", "sienna", "gold"),
            drawableRes = R.drawable.img_art_11
        ),
        Artwork(
            id = "ZG-012",
            titleEn = "Ember & Parchment Figure",
            titleUr = "انگور و ورق کا پیکر",
            artistEn = "Bilal Hameed",
            artistUr = "بلال حمید",
            category = ArtworkCategory.PORTRAITS,
            mediumEn = "Oil & Natural Earth Pigments",
            mediumUr = "آئل اور قدرتی زمینی رنگ",
            dimensionsInches = "22 × 28 in",
            areaSqInches = 616,
            year = 2024,
            framingEn = "Hand-rubbed ebony wood frame",
            framingUr = "سیاہ آبنوس لکڑی کا فریم",
            pricePkr = 115000,
            status = ArtworkStatus.AVAILABLE,
            isFeatured = false,
            descriptionEn = "Rich earth pigments carved over raw woven linen create a meditative presence suited to intimate collector walls and bedrooms.",
            descriptionUr = "خام لینن پر قدرتی رنگوں کی تہوں سے سجا ایک پرکشش فن پارہ، ذاتی کمروں کے لیے موزوں۔",
            paletteTags = listOf("earth", "espresso", "compact", "portrait"),
            drawableRes = R.drawable.img_art_12
        )
    )

    val exhibitions: List<Exhibition> = listOf(
        Exhibition(
            id = "EX-001",
            titleEn = "Nocturnes in Gold & Umber",
            titleUr = "سونے اور مٹی کے شبانہ نغمے",
            dateLabelEn = "14 – 28 February 2027",
            dateLabelUr = "14 تا 28 فروری 2027",
            // 14 Feb 2027 18:00 PKT -> 13:00 UTC
            startEpochMillis = 1802610000000L,
            endEpochMillis = 1802620800000L,
            timeLabelEn = "Opening Night: 6:00 PM – 9:00 PM",
            timeLabelUr = "افتتاحی شام: 6:00 تا 9:00 بجے",
            statusEn = "Upcoming",
            statusUr = "آنے والی",
            isUpcoming = true,
            curatorEn = "Curated by Mehwish Raza",
            curatorUr = "کیوریٹر: مہوش رضا",
            venueEn = "Main Hall, Zarin Gallery, Gulberg III, Lahore",
            venueUr = "مرکزی ہال، زرین گیلری، گلبرگ III، لاہور",
            descriptionEn = "Bringing together eighteen new gilded works by Amina Farooq, Kamran Siddiqui, and Zoya Mansoor exploring light, devotion, and nocturnal stillness across contemporary Pakistan.",
            descriptionUr = "آمنہ فاروق، کامران صدیقی اور زویا منصور کے اٹھارہ نئے سنہری فن پاروں پر مشتمل ایک شاندار نمائش، جو روشنی، عقیدت اور شب کی خاموشی کو اجاگر کرتی ہے۔",
            drawableRes = R.drawable.img_exhibition_hero
        ),
        Exhibition(
            id = "EX-002",
            titleEn = "Peaks of the North",
            titleUr = "شمال کی بلندیاں",
            dateLabelEn = "1 – 20 January 2027",
            dateLabelUr = "1 تا 20 جنوری 2027",
            startEpochMillis = 1798804800000L,
            endEpochMillis = 1798815600000L,
            timeLabelEn = "Daily Viewing: 11:30 AM – 8:00 PM",
            timeLabelUr = "روزانہ اوقات: صبح 11:30 تا شام 8:00",
            statusEn = "Current",
            statusUr = "جاری",
            isUpcoming = false,
            curatorEn = "Curated by Saad Ali",
            curatorUr = "کیوریٹر: سعد علی",
            venueEn = "West Salon, Zarin Gallery, Lahore",
            venueUr = "ویسٹ سیلون، زرین گیلری، لاہور",
            descriptionEn = "Solo showcase of Salman Raza's sweeping palette-knife studies painted after his autumn residency in Hunza and Passu.",
            descriptionUr = "ہنزہ اور پسو میں سلمان رضا کے قیام کے دوران تخلیق کردہ دلکش مناظر کی منفرد نمائش۔",
            drawableRes = R.drawable.img_art_07
        ),
        Exhibition(
            id = "EX-003",
            titleEn = "Script & Silence: Modern Calligraphy",
            titleUr = "حرف اور سکوت: جدید خطاطی",
            dateLabelEn = "10 – 25 November 2026",
            dateLabelUr = "10 تا 25 نومبر 2026",
            startEpochMillis = 1794312000000L,
            endEpochMillis = 1794322800000L,
            timeLabelEn = "Concluded Exhibition",
            timeLabelUr = "اختتام پذیر نمائش",
            statusEn = "Past",
            statusUr = "گزشتہ",
            isUpcoming = false,
            curatorEn = "Curated by Mehwish Raza",
            curatorUr = "کیوریٹر: مہوش رضا",
            venueEn = "Main Hall, Zarin Gallery, Lahore",
            venueUr = "مرکزی ہال، زرین گیلری، لاہور",
            descriptionEn = "A dialogue between classical nastaliq masters and young abstractionists working with gold leaf, linen, and natural inks.",
            descriptionUr = "کلاسیکی نستعلیق اساتذہ اور نوجوان تجریدی فنکاروں کے مابین رنگ و حرف کا خوبصورت مکالمہ۔",
            drawableRes = R.drawable.img_art_02
        ),
        Exhibition(
            id = "EX-004",
            titleEn = "Walled City After Rain",
            titleUr = "بارش کے بعد اندرونِ شہر",
            dateLabelEn = "5 – 18 October 2026",
            dateLabelUr = "5 تا 18 اکتوبر 2026",
            startEpochMillis = 1791201600000L,
            endEpochMillis = 1791212400000L,
            timeLabelEn = "Concluded Exhibition",
            timeLabelUr = "اختتام پذیر نمائش",
            statusEn = "Past",
            statusUr = "گزشتہ",
            isUpcoming = false,
            curatorEn = "Curated by Hina Kamran",
            curatorUr = "کیوریٹر: حنا کامران",
            venueEn = "Courtyard Pavilion, Zarin Gallery",
            venueUr = "کورٹ یارڈ پویلین، زرین گیلری",
            descriptionEn = "Celebrating historic Mughal masonry, jharokhas, and twilight courtyards reimagined through impasto oil painting.",
            descriptionUr = "مغل تعمیرات، جھروکوں اور بارش میں بھیگے تاریخی صحنوں کی خوبصورت عکاسی۔",
            drawableRes = R.drawable.img_art_05
        )
    )

    val artists = listOf(
        ArtistProfile("Amina Farooq", "آمنہ فاروق", "Calligraphy & Gold Leaf", "خطاطی اور ورقِ زریں", "Lahore", "لاہور"),
        ArtistProfile("Kamran Siddiqui", "کامران صدیقی", "Heritage Cityscapes", "تاریخی شہری مناظر", "Lahore", "لاہور"),
        ArtistProfile("Salman Raza", "سلمان رضا", "Mountain Impasto", "پہاڑی مناظر", "Islamabad", "اسلام آباد"),
        ArtistProfile("Zoya Mansoor", "زویا منصور", "Abstract & Figurative", "تجریدی اور پورٹریٹ", "Karachi", "کراچی"),
        ArtistProfile("Tariq Mahmood", "طارق محمود", "Modern Script", "جدید خطاطی", "Multan", "ملتان"),
        ArtistProfile("Bilal Hameed", "بلال حمید", "Earth Pigment Portraits", "قدرتی رنگ پورٹریٹ", "Peshawar", "پشاور")
    )

    val commissionArtTypesEn = listOf("Oil Painting", "Calligraphy", "Portrait", "Landscape", "Cityscape", "Abstract")
    val commissionArtTypesUr = listOf("آئل پینٹنگ", "خطاطی", "پورٹریٹ", "منظر کشی", "شہری منظر", "تجریدی فن")

    val commissionSizes = listOf("24 × 30 in", "30 × 40 in", "36 × 48 in", "48 × 60 in", "Custom Wall Size")

    val commissionBudgets = listOf(
        "PKR 75,000 – 150,000",
        "PKR 150,000 – 300,000",
        "PKR 300,000 – 600,000",
        "PKR 600,000+"
    )

    fun categoryLabel(category: ArtworkCategory, lang: AppLanguage): String = when (category) {
        ArtworkCategory.ALL -> if (lang == AppLanguage.UR) "سب" else "All"
        ArtworkCategory.OIL -> if (lang == AppLanguage.UR) "آئل پینٹنگز" else "Oil Paintings"
        ArtworkCategory.PORTRAITS -> if (lang == AppLanguage.UR) "پورٹریٹس" else "Portraits"
        ArtworkCategory.CALLIGRAPHY -> if (lang == AppLanguage.UR) "خطاطی" else "Calligraphy"
        ArtworkCategory.LANDSCAPES -> if (lang == AppLanguage.UR) "مناظر" else "Landscapes"
        ArtworkCategory.CITYSCAPES -> if (lang == AppLanguage.UR) "شہری مناظر" else "Cityscapes"
        ArtworkCategory.ABSTRACT -> if (lang == AppLanguage.UR) "تجریدی" else "Abstract"
    }

    fun statusLabel(status: ArtworkStatus, lang: AppLanguage): String = when (status) {
        ArtworkStatus.AVAILABLE -> if (lang == AppLanguage.UR) "دستیاب" else "Available"
        ArtworkStatus.RESERVED -> if (lang == AppLanguage.UR) "محفوظ" else "Reserved"
        ArtworkStatus.SOLD -> if (lang == AppLanguage.UR) "فروخت شدہ" else "Sold"
    }

    fun sortLabel(sort: GallerySort, lang: AppLanguage): String = when (sort) {
        GallerySort.NEWEST -> if (lang == AppLanguage.UR) "تازہ ترین" else "Newest"
        GallerySort.PRICE_LOW -> if (lang == AppLanguage.UR) "قیمت: کم سے زیادہ" else "Price: Low–High"
        GallerySort.PRICE_HIGH -> if (lang == AppLanguage.UR) "قیمت: زیادہ سے کم" else "Price: High–Low"
        GallerySort.SIZE_LARGEST -> if (lang == AppLanguage.UR) "بڑا سائز" else "Size: Largest"
    }

    fun formatPkr(amount: Long, lang: AppLanguage): String {
        val formatted = "%,d".format(amount)
        return if (lang == AppLanguage.UR) "روپے $formatted" else "PKR $formatted"
    }

    fun artworkById(id: String): Artwork? = artworks.find { it.id == id }
}
