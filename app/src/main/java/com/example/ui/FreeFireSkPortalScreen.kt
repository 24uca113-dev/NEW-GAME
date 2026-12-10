package com.example.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.NavSection
import com.example.ui.components.AboutSection
import com.example.ui.components.AnimatedEsportsBackdrop
import com.example.ui.components.CharacterDetailSheet
import com.example.ui.components.CharactersSection
import com.example.ui.components.CommunitySection
import com.example.ui.components.ContactSection
import com.example.ui.components.FooterSection
import com.example.ui.components.GalleryLightboxDialog
import com.example.ui.components.GallerySection
import com.example.ui.components.HeroSection
import com.example.ui.components.NavigationDrawerSheet
import com.example.ui.components.NewsDetailSheet
import com.example.ui.components.NewsSection
import com.example.ui.components.SkLogoMark
import com.example.ui.components.SkTopNavigationHeader
import com.example.ui.components.VideoDetailSheet
import com.example.ui.components.VideosSection
import com.example.ui.components.WeaponDetailSheet
import com.example.ui.components.WeaponsSection
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CarbonSurface
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.launch

private data class RailTab(
    val section: NavSection,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val primaryTabs = listOf(
    RailTab(NavSection.HOME, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    RailTab(NavSection.NEWS, "News", Icons.Filled.Newspaper, Icons.Outlined.Newspaper),
    RailTab(NavSection.CHARACTERS, "Heroes", Icons.Filled.Groups, Icons.Outlined.Groups),
    RailTab(NavSection.WEAPONS, "Armory", Icons.Filled.Shield, Icons.Outlined.Shield),
    RailTab(NavSection.GALLERY, "Media", Icons.Filled.Collections, Icons.Outlined.Collections),
    RailTab(NavSection.CONTACT, "Contact", Icons.Filled.Email, Icons.Outlined.Email)
)

// Indices in LazyColumn matching each NavSection
private const val INDEX_HERO = 0
private const val INDEX_ABOUT = 1
private const val INDEX_NEWS = 2
private const val INDEX_CHARACTERS = 3
private const val INDEX_WEAPONS = 4
private const val INDEX_VIDEOS = 5
private const val INDEX_GALLERY = 6
private const val INDEX_COMMUNITY = 7
private const val INDEX_CONTACT = 8

@Composable
fun FreeFireSkPortalScreen(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    var showMenuSheet by remember { mutableStateOf(false) }

    val scrollToSection: (NavSection) -> Unit = { section ->
        viewModel.setActiveSection(section)
        val targetIndex = when (section) {
            NavSection.HOME -> INDEX_HERO
            NavSection.ABOUT -> INDEX_ABOUT
            NavSection.NEWS -> INDEX_NEWS
            NavSection.CHARACTERS -> INDEX_CHARACTERS
            NavSection.WEAPONS -> INDEX_WEAPONS
            NavSection.VIDEOS -> INDEX_VIDEOS
            NavSection.GALLERY -> INDEX_GALLERY
            NavSection.CONTACT -> INDEX_CONTACT
        }
        coroutineScope.launch {
            listState.animateScrollToItem(targetIndex)
        }
    }

    val scrollToCommunity: () -> Unit = {
        coroutineScope.launch {
            listState.animateScrollToItem(INDEX_COMMUNITY)
        }
    }

    // Track active section dynamically while scrolling
    val visibleSection by remember {
        derivedStateOf {
            when (listState.firstVisibleItemIndex) {
                INDEX_HERO -> NavSection.HOME
                INDEX_ABOUT -> NavSection.ABOUT
                INDEX_NEWS -> NavSection.NEWS
                INDEX_CHARACTERS -> NavSection.CHARACTERS
                INDEX_WEAPONS -> NavSection.WEAPONS
                INDEX_VIDEOS -> NavSection.VIDEOS
                INDEX_GALLERY -> NavSection.GALLERY
                INDEX_COMMUNITY, INDEX_CONTACT -> NavSection.CONTACT
                else -> NavSection.CONTACT
            }
        }
    }

    LaunchedEffect(visibleSection) {
        viewModel.setActiveSection(visibleSection)
    }

    // Handle back button gracefully if drawer open or scrolled down
    BackHandler(enabled = showMenuSheet || listState.firstVisibleItemIndex > 0) {
        if (showMenuSheet) {
            showMenuSheet = false
        } else {
            scrollToSection(NavSection.HOME)
        }
    }

    fun launchExternalUrl(url: String, label: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            coroutineScope.launch {
                snackbarHostState.showSnackbar("Link ready: $label ($url)")
            }
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
    ) {
        val isWideScreen = maxWidth >= 600.dp
        val useNavRail = maxWidth >= 720.dp

        Scaffold(
            containerColor = ObsidianBlack,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = CarbonSurface,
                        contentColor = TextPrimary
                    ) {
                        primaryTabs.take(5).forEach { tab ->
                            val selected = uiState.activeSection == tab.section ||
                                (tab.section == NavSection.GALLERY && uiState.activeSection == NavSection.VIDEOS)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { scrollToSection(tab.section) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ElectricYellow,
                                    selectedTextColor = ElectricYellow,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted,
                                    indicatorColor = NeonCrimson.copy(alpha = 0.22f)
                                ),
                                modifier = Modifier.testTag("bottom_nav_${tab.section.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = CarbonSurface,
                        contentColor = TextPrimary,
                        modifier = Modifier
                            .fillMaxHeight()
                            .statusBarsPadding()
                    ) {
                        Spacer(modifier = Modifier.padding(top = 10.dp))
                        SkLogoMark(size = 38.dp)
                        Spacer(modifier = Modifier.padding(top = 16.dp))
                        primaryTabs.forEach { tab ->
                            val selected = uiState.activeSection == tab.section
                            NavigationRailItem(
                                selected = selected,
                                onClick = { scrollToSection(tab.section) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ElectricYellow,
                                    selectedTextColor = ElectricYellow,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted,
                                    indicatorColor = NeonCrimson.copy(alpha = 0.25f)
                                )
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .statusBarsPadding()
                ) {
                    SkTopNavigationHeader(
                        activeSection = uiState.activeSection,
                        onSelectSection = scrollToSection,
                        onOpenMenu = { showMenuSheet = true }
                    )

                    Box(modifier = Modifier.weight(1f)) {
                        AnimatedEsportsBackdrop()

                        LazyColumn(
                            state = listState,
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("main_portal_list"),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            item(key = "section_hero") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    HeroSection(
                                        onExploreClick = { scrollToSection(NavSection.NEWS) },
                                        onJoinCommunityClick = scrollToCommunity,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_about") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    AboutSection(isWideScreen = isWideScreen)
                                }
                            }

                            item(key = "section_news") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    NewsSection(
                                        newsItems = uiState.filteredNews,
                                        selectedCategory = uiState.selectedNewsCategory,
                                        bookmarkedIds = uiState.bookmarkedNewsIds,
                                        onSelectCategory = viewModel::selectNewsCategory,
                                        onOpenArticle = viewModel::openNewsDetail,
                                        onToggleBookmark = viewModel::toggleNewsBookmark,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_characters") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    CharactersSection(
                                        characters = uiState.characters,
                                        onSelectCharacter = viewModel::openCharacterDetail,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_weapons") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    WeaponsSection(
                                        weapons = uiState.filteredWeapons,
                                        selectedCategory = uiState.selectedWeaponCategory,
                                        onSelectCategory = viewModel::selectWeaponCategory,
                                        onSelectWeapon = viewModel::openWeaponDetail,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_videos") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    VideosSection(
                                        videos = uiState.filteredVideos,
                                        selectedCategory = uiState.selectedVideoCategory,
                                        onSelectCategory = viewModel::selectVideoCategory,
                                        onSelectVideo = viewModel::openVideoDetail,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_gallery") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    GallerySection(
                                        items = uiState.filteredGallery,
                                        selectedCategory = uiState.selectedGalleryCategory,
                                        likedIds = uiState.likedGalleryIds,
                                        onSelectCategory = viewModel::selectGalleryCategory,
                                        onOpenImage = viewModel::openGalleryDetail,
                                        onToggleLike = viewModel::toggleGalleryLike,
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_community") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    CommunitySection(
                                        socialLinks = uiState.socialLinks,
                                        onOpenSocialLink = { social ->
                                            launchExternalUrl(social.placeholderUrl, "${social.platformName} (Placeholder)")
                                        },
                                        isWideScreen = isWideScreen
                                    )
                                }
                            }

                            item(key = "section_contact") {
                                Box(modifier = Modifier.widthIn(max = 1120.dp)) {
                                    ContactSection(
                                        formState = uiState.contactForm,
                                        socialLinks = uiState.socialLinks,
                                        onNameChange = viewModel::onNameChanged,
                                        onEmailChange = viewModel::onEmailChanged,
                                        onSubjectChange = viewModel::onSubjectChanged,
                                        onMessageChange = viewModel::onMessageChanged,
                                        onSubmit = viewModel::submitContactForm,
                                        onResetConfirmation = viewModel::resetContactConfirmation,
                                        onOpenSocialLink = { social ->
                                            launchExternalUrl(social.placeholderUrl, "${social.platformName} (Placeholder)")
                                        }
                                    )
                                }
                            }

                            item(key = "section_footer") {
                                FooterSection(
                                    socialLinks = uiState.socialLinks,
                                    onNavigateSection = scrollToSection,
                                    onOpenSocialLink = { social ->
                                        launchExternalUrl(social.placeholderUrl, "${social.platformName} (Placeholder)")
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Overlays & Detail Modals
    if (showMenuSheet) {
        NavigationDrawerSheet(
            activeSection = uiState.activeSection,
            onSelectSection = scrollToSection,
            onDismiss = { showMenuSheet = false }
        )
    }

    uiState.activeNewsDetail?.let { newsItem ->
        NewsDetailSheet(
            item = newsItem,
            onDismiss = { viewModel.openNewsDetail(null) }
        )
    }

    uiState.activeCharacterDetail?.let { character ->
        CharacterDetailSheet(
            character = character,
            onDismiss = { viewModel.openCharacterDetail(null) }
        )
    }

    uiState.activeWeaponDetail?.let { weapon ->
        WeaponDetailSheet(
            weapon = weapon,
            onDismiss = { viewModel.openWeaponDetail(null) }
        )
    }

    uiState.activeVideoDetail?.let { video ->
        VideoDetailSheet(
            video = video,
            onWatchOnYouTube = { url ->
                viewModel.openVideoDetail(null)
                launchExternalUrl(url, video.title)
            },
            onDismiss = { viewModel.openVideoDetail(null) }
        )
    }

    uiState.activeGalleryDetail?.let { galleryItem ->
        GalleryLightboxDialog(
            item = galleryItem,
            onDismiss = { viewModel.openGalleryDetail(null) }
        )
    }
}
