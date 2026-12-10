package com.example.data

import com.example.R
import com.example.model.GalleryCategory
import com.example.model.GalleryItem
import com.example.model.GameCharacter
import com.example.model.NewsCategory
import com.example.model.NewsItem
import com.example.model.SocialLink
import com.example.model.VideoCategory
import com.example.model.VideoItem
import com.example.model.WeaponCategory
import com.example.model.WeaponItem
import com.example.ui.theme.AmberFire
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CyberTeal
import com.example.ui.theme.DiscordIndigo
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.FacebookBlue
import com.example.ui.theme.InstagramRose
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonGold
import com.example.ui.theme.YouTubeRed

object GamingContentRepository {

    val newsItems: List<NewsItem> = listOf(
        NewsItem(
            id = "news_1",
            title = "OB48 Crimson Horizon Patch Preview: Dynamic Storm Zones",
            summary = "Sample patch breakdown covering faster early-game rotations, loot vault upgrades, and weapon recoil tuning.",
            fullContent = "DEMO ARTICLE: The upcoming Crimson Horizon update introduces high-intensity shrink timings in mid-game zones, redesigned tactical supply vaults across major drop spots, and refined recoil stabilization for Assault Rifles and SMGs. Squads will also notice improved armor repair kits and faster revival beacon channels during Clash Squad rounds.",
            category = NewsCategory.GAME_UPDATES,
            dateLabel = "DEMO • DEC 2026",
            readTime = "3 min read",
            imageRes = R.drawable.img_hero_battle_1796883736947,
            isDemo = true
        ),
        NewsItem(
            id = "news_2",
            title = "New Striker Revealed: Ignis SK Enters the Drop Zone",
            summary = "Meet Ignis SK, an aggressive breacher equipped with Thermal Surge to break defensive gloo setups.",
            fullContent = "DEMO ARTICLE: Ignis SK brings explosive entry-fragging utility to competitive squads. Triggering Thermal Surge briefly boosts sprint speed and superheats close-range rounds against enemy deployable cover, making Ignis SK a top pick for rushers and Clash Squad captains.",
            category = NewsCategory.NEW_CHARACTERS,
            dateLabel = "DEMO • DEC 2026",
            readTime = "2 min read",
            imageRes = R.drawable.img_char_blaze_1796883736081,
            isDemo = true
        ),
        NewsItem(
            id = "news_3",
            title = "Solar Flare Festival Event: Unlock Neon Crest Rewards",
            summary = "Complete daily squad drop missions during the weekend festival to claim themed bundles and weapon skins.",
            fullContent = "DEMO ARTICLE: Drop in with your 4-player squad during the Solar Flare Festival to earn Neon Tokens from eliminations, survival minutes, and Booyah streaks. Trade tokens at the event exchange hub for animated banner frames, parachute trails, and armory trial cards.",
            category = NewsCategory.NEW_EVENTS,
            dateLabel = "DEMO • DEC 2026",
            readTime = "4 min read",
            imageRes = R.drawable.img_esports_arena_1796883736600,
            isDemo = true
        ),
        NewsItem(
            id = "news_4",
            title = "New Mode Spotlight: Overdrive 4v4 Neon Arena",
            summary = "Zero-downtime tactical rounds with rotating loadout drops, double ability recharge, and sudden-death zones.",
            fullContent = "DEMO ARTICLE: Overdrive 4v4 pits two elite squads inside compact neon arenas with accelerated cooldowns and instant economy bonuses. Every third round activates Overcharge crates holding upgraded sniper and shotgun blueprints for high-stakes clutches.",
            category = NewsCategory.GAME_MODES,
            dateLabel = "DEMO • DEC 2026",
            readTime = "3 min read",
            imageRes = R.drawable.img_weapon_arsenal_1796883737809,
            isDemo = true
        ),
        NewsItem(
            id = "news_5",
            title = "Pro Aim Guide: Mastering Drag Headshots & Peek Timing",
            summary = "Dial in your red-dot sensitivity, crosshair placement, and counter-strafe rhythm for crisp one-tap eliminations.",
            fullContent = "DEMO ARTICLE: Consistent headshots start before you fire. Keep your center reticle aligned at chest-to-collar height while rotating around corners, then execute a smooth upward swipe scaled to target distance. Pair this with quick crouch-gloo cancels after every burst.",
            category = NewsCategory.GAMING_TIPS,
            dateLabel = "DEMO • DEC 2026",
            readTime = "5 min read",
            imageRes = R.drawable.img_char_volt_1796883737501,
            isDemo = true
        ),
        NewsItem(
            id = "news_6",
            title = "FREE FIRE SK Community Scrims Season 4 Registration Open",
            summary = "Weekend custom-room scrimmages for solo duelists and 4-player squads across regional leaderboards.",
            fullContent = "DEMO ARTICLE: Join our community captains every Friday and Saturday night for structured 12-team battle royale scrims. Top squads earn spotlight features in the FREE FIRE SK Video Gallery and priority invites to our monthly Grand Championship showmatch.",
            category = NewsCategory.COMMUNITY_NEWS,
            dateLabel = "DEMO • DEC 2026",
            readTime = "2 min read",
            imageRes = R.drawable.ic_launcher_sk_art_1796883735497,
            isDemo = true
        )
    )

