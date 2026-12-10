package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class NavSection(val label: String, val shortLabel: String) {
    HOME("Home", "Home"),
    ABOUT("About", "About"),
    NEWS("Gaming News", "News"),
    CHARACTERS("Characters", "Heroes"),
    WEAPONS("Weapons", "Armory"),
    VIDEOS("Videos", "Videos"),
    GALLERY("Gallery", "Gallery"),
    CONTACT("Contact", "Contact")
}

enum class NewsCategory(val label: String) {
    ALL("All Intel"),
    GAME_UPDATES("Latest Game Updates"),
    NEW_CHARACTERS("New Characters"),
    NEW_EVENTS("New Events"),
    GAME_MODES("New Game Modes"),
    GAMING_TIPS("Gaming Tips"),
    COMMUNITY_NEWS("Community News")
}

data class NewsItem(
    val id: String,
    val title: String,
    val summary: String,
    val fullContent: String,
    val category: NewsCategory,
    val dateLabel: String,
    val readTime: String,
    @DrawableRes val imageRes: Int,
    val isDemo: Boolean = true
)

data class GameCharacter(
    val id: String,
    val name: String,
    val codename: String,
    val role: String,
    val description: String,
    val specialAbilityName: String,
    val specialAbilityDesc: String,
    val accentColor: Color,
    val firepowerRating: Int,
    val mobilityRating: Int,
    val tacticalRating: Int,
    @DrawableRes val imageRes: Int? = null,
    val emblemInitials: String
)

enum class WeaponCategory(val label: String) {
    ALL("All Weapons"),
    ASSAULT_RIFLES("Assault Rifles"),
    SMGS("SMGs"),
    SNIPERS("Snipers"),
    SHOTGUNS("Shotguns"),
    PISTOLS("Pistols")
}

data class WeaponItem(
    val id: String,
    val name: String,
    val category: WeaponCategory,
    val description: String,
    val damage: Int,
    val fireRate: Int,
    val range: Int,
    val mobility: Int,
    val ammoType: String,
    val accentColor: Color
)

enum class VideoCategory(val label: String) {
    ALL("All Videos"),
    GAMEPLAY_HIGHLIGHTS("Gameplay Highlights"),
    HEADSHOT_MOMENTS("Headshot Moments"),
    FUNNY_MOMENTS("Funny Gaming Moments"),
    SQUAD_GAMEPLAY("Squad Gameplay"),
    TOURNAMENT_HIGHLIGHTS("Tournament Highlights")
}

data class VideoItem(
    val id: String,
    val title: String,
    val category: VideoCategory,
    val channelName: String,
    val duration: String,
    val views: String,
    val youtubeUrl: String,
    @DrawableRes val thumbnailRes: Int
)

enum class GalleryCategory(val label: String) {
    ALL("All Art"),
    CHARACTERS("Gaming Characters"),
    BATTLE_SCENES("Battle Royale Scenes"),
    ESPORTS_POSTERS("Esports Posters"),
    WALLPAPERS("Gaming Wallpapers"),
    SK_BRANDING("FREE FIRE SK Branding")
}

data class GalleryItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: GalleryCategory,
    @DrawableRes val imageRes: Int,
    val isPosterBadge: Boolean = false
)

data class SocialLink(
    val id: String,
    val platformName: String,
    val handle: String,
    val memberCount: String,
    val description: String,
    val placeholderUrl: String,
    val brandColor: Color
)

data class ContactFormState(
    val name: String = "",
    val email: String = "",
    val subject: String = "",
    val message: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val subjectError: String? = null,
    val messageError: String? = null,
    val isSubmitting: Boolean = false,
    val isSubmitted: Boolean = false,
    val submittedTicketId: String? = null
)
