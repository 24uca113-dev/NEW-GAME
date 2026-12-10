package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AmberFire
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CarbonSurface
import com.example.ui.theme.CyberTeal
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalCard
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HeroSection(
    onExploreClick: () -> Unit,
    onJoinCommunityClick: () -> Unit,
    isWideScreen: Boolean,
    modifier: Modifier = Modifier
) {
    val pulseTransition = rememberInfiniteTransition(label = "hero_pulse")
    val glowAlpha by pulseTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "badge_glow"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(20.dp))
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        NeonCrimson.copy(alpha = glowAlpha),
                        BlazeOrange.copy(alpha = 0.6f),
                        ElectricYellow.copy(alpha = glowAlpha)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
    ) {
        // Epic Battle Royale Key Art Background
        Image(
            painter = painterResource(id = R.drawable.img_hero_battle_1796883736947),
            contentDescription = "Free Fire SK battle royale squad artwork",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
        )

        // Cinematic dark gradient overlay for ultra-crisp text contrast
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianBlack.copy(alpha = 0.62f),
                            ObsidianBlack.copy(alpha = 0.78f),
                            ObsidianBlack.copy(alpha = 0.96f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (isWideScreen) 32.dp else 20.dp, vertical = 28.dp)
        ) {
            // Live Season Pill
            Surface(
                color = ObsidianBlack.copy(alpha = 0.75f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, BlazeOrange.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(NeonCrimson)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "BATTLE ROYALE ESPORTS PORTAL • 2026",
                        style = MaterialTheme.typography.labelSmall,
                        color = ElectricYellow,
                        letterSpacing = 1.4.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Main Hero Title
            Text(
                text = stringResource(id = R.string.hero_title),
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = if (isWideScreen) 46.sp else 36.sp,
                    lineHeight = if (isWideScreen) 52.sp else 42.sp
                ),
                color = TextPrimary,
                modifier = Modifier.testTag("hero_main_title")
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Neon Subtitle
            Text(
                text = stringResource(id = R.string.hero_subtitle),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                ),
                color = ElectricYellow
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Hero Description
            Text(
                text = stringResource(id = R.string.hero_description),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Primary + Secondary CTA Buttons
            if (isWideScreen) {
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    NeonGradientButton(
                        text = stringResource(id = R.string.cta_explore_now),
                        icon = Icons.Filled.Explore,
                        onClick = onExploreClick,
                        testTag = "hero_explore_button"
                    )
                    NeonOutlinedButton(
                        text = stringResource(id = R.string.cta_join_community),
                        icon = Icons.Filled.Groups,
                        onClick = onJoinCommunityClick,
                        testTag = "hero_join_community_button"
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    NeonGradientButton(
                        text = stringResource(id = R.string.cta_explore_now),
                        icon = Icons.Filled.Explore,
                        onClick = onExploreClick,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "hero_explore_button"
                    )
                    NeonOutlinedButton(
                        text = stringResource(id = R.string.cta_join_community),
                        icon = Icons.Filled.Groups,
                        onClick = onJoinCommunityClick,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "hero_join_community_button"
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Tactical Metrics Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(CarbonSurface.copy(alpha = 0.85f))
                    .border(1.dp, TacticalBorder, RoundedCornerShape(14.dp))
                    .padding(vertical = 14.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                HeroStatChip(value = "06", label = "HEROES", accent = NeonCrimson)
                HeroStatChip(value = "10", label = "WEAPONS", accent = BlazeOrange)
                HeroStatChip(value = "5+", label = "MODES", accent = ElectricYellow)
                HeroStatChip(value = "24/7", label = "SQUADS", accent = CyberTeal)
            }
        }
    }
}

@Composable
private fun HeroStatChip(
    value: String,
    label: String,
    accent: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = accent
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}

@Composable
fun AboutSection(
    isWideScreen: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        SectionHeader(
            tag = "WHO WE ARE",
            title = stringResource(id = R.string.about_heading),
            subtitle = stringResource(id = R.string.about_description),
            accentColor = ElectricYellow
        )

        Spacer(modifier = Modifier.height(18.dp))

        val pillars = listOf(
            Triple(
                Icons.Filled.SportsEsports,
                "Tactical Intel & Updates",
                "Patch notes, mode rotations, and meta breakdowns curated for competitive battle royale players."
            ) to NeonCrimson,
            Triple(
                Icons.Filled.Shield,
                "Heroes & Armory Vault",
                "Compare special abilities, damage profiles, and tactical roles before dropping into ranked."
            ) to BlazeOrange,
            Triple(
                Icons.Filled.MilitaryTech,
                "Squad Highlights & Scrims",
                "Watch headshot montages, tournament plays, and connect with squads across our community."
            ) to ElectricYellow
        )

        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pillars.forEach { (data, accent) ->
                    AboutPillarCard(
                        icon = data.first,
                        title = data.second,
                        description = data.third,
                        accent = accent,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                pillars.forEach { (data, accent) ->
                    AboutPillarCard(
                        icon = data.first,
                        title = data.second,
                        description = data.third,
                        accent = accent,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutPillarCard(
    icon: ImageVector,
    title: String,
    description: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = TacticalCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.16f))
                    .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
    }
}