    val characters: List<GameCharacter> = listOf(
        GameCharacter(
            id = "char_ignis",
            name = "Ignis SK",
            codename = "CRIMSON BREACHER",
            role = "Entry Fragger",
            description = "A fearless frontline rusher forged in high-stakes arena scrims. Ignis SK thrives in chaotic close-quarter pushes where split-second aggression decides the Booyah.",
            specialAbilityName = "Thermal Surge",
            specialAbilityDesc = "Active: Ignites tactical exo-armor for 6s, increasing movement speed by 18% and dealing +25% bonus damage to enemy deployable shields and gloo barriers.",
            accentColor = NeonCrimson,
            firepowerRating = 94,
            mobilityRating = 89,
            tacticalRating = 80,
            imageRes = R.drawable.img_char_blaze_1796883736081,
            emblemInitials = "IG"
        ),
        GameCharacter(
            id = "char_volt",
            name = "Volt Viper",
            codename = "NEON RECON",
            role = "Sniper & Recon",
            description = "Equipped with cybernetic optics and suppressed long-range calibration, Volt Viper controls sightlines across open valleys and tracks rotating squads before they spot danger.",
            specialAbilityName = "Arc Telemetry",
            specialAbilityDesc = "Passive + Active: Landing a long-range hit pings the target and nearby enemies within 15m for 4s while boosting ADS stability by 20%.",
            accentColor = ElectricYellow,
            firepowerRating = 90,
            mobilityRating = 84,
            tacticalRating = 96,
            imageRes = R.drawable.img_char_volt_1796883737501,
            emblemInitials = "VV"
        ),
        GameCharacter(
            id = "char_ember",
            name = "Ember Fox",
            codename = "FLANK PHANTOM",
            role = "SMG Duelist",
            description = "Lightning-fast flanker who turns tight compound fights into highlight reels. Ember Fox weaves between smoke clouds and vertical zip-lines with unmatched agility.",
            specialAbilityName = "Blaze Dash",
            specialAbilityDesc = "Active: Triggers a rapid 10m directional dash with zero footstep audio for 3s and instant SMG reload speed boost upon elimination.",
            accentColor = BlazeOrange,
            firepowerRating = 86,
            mobilityRating = 98,
            tacticalRating = 85,
            imageRes = null,
            emblemInitials = "EF"
        ),
        GameCharacter(
            id = "char_titan",
            name = "Titan Apex",
            codename = "IRON VANGUARD",
            role = "Squad Anchor",
            description = "An unshakable defensive captain who holds final-circle high ground under relentless crossfire, anchoring teammates with reinforced shield tech.",
            specialAbilityName = "Aegis Core",
            specialAbilityDesc = "Passive: Generates a 35 EP regenerative shield buffer after reviving a squadmate or deploying cover, reducing explosive damage by 20%.",
            accentColor = CyberTeal,
            firepowerRating = 82,
            mobilityRating = 74,
            tacticalRating = 95,
            imageRes = null,
            emblemInitials = "TA"
        ),
        GameCharacter(
            id = "char_nova",
            name = "Nova Pyro",
            codename = "SOLAR TACTICIAN",
            role = "Support / Grenadier",
            description = "Master of zone denial and precision throwables. Nova Pyro forces entrenched opponents out of compounds right into her squad's crosshairs.",
            specialAbilityName = "Solar Flare",
            specialAbilityDesc = "Active: Empowers grenades and flashbangs with +22% blast radius and leaves a thermal slow field for 4 seconds.",
            accentColor = AmberFire,
            firepowerRating = 88,
            mobilityRating = 82,
            tacticalRating = 92,
            imageRes = null,
            emblemInitials = "NP"
        ),
        GameCharacter(
            id = "char_lynx",
            name = "Shadow Lynx",
            codename = "NIGHT STALKER",
            role = "Stealth Assassin",
            description = "Silent and lethal in late-game fog. Shadow Lynx excels at third-party ambushes and clutch 1v3 end-circle outplays.",
            specialAbilityName = "Eclipse Cloak",
            specialAbilityDesc = "Passive: Eliminations restore 30 HP instantly and conceal firing direction indicators on enemy minimaps for 5 seconds.",
            accentColor = NeonGold,
            firepowerRating = 91,
            mobilityRating = 93,
            tacticalRating = 88,
            imageRes = null,
            emblemInitials = "SL"
        )
    )

