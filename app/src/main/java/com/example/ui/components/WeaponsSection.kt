package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.WeaponCategory
import com.example.model.WeaponItem
import com.example.ui.theme.AmberFire
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CarbonSurface
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalCard
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WeaponsSection(
    weapons: List<WeaponItem>,
    selectedCategory: WeaponCategory,
    onSelectCategory: (WeaponCategory) -> Unit,
    onSelectWeapon: (WeaponItem) -> Unit,
    isWideScreen: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            SectionHeader(
                tag = "ARSENAL DATABASE",
                title = "WEAPONS ARMORY",
                subtitle = "Informational loadout specs across Assault Rifles, SMGs, Snipers, Shotguns, and Pistols.",
                accentColor = ElectricYellow
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Featured Armory Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_weapon_arsenal_1796883737809),
                    contentDescription = "Free Fire SK tactical weapon armory rack",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    ObsidianBlack.copy(alpha = 0.88f),
                                    ObsidianBlack.copy(alpha = 0.35f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "TACTICAL LOADOUT ARCHIVE",
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricYellow
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "5 Weapon Classes • Ballistic Profiles",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Category Filter Row
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(WeaponCategory.entries) { category ->
                val selected = category == selectedCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectCategory(category) },
                    label = {
                        Text(
                            text = category.label,
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BlazeOrange.copy(alpha = 0.25f),
                        selectedLabelColor = ElectricYellow,
                        containerColor = TacticalCard,
                        labelColor = TextSecondary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = TacticalBorder,
                        selectedBorderColor = ElectricYellow
                    ),
                    modifier = Modifier.testTag("weapon_filter_${category.name.lowercase()}")
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        val rows = if (isWideScreen) weapons.chunked(2) else weapons.map { listOf(it) }
        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { weapon ->
                        WeaponCard(
                            weapon = weapon,
                            onClick = { onSelectWeapon(weapon) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (isWideScreen && rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun WeaponCard(
    weapon: WeaponItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("weapon_card_${weapon.id}"),
        color = TacticalCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = weapon.accentColor.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, weapon.accentColor.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = weapon.category.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = weapon.accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = weapon.ammoType,
                    style = MaterialTheme.typography.labelSmall,
                    color = AmberFire
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Stylized Tactical Weapon Silhouette Graphic
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(82.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                CarbonSurface,
                                weapon.accentColor.copy(alpha = 0.14f),
                                CarbonSurface
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                WeaponSilhouetteGraphic(
                    category = weapon.category,
                    accentColor = weapon.accentColor,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp, vertical = 14.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = weapon.name,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = weapon.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatProgressBar(
                    label = "Damage",
                    value = weapon.damage,
                    accentColor = NeonCrimson,
                    modifier = Modifier.weight(1f)
                )
                StatProgressBar(
                    label = "Fire Rate",
                    value = weapon.fireRate,
                    accentColor = BlazeOrange,
                    modifier = Modifier.weight(1f)
                )
                StatProgressBar(
                    label = "Range",
                    value = weapon.range,
                    accentColor = ElectricYellow,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Crisp category-distinct tactical weapon silhouette rendered with Compose Canvas.
 */
@Composable
fun WeaponSilhouetteGraphic(
    category: WeaponCategory,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val bodyColor = Color(0xFFD6DAE8)
        val trimColor = accentColor

        when (category) {
            WeaponCategory.ASSAULT_RIFLES, WeaponCategory.ALL -> {
                // Stock + Receiver + Barrel + Magazine + Optic
                drawRoundRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.08f, h * 0.36f),
                    size = Size(w * 0.62f, h * 0.22f),
                    cornerRadius = CornerRadius(6f, 6f)
                )
                // Barrel
                drawRect(
                    color = bodyColor.copy(alpha = 0.85f),
                    topLeft = Offset(w * 0.70f, h * 0.42f),
                    size = Size(w * 0.24f, h * 0.08f)
                )
                // Curved Magazine
                val mag = Path().apply {
                    moveTo(w * 0.48f, h * 0.56f)
                    lineTo(w * 0.56f, h * 0.56f)
                    lineTo(w * 0.60f, h * 0.90f)
                    lineTo(w * 0.51f, h * 0.90f)
                    close()
                }
                drawPath(mag, color = trimColor)
                // Optic rail
                drawRoundRect(
                    color = trimColor,
                    topLeft = Offset(w * 0.35f, h * 0.20f),
                    size = Size(w * 0.18f, h * 0.13f),
                    cornerRadius = CornerRadius(4f, 4f)
                )
            }
            WeaponCategory.SMGS -> {
                // Compact body + foregrip + extended straight mag
                drawRoundRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.20f, h * 0.32f),
                    size = Size(w * 0.48f, h * 0.24f),
                    cornerRadius = CornerRadius(8f, 8f)
                )
                drawRect(
                    color = trimColor,
                    topLeft = Offset(w * 0.42f, h * 0.54f),
                    size = Size(w * 0.09f, h * 0.38f)
                )
                drawRect(
                    color = bodyColor.copy(alpha = 0.8f),
                    topLeft = Offset(w * 0.68f, h * 0.40f),
                    size = Size(w * 0.18f, h * 0.09f)
                )
                drawRect(
                    color = trimColor.copy(alpha = 0.8f),
                    topLeft = Offset(w * 0.08f, h * 0.36f),
                    size = Size(w * 0.12f, h * 0.08f)
                )
            }
            WeaponCategory.SNIPERS -> {
                // Long precision barrel + large scope + bipod
                drawRoundRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.05f, h * 0.44f),
                    size = Size(w * 0.52f, h * 0.18f),
                    cornerRadius = CornerRadius(5f, 5f)
                )
                drawRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.57f, h * 0.48f),
                    size = Size(w * 0.39f, h * 0.07f)
                )
                // Long Scope
                drawRoundRect(
                    color = trimColor,
                    topLeft = Offset(w * 0.26f, h * 0.18f),
                    size = Size(w * 0.30f, h * 0.17f),
                    cornerRadius = CornerRadius(6f, 6f)
                )
                // Bipod legs
                drawLine(
                    color = trimColor,
                    start = Offset(w * 0.65f, h * 0.55f),
                    end = Offset(w * 0.72f, h * 0.86f),
                    strokeWidth = 4f
                )
            }
            WeaponCategory.SHOTGUNS -> {
                // Heavy dual-tube body + angled grip
                drawRoundRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.18f, h * 0.36f),
                    size = Size(w * 0.68f, h * 0.18f),
                    cornerRadius = CornerRadius(6f, 6f)
                )
                drawRoundRect(
                    color = trimColor,
                    topLeft = Offset(w * 0.44f, h * 0.54f),
                    size = Size(w * 0.26f, h * 0.12f),
                    cornerRadius = CornerRadius(4f, 4f)
                )
                val grip = Path().apply {
                    moveTo(w * 0.18f, h * 0.44f)
                    lineTo(w * 0.28f, h * 0.44f)
                    lineTo(w * 0.14f, h * 0.82f)
                    lineTo(w * 0.06f, h * 0.78f)
                    close()
                }
                drawPath(grip, color = bodyColor.copy(alpha = 0.9f))
            }
            WeaponCategory.PISTOLS -> {
                // Sleek sidearm slide + angled grip
                drawRoundRect(
                    color = bodyColor,
                    topLeft = Offset(w * 0.28f, h * 0.24f),
                    size = Size(w * 0.44f, h * 0.22f),
                    cornerRadius = CornerRadius(5f, 5f)
                )
                drawRect(
                    color = trimColor,
                    topLeft = Offset(w * 0.30f, h * 0.40f),
                    size = Size(w * 0.40f, h * 0.06f)
                )
                val pistolGrip = Path().apply {
                    moveTo(w * 0.30f, h * 0.46f)
                    lineTo(w * 0.42f, h * 0.46f)
                    lineTo(w * 0.37f, h * 0.88f)
                    lineTo(w * 0.25f, h * 0.88f)
                    close()
                }
                drawPath(pistolGrip, color = bodyColor.copy(alpha = 0.9f))
            }
        }
    }
}
