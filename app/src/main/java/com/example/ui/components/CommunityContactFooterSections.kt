package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PlayCircleFilled
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ContactFormState
import com.example.model.NavSection
import com.example.model.SocialLink
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.CarbonSurface
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.ElevatedPanel
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalCard
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun CommunitySection(
    socialLinks: List<SocialLink>,
    onOpenSocialLink: (SocialLink) -> Unit,
    isWideScreen: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        SectionHeader(
            tag = "SQUAD NETWORK",
            title = stringResource(id = R.string.community_heading),
            subtitle = "Connect with battle royale players, watch daily clips, and join custom rooms across our social channels (placeholder links).",
            accentColor = ElectricYellow
        )

        Spacer(modifier = Modifier.height(16.dp))

        val rows = if (isWideScreen) socialLinks.chunked(2) else socialLinks.map { listOf(it) }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { social ->
                        SocialPlatformCard(
                            social = social,
                            onClick = { onOpenSocialLink(social) },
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
private fun SocialPlatformCard(
    social: SocialLink,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon: ImageVector = when (social.platformName) {
        "YouTube" -> PlayIcon()
        "Instagram" -> Icons.Filled.CameraAlt
        "Discord" -> Icons.Filled.Forum
        else -> Icons.Filled.Groups
    }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("social_card_${social.id}"),
        color = TacticalCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, social.brandColor.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(social.brandColor.copy(alpha = 0.18f))
                    .border(1.dp, social.brandColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = social.platformName,
                    tint = social.brandColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = social.platformName.uppercase(),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary
                    )
                    Icon(
                        imageVector = Icons.Filled.OpenInNew,
                        contentDescription = "Open ${social.platformName}",
                        tint = social.brandColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = "${social.handle} • ${social.memberCount}",
                    style = MaterialTheme.typography.labelSmall,
                    color = social.brandColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = social.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun PlayIcon(): ImageVector = Icons.Filled.PlayCircleFilled

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContactSection(
    formState: ContactFormState,
    socialLinks: List<SocialLink>,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onResetConfirmation: () -> Unit,
    onOpenSocialLink: (SocialLink) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        SectionHeader(
            tag = "DIRECT SQUAD COMMS",
            title = "CONTACT US",
            subtitle = "Have tournament inquiries, clip submissions, or feedback? Send a message directly to the FREE FIRE SK team.",
            accentColor = NeonCrimson
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            color = TacticalCard,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, TacticalBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                AnimatedVisibility(visible = formState.isSubmitted) {
                    Surface(
                        color = EmeraldSuccess.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, EmeraldSuccess),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .testTag("contact_success_banner")
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = EmeraldSuccess
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "MESSAGE TRANSMITTED (${formState.submittedTicketId ?: "SK-OK"})",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = EmeraldSuccess
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Thanks for reaching out to FREE FIRE SK! Your message passed validation and has been queued.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary
                            )
                            TextButton(
                                onClick = onResetConfirmation,
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Text("SEND ANOTHER", color = ElectricYellow)
                            }
                        }
                    }
                }

                val fieldColors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BlazeOrange,
                    unfocusedBorderColor = TacticalBorder,
                    errorBorderColor = NeonCrimson,
                    focusedLabelColor = ElectricYellow,
                    unfocusedLabelColor = TextSecondary,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    cursorColor = ElectricYellow,
                    focusedContainerColor = CarbonSurface,
                    unfocusedContainerColor = CarbonSurface
                )

                OutlinedTextField(
                    value = formState.name,
                    onValueChange = onNameChange,
                    label = { Text("Name") },
                    placeholder = { Text("Enter your player name", color = TextMuted) },
                    singleLine = true,
                    isError = formState.nameError != null,
                    supportingText = formState.nameError?.let { err -> { Text(err, color = NeonCrimson) } },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    colors = fieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_name_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = formState.email,
                    onValueChange = onEmailChange,
                    label = { Text("Email") },
                    placeholder = { Text("you@example.com", color = TextMuted) },
                    singleLine = true,
                    isError = formState.emailError != null,
                    supportingText = formState.emailError?.let { err -> { Text(err, color = NeonCrimson) } },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    colors = fieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_email_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = formState.subject,
                    onValueChange = onSubjectChange,
                    label = { Text("Subject") },
                    placeholder = { Text("Scrims, Clip Highlight, Partnership...", color = TextMuted) },
                    singleLine = true,
                    isError = formState.subjectError != null,
                    supportingText = formState.subjectError?.let { err -> { Text(err, color = NeonCrimson) } },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    colors = fieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_subject_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = formState.message,
                    onValueChange = onMessageChange,
                    label = { Text("Message") },
                    placeholder = { Text("Write your message to the FREE FIRE SK squad...", color = TextMuted) },
                    minLines = 4,
                    maxLines = 6,
                    isError = formState.messageError != null,
                    supportingText = formState.messageError?.let { err -> { Text(err, color = NeonCrimson) } },
                    colors = fieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_message_input")
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (formState.isSubmitting) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = ElectricYellow, modifier = Modifier.size(28.dp))
                    }
                } else {
                    NeonGradientButton(
                        text = "SEND MESSAGE",
                        icon = Icons.AutoMirrored.Filled.Send,
                        onClick = onSubmit,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "contact_send_button"
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = TacticalBorder)
                Spacer(modifier = Modifier.height(14.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = null,
                        tint = ElectricYellow,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "SOCIAL CONTACT CHANNELS",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    socialLinks.forEach { social ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onOpenSocialLink(social) }
                                .testTag("contact_social_${social.id}"),
                            color = ElevatedPanel,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, social.brandColor.copy(alpha = 0.6f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(social.brandColor)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = social.platformName,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
    socialLinks: List<SocialLink>,
    onNavigateSection: (NavSection) -> Unit,
    onOpenSocialLink: (SocialLink) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        color = CarbonSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(NeonCrimson, BlazeOrange, ElectricYellow, Color.Transparent)
                        )
                    )
            )

            Spacer(modifier = Modifier.height(20.dp))

            SkBrandWordmark(compact = false)

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "FREE FIRE SK is a fan-driven battle royale esports hub bringing together tactical intel, original hero dossiers, armory loadouts, highlight videos, and community artwork.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "QUICK LINKS",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricYellow
            )

            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                NavSection.entries.forEach { section ->
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onNavigateSection(section) }
                            .testTag("footer_link_${section.name.lowercase()}"),
                        color = TacticalCard,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, TacticalBorder)
                    ) {
                        Text(
                            text = section.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = TextPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "SOCIAL MEDIA",
                style = MaterialTheme.typography.labelMedium,
                color = BlazeOrange
            )

            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                socialLinks.forEach { social ->
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onOpenSocialLink(social) }
                            .testTag("footer_social_${social.id}"),
                        color = ObsidianBlack,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, social.brandColor.copy(alpha = 0.6f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Public,
                                contentDescription = null,
                                tint = social.brandColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = social.platformName,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextPrimary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = TacticalBorder)
            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = stringResource(id = R.string.footer_copyright),
                style = MaterialTheme.typography.labelMedium,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "FREE FIRE SK is an independent fan-made gaming website and is not officially affiliated with or endorsed by Garena.",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