    val weapons: List<WeaponItem> = listOf(
        WeaponItem(
            id = "wp_scar_crimson",
            name = "SCAR-V Crimson",
            category = WeaponCategory.ASSAULT_RIFLES,
            description = "Balanced tactical assault rifle with crisp recoil recovery and versatile mid-range headshot consistency.",
            damage = 76,
            fireRate = 82,
            range = 78,
            mobility = 70,
            ammoType = "AR Ammo • 30 Mag",
            accentColor = NeonCrimson
        ),
        WeaponItem(
            id = "wp_ak_inferno",
            name = "AK-Inferno X",
            category = WeaponCategory.ASSAULT_RIFLES,
            description = "Heavy-hitting rifle built for high-damage bursts and armor shredding in ranked battle royale.",
            damage = 88,
            fireRate = 68,
            range = 82,
            mobility = 64,
            ammoType = "AR Ammo • 30 Mag",
            accentColor = BlazeOrange
        ),
        WeaponItem(
            id = "wp_mp40_volt",
            name = "MP40-Volt",
            category = WeaponCategory.SMGS,
            description = "Ultra-high fire-rate close-quarters SMG engineered for aggressive gloo-rush duels.",
            damage = 62,
            fireRate = 97,
            range = 42,
            mobility = 94,
            ammoType = "SMG Ammo • 20 Mag",
            accentColor = ElectricYellow
        ),
        WeaponItem(
            id = "wp_vector_blaze",
            name = "Vector Blaze",
            category = WeaponCategory.SMGS,
            description = "Compact submachine gun with blistering sprint-to-fire handling and controllable hipfire spread.",
            damage = 58,
            fireRate = 95,
            range = 38,
            mobility = 96,
            ammoType = "SMG Ammo • 25 Mag",
            accentColor = AmberFire
        ),
        WeaponItem(
            id = "wp_awm_apex",
            name = "AWM-Apex",
            category = WeaponCategory.SNIPERS,
            description = "Flagship bolt-action sniper rifle capable of decisive long-range eliminations with unmatched velocity.",
            damage = 98,
            fireRate = 32,
            range = 99,
            mobility = 45,
            ammoType = "Sniper Ammo • 5 Mag",
            accentColor = CyberTeal
        ),
        WeaponItem(
            id = "wp_m82b_solar",
            name = "M82B-Solar",
            category = WeaponCategory.SNIPERS,
            description = "Anti-materiel precision rifle that pierces deployable shields and locks down entire compound lanes.",
            damage = 96,
            fireRate = 36,
            range = 95,
            mobility = 40,
            ammoType = "Sniper Ammo • 8 Mag",
            accentColor = NeonGold
        ),
        WeaponItem(
            id = "wp_m1887_hellfire",
            name = "M1887-Hellfire",
            category = WeaponCategory.SHOTGUNS,
            description = "Double-barrel lever-action powerhouse delivering devastating two-tap close-range stopping power.",
            damage = 99,
            fireRate = 48,
            range = 28,
            mobility = 84,
            ammoType = "SG Ammo • 2 Shell",
            accentColor = NeonCrimson
        ),
        WeaponItem(
            id = "wp_spas_ember",
            name = "SPAS-12 Ember",
            category = WeaponCategory.SHOTGUNS,
            description = "Tactical pump shotgun with tight pellet grouping and reliable follow-up shots during house pushes.",
            damage = 92,
            fireRate = 54,
            range = 34,
            mobility = 80,
            ammoType = "SG Ammo • 5 Shell",
            accentColor = BlazeOrange
        ),
        WeaponItem(
            id = "wp_deagle_sk",
            name = "Desert Eagle-SK",
            category = WeaponCategory.PISTOLS,
            description = "High-caliber sidearm favored in Clash Squad round one for crisp one-tap headshot potential.",
            damage = 84,
            fireRate = 56,
            range = 62,
            mobility = 92,
            ammoType = "HG Ammo • 7 Mag",
            accentColor = ElectricYellow
        ),
        WeaponItem(
            id = "wp_usp_neon",
            name = "USP-Neon Tactical",
            category = WeaponCategory.PISTOLS,
            description = "Lightweight semi-auto pistol offering rapid draw speed and pinpoint accuracy on the move.",
            damage = 54,
            fireRate = 78,
            range = 48,
            mobility = 98,
            ammoType = "HG Ammo • 12 Mag",
            accentColor = CyberTeal
        )
    )

