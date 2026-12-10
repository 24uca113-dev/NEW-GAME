package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GamingContentRepository
import com.example.model.ContactFormState
import com.example.model.GalleryCategory
import com.example.model.GalleryItem
import com.example.model.GameCharacter
import com.example.model.NavSection
import com.example.model.NewsCategory
import com.example.model.NewsItem
import com.example.model.SocialLink
import com.example.model.VideoCategory
import com.example.model.VideoItem
import com.example.model.WeaponCategory
import com.example.model.WeaponItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MainUiState(
    val activeSection: NavSection = NavSection.HOME,
    val selectedNewsCategory: NewsCategory = NewsCategory.ALL,
    val selectedWeaponCategory: WeaponCategory = WeaponCategory.ALL,
    val selectedVideoCategory: VideoCategory = VideoCategory.ALL,
    val selectedGalleryCategory: GalleryCategory = GalleryCategory.ALL,
    val newsItems: List<NewsItem> = GamingContentRepository.newsItems,
    val characters: List<GameCharacter> = GamingContentRepository.characters,
    val weapons: List<WeaponItem> = GamingContentRepository.weapons,
    val videos: List<VideoItem> = GamingContentRepository.videos,
    val galleryItems: List<GalleryItem> = GamingContentRepository.galleryItems,
    val socialLinks: List<SocialLink> = GamingContentRepository.socialLinks,
    val activeNewsDetail: NewsItem? = null,
    val activeCharacterDetail: GameCharacter? = null,
    val activeWeaponDetail: WeaponItem? = null,
    val activeVideoDetail: VideoItem? = null,
    val activeGalleryDetail: GalleryItem? = null,
    val likedGalleryIds: Set<String> = emptySet(),
    val bookmarkedNewsIds: Set<String> = emptySet(),
    val contactForm: ContactFormState = ContactFormState()
) {
    val filteredNews: List<NewsItem>
        get() = if (selectedNewsCategory == NewsCategory.ALL) newsItems
        else newsItems.filter { it.category == selectedNewsCategory }

    val filteredWeapons: List<WeaponItem>
        get() = if (selectedWeaponCategory == WeaponCategory.ALL) weapons
        else weapons.filter { it.category == selectedWeaponCategory }

    val filteredVideos: List<VideoItem>
        get() = if (selectedVideoCategory == VideoCategory.ALL) videos
        else videos.filter { it.category == selectedVideoCategory }

    val filteredGallery: List<GalleryItem>
        get() = if (selectedGalleryCategory == GalleryCategory.ALL) galleryItems
        else galleryItems.filter { it.category == selectedGalleryCategory }
}

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun setActiveSection(section: NavSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun selectNewsCategory(category: NewsCategory) {
        _uiState.update { it.copy(selectedNewsCategory = category) }
    }

    fun selectWeaponCategory(category: WeaponCategory) {
        _uiState.update { it.copy(selectedWeaponCategory = category) }
    }

    fun selectVideoCategory(category: VideoCategory) {
        _uiState.update { it.copy(selectedVideoCategory = category) }
    }

    fun selectGalleryCategory(category: GalleryCategory) {
        _uiState.update { it.copy(selectedGalleryCategory = category) }
    }

    fun openNewsDetail(item: NewsItem?) {
        _uiState.update { it.copy(activeNewsDetail = item) }
    }

    fun openCharacterDetail(character: GameCharacter?) {
        _uiState.update { it.copy(activeCharacterDetail = character) }
    }

    fun openWeaponDetail(weapon: WeaponItem?) {
        _uiState.update { it.copy(activeWeaponDetail = weapon) }
    }

    fun openVideoDetail(video: VideoItem?) {
        _uiState.update { it.copy(activeVideoDetail = video) }
    }

    fun openGalleryDetail(item: GalleryItem?) {
        _uiState.update { it.copy(activeGalleryDetail = item) }
    }

    fun toggleNewsBookmark(id: String) {
        _uiState.update { state ->
            val updated = if (id in state.bookmarkedNewsIds) {
                state.bookmarkedNewsIds - id
            } else {
                state.bookmarkedNewsIds + id
            }
            state.copy(bookmarkedNewsIds = updated)
        }
    }

    fun toggleGalleryLike(id: String) {
        _uiState.update { state ->
            val updated = if (id in state.likedGalleryIds) {
                state.likedGalleryIds - id
            } else {
                state.likedGalleryIds + id
            }
            state.copy(likedGalleryIds = updated)
        }
    }

    fun onNameChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    name = value,
                    nameError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onEmailChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    email = value,
                    emailError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onSubjectChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    subject = value,
                    subjectError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onMessageChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    message = value,
                    messageError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun submitContactForm() {
        val form = _uiState.value.contactForm
        val trimmedName = form.name.trim()
        val trimmedEmail = form.email.trim()
        val trimmedSubject = form.subject.trim()
        val trimmedMessage = form.message.trim()

        val nameError = when {
            trimmedName.isEmpty() -> "Player name is required"
            trimmedName.length < 2 -> "Enter at least 2 characters"
            else -> null
        }

        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        val emailError = when {
            trimmedEmail.isEmpty() -> "Email address is required"
            !emailRegex.matches(trimmedEmail) -> "Enter a valid email address"
            else -> null
        }

        val subjectError = when {
            trimmedSubject.isEmpty() -> "Subject is required"
            trimmedSubject.length < 3 -> "Subject must be at least 3 characters"
            else -> null
        }

        val messageError = when {
            trimmedMessage.isEmpty() -> "Message cannot be empty"
            trimmedMessage.length < 10 -> "Write at least 10 characters"
            else -> null
        }

        if (nameError != null || emailError != null || subjectError != null || messageError != null) {
            _uiState.update {
                it.copy(
                    contactForm = form.copy(
                        nameError = nameError,
                        emailError = emailError,
                        subjectError = subjectError,
                        messageError = messageError
                    )
                )
            }
            return
        }

        _uiState.update {
            it.copy(contactForm = form.copy(isSubmitting = true))
        }

        viewModelScope.launch {
            delay(650)
            val ticketId = "SK-${(1000..9999).random()}"
            _uiState.update {
                it.copy(
                    contactForm = ContactFormState(
                        isSubmitting = false,
                        isSubmitted = true,
                        submittedTicketId = ticketId
                    )
                )
            }
        }
    }

    fun resetContactConfirmation() {
        _uiState.update {
            it.copy(contactForm = ContactFormState())
        }
    }
}
