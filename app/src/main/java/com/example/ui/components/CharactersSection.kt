package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GameCharacter
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CarbonSurface
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalCard
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun CharactersSection(
    characters: List<GameCharacter>,
    onSelectCharacter: (GameCharacter) -> Unit,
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
                tag = "ELITE SQUAD ROSTER",
                title = "CHARACTER SHOWCASE",
                subtitle = "Original battle-royale inspired heroes with signature tactical abilities. Tap any hero to inspect full combat stats.",
                accentColor = BlazeOrange
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isWideScreen) {
            val rows = characters.chunked(3)
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                rows.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        row.forEach { character ->
                            CharacterShowcaseCard(
                                character = character,
                                onClick = { onSelectCharacter(character) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(3 - row.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(characters, key = { it.id }) { character ->
                    CharacterShowcaseCard(
                        character = character,
                        onClick = { onSelectCharacter(character) },
                        modifier = Modifier.width(270.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterShowcaseCard(
    character: GameCharacter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("character_card_${character.id}"),
        color = TacticalCard,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.2.dp, character.accentColor.copy(alpha = 0.55f))
    ) {
        Column {
            // Character Portrait Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                character.accentColor.copy(alpha = 0.28f),
                                CarbonSurface
                            )
                        )
                    )
            ) {
                if (character.imageRes != null) {
                    Image(
                        painter = painterResource(id = character.imageRes),
                        contentDescription = "${character.name} character portrait",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    TacticalHeroEmblemArt(
                        initials = character.emblemInitials,
                        accentColor = character.accentColor,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Transparent,
                                    ObsidianBlack.copy(alpha = 0.92f)
                                )
                            )
                        )
                )

                // Role Badge
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    color = ObsidianBlack.copy(alpha = 0.82f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, character.accentColor.copy(alpha = 0.7f))
                ) {
                    Text(
                        text = character.role.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = character.accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                // Name + Codename bottom overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = character.codename,
                        style = MaterialTheme.typography.labelSmall,
                        color = character.accentColor,
                        letterSpacing = 1.4.sp
                    )
                    Text(
                        text = character.name,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary
                    )
                }
            }

            // Description + Special Ability
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = character.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    color = ElevatedPanel,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, character.accentColor.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(character.accentColor.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Bolt,
                                contentDescription = null,
                                tint = character.accentColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "SPECIAL ABILITY: ${character.specialAbilityName.uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = character.accentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = character.specialAbilityDesc,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Stylized tactical geometric emblem portrait for secondary squad characters.
 */
@Composable
fun TacticalHeroEmblemArt(
    initials: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = minOf(size.width, size.height) * 0.34f

            // Outer hexagon
            val hex = Path().apply {
                for (i in 0 until 6) {
                    val angle = Math.toRadians((60 * i - 30).toDouble())
                    val x = cx + (r * kotlin.math.cos(angle)).toFloat()
                    val y = cy + (r * kotlin.math.sin(angle)).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            drawPath(
                path = hex,
                brush = Brush.radialGradient(
                    colors = listOf(accentColor.copy(alpha = 0.35f), Color.Transparent),
                    center = Offset(cx, cy),
                    radius = r * 1.4f
                )
            )
            drawPath(
                path = hex,
                color = accentColor.copy(alpha = 0.8f),
                style = Stroke(width = 3.dp.toPx())
            )

            // Crosshair accent lines
            drawLine(
                color = accentColor.copy(alpha = 0.25f),
                start = Offset(0f, cy),
                end = Offset(size.width, cy),
                strokeWidth = 1.5f
            )
            drawLine(
                color = accentColor.copy(alpha = 0.25f),
                start = Offset(cx, 0f),
                end = Offset(cx, size.height),
                strokeWidth = 1.5f
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Filled.AutoAwesome,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = initials,
                style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary
            )
        }
    }
}