    val videos: List<VideoItem> = listOf(
        VideoItem(
            id = "vid_1",
            title = "1v4 Final Circle Booyah Clutch • Ranked Grandmaster Lobby",
            category = VideoCategory.GAMEPLAY_HIGHLIGHTS,
            channelName = "FREE FIRE SK Official",
            duration = "08:42",
            views = "142K views",
            youtubeUrl = "https://www.youtube.com/results?search_query=battle+royale+1v4+clutch+highlights",
            thumbnailRes = R.drawable.img_hero_battle_1796883736947
        ),
        VideoItem(
            id = "vid_2",
            title = "INSANE One-Tap Desert Eagle & M1887 Headshot Montage",
            category = VideoCategory.HEADSHOT_MOMENTS,
            channelName = "SK Snipes",
            duration = "04:19",
            views = "289K views",
            youtubeUrl = "https://www.youtube.com/results?search_query=mobile+battle+royale+headshot+montage",
            thumbnailRes = R.drawable.img_char_blaze_1796883736081
        ),
        VideoItem(
            id = "vid_3",
            title = "Squad Voice Chat Fails & Epic Pan Wins • Funny Moments #14",
            category = VideoCategory.FUNNY_MOMENTS,
            channelName = "SK Highlights",
            duration = "10:15",
            views = "95K views",
            youtubeUrl = "https://www.youtube.com/results?search_query=battle+royale+funny+squad+moments",
            thumbnailRes = R.drawable.img_char_volt_1796883737501
        ),
        VideoItem(
            id = "vid_4",
            title = "4-Man Rush Strategy: Dominating Clock Tower Drop",
            category = VideoCategory.SQUAD_GAMEPLAY,
            channelName = "FREE FIRE SK Tactics",
            duration = "12:04",
            views = "118K views",
            youtubeUrl = "https://www.youtube.com/results?search_query=battle+royale+squad+rush+gameplay",
            thumbnailRes = R.drawable.img_weapon_arsenal_1796883737809
        ),
        VideoItem(
            id = "vid_5",
            title = "SK Championship Finals: Top 10 Plays From the Neon Arena",
            category = VideoCategory.TOURNAMENT_HIGHLIGHTS,
            channelName = "SK Esports Live",
            duration = "15:30",
            views = "410K views",
            youtubeUrl = "https://www.youtube.com/results?search_query=esports+battle+royale+tournament+highlights",
            thumbnailRes = R.drawable.img_esports_arena_1796883736600
        )
    )

