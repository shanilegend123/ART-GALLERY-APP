package com.example.data

import androidx.annotation.DrawableRes

enum class AppLanguage {
    EN, UR
}

enum class ArtworkCategory(val id: String) {
    ALL("all"),
    OIL("oil"),
    PORTRAITS("portraits"),
    CALLIGRAPHY("calligraphy"),
    LANDSCAPES("landscapes"),
    CITYSCAPES("cityscapes"),
    ABSTRACT("abstract");
}

enum class ArtworkStatus {
    AVAILABLE, RESERVED, SOLD
}

enum class GallerySort {
    NEWEST, PRICE_LOW, PRICE_HIGH, SIZE_LARGEST
}

enum class GalleryTab(val route: String) {
    HOME("home"),
    GALLERY("gallery"),
    EXHIBITIONS("exhibitions"),
    FAVOURITES("favourites"),
    CONTACT("contact")
}

sealed interface AppScreen {
    data class Tab(val tab: GalleryTab) : AppScreen
    data class ArtworkDetail(val artworkId: String) : AppScreen
    data object Commission : AppScreen
    data object About : AppScreen
}

data class Artwork(
    val id: String,
    val titleEn: String,
    val titleUr: String,
    val artistEn: String,
    val artistUr: String,
    val category: ArtworkCategory,
    val mediumEn: String,
    val mediumUr: String,
    val dimensionsInches: String,
    val areaSqInches: Int,
    val year: Int,
    val framingEn: String,
    val framingUr: String,
    val pricePkr: Long,
    val status: ArtworkStatus,
    val isFeatured: Boolean,
    val descriptionEn: String,
    val descriptionUr: String,
    val paletteTags: List<String>,
    @DrawableRes val drawableRes: Int,
    // Optional remote URL so gallery owner can drop in Unsplash/CDN links later.
    val imageUrl: String? = null
) {
    fun title(lang: AppLanguage) = if (lang == AppLanguage.UR) titleUr else titleEn
    fun artist(lang: AppLanguage) = if (lang == AppLanguage.UR) artistUr else artistEn
    fun medium(lang: AppLanguage) = if (lang == AppLanguage.UR) mediumUr else mediumEn
    fun framing(lang: AppLanguage) = if (lang == AppLanguage.UR) framingUr else framingEn
    fun description(lang: AppLanguage) = if (lang == AppLanguage.UR) descriptionUr else descriptionEn
}

data class HeroSlide(
    val id: String,
    val eyebrowEn: String,
    val eyebrowUr: String,
    val titleEn: String,
    val titleUr: String,
    val subtitleEn: String,
    val subtitleUr: String,
    val ctaEn: String,
    val ctaUr: String,
    val targetArtworkId: String? = null,
    @DrawableRes val drawableRes: Int
) {
    fun eyebrow(lang: AppLanguage) = if (lang == AppLanguage.UR) eyebrowUr else eyebrowEn
    fun title(lang: AppLanguage) = if (lang == AppLanguage.UR) titleUr else titleEn
    fun subtitle(lang: AppLanguage) = if (lang == AppLanguage.UR) subtitleUr else subtitleEn
    fun cta(lang: AppLanguage) = if (lang == AppLanguage.UR) ctaUr else ctaEn
}

data class Exhibition(
    val id: String,
    val titleEn: String,
    val titleUr: String,
    val dateLabelEn: String,
    val dateLabelUr: String,
    val startEpochMillis: Long,
    val endEpochMillis: Long,
    val timeLabelEn: String,
    val timeLabelUr: String,
    val statusEn: String,
    val statusUr: String,
    val isUpcoming: Boolean,
    val curatorEn: String,
    val curatorUr: String,
    val venueEn: String,
    val venueUr: String,
    val descriptionEn: String,
    val descriptionUr: String,
    @DrawableRes val drawableRes: Int
) {
    fun title(lang: AppLanguage) = if (lang == AppLanguage.UR) titleUr else titleEn
    fun dateLabel(lang: AppLanguage) = if (lang == AppLanguage.UR) dateLabelUr else dateLabelEn
    fun timeLabel(lang: AppLanguage) = if (lang == AppLanguage.UR) timeLabelUr else timeLabelEn
    fun status(lang: AppLanguage) = if (lang == AppLanguage.UR) statusUr else statusEn
    fun curator(lang: AppLanguage) = if (lang == AppLanguage.UR) curatorUr else curatorEn
    fun venue(lang: AppLanguage) = if (lang == AppLanguage.UR) venueUr else venueEn
    fun description(lang: AppLanguage) = if (lang == AppLanguage.UR) descriptionUr else descriptionEn
}

data class ArtistProfile(
    val nameEn: String,
    val nameUr: String,
    val specialtyEn: String,
    val specialtyUr: String,
    val cityEn: String,
    val cityUr: String
)

data class GalleryInfo(
    val nameEn: String,
    val nameUr: String,
    val taglineEn: String,
    val taglineUr: String,
    val cityEn: String,
    val cityUr: String,
    val addressEn: String,
    val addressUr: String,
    val hoursEn: String,
    val hoursUr: String,
    val phoneDisplay: String,
    val phoneDial: String,
    val whatsappDigits: String,
    val email: String,
    val instagramUrl: String,
    val facebookUrl: String,
    val tiktokUrl: String,
    val mapsUrl: String,
    val latitude: Double,
    val longitude: Double
) {
    fun name(lang: AppLanguage) = if (lang == AppLanguage.UR) nameUr else nameEn
    fun tagline(lang: AppLanguage) = if (lang == AppLanguage.UR) taglineUr else taglineEn
    fun city(lang: AppLanguage) = if (lang == AppLanguage.UR) cityUr else cityEn
    fun address(lang: AppLanguage) = if (lang == AppLanguage.UR) addressUr else addressEn
    fun hours(lang: AppLanguage) = if (lang == AppLanguage.UR) hoursUr else hoursEn
}

data class EnquiryDraft(
    val name: String = "",
    val phone: String = "",
    val message: String = ""
)

data class CommissionDraft(
    val artType: String = "Oil Painting",
    val size: String = "36 × 48 in",
    val budget: String = "PKR 150,000 – 300,000",
    val notes: String = ""
)

data class AdvisorMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val recommendedIds: List<String> = emptyList(),
    val isStreaming: Boolean = false
)

sealed interface AdvisorUiState {
    data object Idle : AdvisorUiState
    data object Thinking : AdvisorUiState
    data class Error(val message: String) : AdvisorUiState
}