    val galleryItems: List<GalleryItem> = listOf(
        GalleryItem(
            id = "gal_1",
            title = "Ignis SK • Crimson Armor",
            subtitle = "Official Character Key Art",
            category = GalleryCategory.CHARACTERS,
            imageRes = R.drawable.img_char_blaze_1796883736081
        ),
        GalleryItem(
            id = "gal_2",
            title = "Volt Viper • Cyber Recon",
            subtitle = "Sniper Division Portrait",
            category = GalleryCategory.CHARACTERS,
            imageRes = R.drawable.img_char_volt_1796883737501
        ),
        GalleryItem(
            id = "gal_3",
            title = "Overlook Drop Zone",
            subtitle = "Battle Royale Night Raid Scene",
            category = GalleryCategory.BATTLE_SCENES,
            imageRes = R.drawable.img_hero_battle_1796883736947
        ),
        GalleryItem(
            id = "gal_4",
            title = "SK Neon Championship",
            subtitle = "2026 Invitational Arena Poster",
            category = GalleryCategory.ESPORTS_POSTERS,
            imageRes = R.drawable.img_esports_arena_1796883736600,
            isPosterBadge = true
        ),
        GalleryItem(
            id = "gal_5",
            title = "Tactical Armory Vault",
            subtitle = "4K Dark Neon Wallpaper",
            category = GalleryCategory.WALLPAPERS,
            imageRes = R.drawable.img_weapon_arsenal_1796883737809
        ),
        GalleryItem(
            id = "gal_6",
            title = "FREE FIRE SK Phoenix Crest",
            subtitle = "Signature Clan & Hub Emblem",
            category = GalleryCategory.SK_BRANDING,
            imageRes = R.drawable.ic_launcher_sk_art_1796883735497,
            isPosterBadge = true
        )
    )

    val socialLinks: List<SocialLink> = listOf(
        SocialLink(
            id = "soc_youtube",
            platformName = "YouTube",
            handle = "@FreeFireSK_Official",
            memberCount = "125K+ Subscribers (Placeholder)",
            description = "Daily headshot montages, patch breakdowns & tournament VODs.",
            placeholderUrl = "https://www.youtube.com/@FreeFireSKPlaceholder",
            brandColor = YouTubeRed
        ),
        SocialLink(
            id = "soc_instagram",
            platformName = "Instagram",
            handle = "@freefiresk.hub",
            memberCount = "84K+ Followers (Placeholder)",
            description = "Reels, custom loadout cards, event calendars & fan art.",
            placeholderUrl = "https://www.instagram.com/freefiresk_placeholder/",
            brandColor = InstagramRose
        ),
        SocialLink(
            id = "soc_discord",
            platformName = "Discord",
            handle = "discord.gg/freefiresk",
            memberCount = "18K+ Squad Members (Placeholder)",
            description = "Find ranked duos/squads, join weekly scrims & voice lobbies.",
            placeholderUrl = "https://discord.com/invite/freefiresk-placeholder",
            brandColor = DiscordIndigo
        ),
        SocialLink(
            id = "soc_facebook",
            platformName = "Facebook",
            handle = "fb.com/FreeFireSKGaming",
            memberCount = "60K+ Community (Placeholder)",
            description = "Community livestreams, bracket announcements & giveaways.",
            placeholderUrl = "https://www.facebook.com/FreeFireSKPlaceholder",
            brandColor = FacebookBlue
        )
    )
}
