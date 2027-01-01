package com.nuvio.app.features.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.nuvio.app.core.ui.DialogButton
import com.nuvio.app.core.ui.DialogButtonStyle
import com.nuvio.app.core.ui.DialogButtons
import com.nuvio.app.core.ui.DialogSurface
import com.nuvio.app.core.ui.nuvio
import com.nuvio.app.features.player.PlayerControlBarAlignment
import com.nuvio.app.features.player.PlayerToolbarButton
import com.nuvio.app.features.player.PlayerToolbarEntry
import com.nuvio.app.features.player.PlayerToolbarLayout
import com.nuvio.app.features.player.PlayerToolbarPlacement
import nuvio.composeapp.generated.resources.*
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

internal val PlayerToolbarButton.labelRes: StringResource
    get() = when (this) {
        PlayerToolbarButton.WATCH_PARTY -> Res.string.party_title
        PlayerToolbarButton.PICTURE_IN_PICTURE -> Res.string.compose_player_picture_in_picture
        PlayerToolbarButton.QUALITY -> Res.string.player_toolbar_button_quality
        PlayerToolbarButton.SUBTITLES -> Res.string.compose_player_subtitles
        PlayerToolbarButton.AUDIO -> Res.string.compose_player_audio
        PlayerToolbarButton.NIGHT_MODE -> Res.string.player_night_mode
        PlayerToolbarButton.NEXT_EPISODE -> Res.string.player_next_episode
        PlayerToolbarButton.LIVE_CHANNELS -> Res.string.compose_player_channels
        PlayerToolbarButton.MATCH_DETAILS -> Res.string.player_match_details
        PlayerToolbarButton.SPEED -> Res.string.compose_player_speed
        PlayerToolbarButton.RESIZE -> Res.string.player_toolbar_button_resize
        PlayerToolbarButton.CHAPTERS -> Res.string.player_chapters
        PlayerToolbarButton.SWITCH_ENGINE -> Res.string.cd_switch_player_engine
        PlayerToolbarButton.SHUFFLE -> Res.string.player_toolbar_button_shuffle
        PlayerToolbarButton.ORIENTATION -> Res.string.player_toolbar_button_orientation
        PlayerToolbarButton.CAST -> Res.string.player_cast
        PlayerToolbarButton.SOURCES -> Res.string.compose_player_sources
        PlayerToolbarButton.EPISODES -> Res.string.compose_player_episodes
        PlayerToolbarButton.RATE -> Res.string.user_rating_action_rate
        PlayerToolbarButton.EXTERNAL_PLAYER -> Res.string.streams_open_external_player
        PlayerToolbarButton.PLAYBACK_INFO -> Res.string.compose_player_playback_info
        PlayerToolbarButton.VIDEO_SETTINGS -> Res.string.player_action_video_settings
        PlayerToolbarButton.SLEEP_TIMER -> Res.string.player_sleep_timer
        PlayerToolbarButton.SUBMIT_INTRO -> Res.string.submit_intro_action
    }

internal val PlayerControlBarAlignment.labelRes: StringResource
    get() = when (this) {
        PlayerControlBarAlignment.LEFT -> Res.string.settings_playback_toolbar_align_left
        PlayerControlBarAlignment.CENTER -> Res.string.settings_playback_toolbar_align_center
        PlayerControlBarAlignment.RIGHT -> Res.string.settings_playback_toolbar_align_right
    }

internal val PlayerToolbarPlacement.labelRes: StringResource
    get() = when (this) {
        PlayerToolbarPlacement.BAR -> Res.string.settings_playback_toolbar_placement_bar
        PlayerToolbarPlacement.OVERFLOW -> Res.string.settings_playback_toolbar_placement_arrow
        PlayerToolbarPlacement.HIDDEN -> Res.string.settings_playback_toolbar_placement_off
    }

private val COMPACT_ROW_WIDTH_THRESHOLD = 360.dp
private val COMPACT_DIALOG_HEIGHT_THRESHOLD = 500.dp

@Composable
internal fun PlayerToolbarSettingsDialog(
    layout: PlayerToolbarLayout,
    onLayoutChange: (PlayerToolbarLayout) -> Unit,
    onDismiss: () -> Unit,
) {
    // Buttons hidden by Nuvio Enhanced "Hide player buttons" toggles are not
    // listed at all: they are gone from the player, so showing them here
    // would lie about what the layout controls. This is display-only: the
    // layout keeps their saved position, so turning the toggle back on
    // brings them back exactly where they were.
    val enhancedSettings by remember {
        NuvioEnhancedSettingsRepository.ensureLoaded()
        NuvioEnhancedSettingsRepository.uiState
    }.collectAsStateWithLifecycle()
    val hiddenByEnhanced = buildSet {
        if (enhancedSettings.hidePlayerWatchParty) add(PlayerToolbarButton.WATCH_PARTY)
        if (enhancedSettings.hidePlayerPip) add(PlayerToolbarButton.PICTURE_IN_PICTURE)
        if (enhancedSettings.hidePlayerSpeed) add(PlayerToolbarButton.SPEED)
        if (enhancedSettings.hidePlayerResizeMode) add(PlayerToolbarButton.RESIZE)
        if (enhancedSettings.hidePlayerEngineSwitch) add(PlayerToolbarButton.SWITCH_ENGINE)
        if (enhancedSettings.hidePlayerShuffle) add(PlayerToolbarButton.SHUFFLE)
        if (enhancedSettings.hidePlayerOrientation) add(PlayerToolbarButton.ORIENTATION)
        if (enhancedSettings.hidePlayerCast) add(PlayerToolbarButton.CAST)
        if (enhancedSettings.hidePlayerRating) add(PlayerToolbarButton.RATE)
        if (enhancedSettings.hidePlayerExternalPlayer) add(PlayerToolbarButton.EXTERNAL_PLAYER)
        if (enhancedSettings.hidePlayerInfo) add(PlayerToolbarButton.PLAYBACK_INFO)
        if (enhancedSettings.hidePlayerVideoSettings) add(PlayerToolbarButton.VIDEO_SETTINGS)
        if (enhancedSettings.hidePlayerSubmitIntro) add(PlayerToolbarButton.SUBMIT_INTRO)
    }
    val isCompactHeight = with(LocalDensity.current) {
        LocalWindowInfo.current.containerSize.height.toDp()
    } < COMPACT_DIALOG_HEIGHT_THRESHOLD
    val noteText = stringResource(Res.string.settings_playback_toolbar_note)

    DialogSurface(
        scrollContent = false,
        onDismissRequest = onDismiss,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = if (isCompactHeight) 8.dp else 24.dp),
        title = stringResource(Res.string.settings_playback_toolbar_layout),
        message = if (isCompactHeight) null else noteText,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        PlayerToolbarEditorContent(
            layout = layout,
            hiddenButtons = hiddenByEnhanced,
            onLayoutChange = onLayoutChange,
            noteText = if (isCompactHeight) noteText else null,
            scrollHeaderWithList = isCompactHeight,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .heightIn(max = 460.dp),
        )
        if (isCompactHeight) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                DialogButton(
                    text = stringResource(Res.string.action_reset),
                    onClick = { onLayoutChange(PlayerToolbarLayout.Default) },
                    modifier = Modifier.weight(1f),
                )
                DialogButton(
                    text = stringResource(Res.string.action_done),
                    onClick = onDismiss,
                    style = DialogButtonStyle.Primary,
                    modifier = Modifier.weight(1f),
                )
            }
        } else {
            DialogButtons {
                DialogButton(
                    text = stringResource(Res.string.action_reset),
                    onClick = { onLayoutChange(PlayerToolbarLayout.Default) },
                )
                DialogButton(
                    text = stringResource(Res.string.action_done),
                    onClick = onDismiss,
                    style = DialogButtonStyle.Primary,
                )
            }
        }
    }
}

@Composable
internal fun PlayerToolbarEditorContent(
    layout: PlayerToolbarLayout,
    hiddenButtons: Set<PlayerToolbarButton>,
    onLayoutChange: (PlayerToolbarLayout) -> Unit,
    modifier: Modifier = Modifier,
    noteText: String? = null,
    scrollHeaderWithList: Boolean = false,
) {
    val tokens = MaterialTheme.nuvio
    // Fork: buttons hidden by Nuvio Enhanced "Hide player buttons" toggles
    // are not listed at all (display-only; layout keeps their saved position).
    val visibleIndices = layout.entries.indices.filter { layout.entries[it].button !in hiddenButtons }
    BoxWithConstraints(modifier = modifier) {
        val useCompactRow = maxWidth < COMPACT_ROW_WIDTH_THRESHOLD
        if (scrollHeaderWithList) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                if (noteText != null) {
                    Text(
                        text = noteText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = tokens.colors.textSecondary,
                        modifier = Modifier.padding(bottom = 2.dp),
                    )
                }
                ToolbarAlignmentRow(
                    layout = layout,
                    onLayoutChange = onLayoutChange,
                    modifier = Modifier.padding(bottom = 2.dp),
                )
                if (visibleIndices.isEmpty()) {
                    Text(
                        text = stringResource(Res.string.settings_playback_toolbar_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = tokens.colors.textSecondary,
                        modifier = Modifier.padding(vertical = 6.dp),
                    )
                }
                visibleIndices.forEachIndexed { position, entryIndex ->
                    val entry = layout.entries[entryIndex]
                    ToolbarEntryRow(
                        entry = entry,
                        index = position,
                        lastIndex = visibleIndices.lastIndex,
                        compact = useCompactRow,
                        onMoveUp = { onLayoutChange(layout.moved(entryIndex, visibleIndices[position - 1])) },
                        onMoveDown = { onLayoutChange(layout.moved(entryIndex, visibleIndices[position + 1])) },
                        onSelectPlacement = { placement ->
                            onLayoutChange(layout.withPlacement(entry.button, placement))
                        },
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ToolbarAlignmentRow(
                    layout = layout,
                    onLayoutChange = onLayoutChange,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (visibleIndices.isEmpty()) {
                        Text(
                            text = stringResource(Res.string.settings_playback_toolbar_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = tokens.colors.textSecondary,
                            modifier = Modifier.padding(vertical = 6.dp),
                        )
                    }
                    visibleIndices.forEachIndexed { position, entryIndex ->
                        val entry = layout.entries[entryIndex]
                        ToolbarEntryRow(
                            entry = entry,
                            index = position,
                            lastIndex = visibleIndices.lastIndex,
                            compact = useCompactRow,
                            onMoveUp = { onLayoutChange(layout.moved(entryIndex, visibleIndices[position - 1])) },
                            onMoveDown = { onLayoutChange(layout.moved(entryIndex, visibleIndices[position + 1])) },
                            onSelectPlacement = { placement ->
                                onLayoutChange(layout.withPlacement(entry.button, placement))
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolbarAlignmentRow(
    layout: PlayerToolbarLayout,
    onLayoutChange: (PlayerToolbarLayout) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tokens = MaterialTheme.nuvio
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = stringResource(Res.string.settings_playback_toolbar_align),
            style = MaterialTheme.typography.labelLarge,
            color = tokens.colors.textSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f, fill = false)
                .padding(end = 8.dp),
        )
        SegmentedSelectorRow(
            options = PlayerControlBarAlignment.entries,
            selected = layout.alignment,
            labelOf = { stringResource(it.labelRes) },
            onSelect = { onLayoutChange(layout.withAlignment(it)) },
        )
    }
}

@Composable
private fun ToolbarEntryRow(
    entry: PlayerToolbarEntry,
    index: Int,
    lastIndex: Int,
    compact: Boolean,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onSelectPlacement: (PlayerToolbarPlacement) -> Unit,
) {
    val tokens = MaterialTheme.nuvio
    val labelColor = if (entry.placement == PlayerToolbarPlacement.HIDDEN) {
        tokens.colors.textSecondary
    } else {
        tokens.colors.textPrimary
    }
    if (compact) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(tokens.shapes.compactCard)
                .background(tokens.colors.textPrimary.copy(alpha = tokens.opacity.subtle))
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = stringResource(entry.button.labelRes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = labelColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                ToolbarRowAction(
                    icon = Icons.Rounded.KeyboardArrowUp,
                    description = stringResource(Res.string.settings_playback_toolbar_move_up),
                    enabled = index > 0,
                    onClick = onMoveUp,
                )
                ToolbarRowAction(
                    icon = Icons.Rounded.KeyboardArrowDown,
                    description = stringResource(Res.string.settings_playback_toolbar_move_down),
                    enabled = index < lastIndex,
                    onClick = onMoveDown,
                )
            }
            SegmentedSelectorRow(
                options = PlayerToolbarPlacement.entries,
                selected = entry.placement,
                labelOf = { stringResource(it.labelRes) },
                onSelect = onSelectPlacement,
                fillWidth = true,
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(tokens.shapes.compactCard)
                .background(tokens.colors.textPrimary.copy(alpha = tokens.opacity.subtle))
                .padding(start = 10.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = stringResource(entry.button.labelRes),
                style = MaterialTheme.typography.bodyMedium,
                color = labelColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            ToolbarRowAction(
                icon = Icons.Rounded.KeyboardArrowUp,
                description = stringResource(Res.string.settings_playback_toolbar_move_up),
                enabled = index > 0,
                onClick = onMoveUp,
            )
            ToolbarRowAction(
                icon = Icons.Rounded.KeyboardArrowDown,
                description = stringResource(Res.string.settings_playback_toolbar_move_down),
                enabled = index < lastIndex,
                onClick = onMoveDown,
            )
            SegmentedSelectorRow(
                options = PlayerToolbarPlacement.entries,
                selected = entry.placement,
                labelOf = { stringResource(it.labelRes) },
                onSelect = onSelectPlacement,
            )
        }
    }
}

@Composable
private fun <T> SegmentedSelectorRow(
    options: List<T>,
    selected: T,
    labelOf: @Composable (T) -> String,
    onSelect: (T) -> Unit,
    fillWidth: Boolean = false,
) {
    val tokens = MaterialTheme.nuvio
    val containerShape = RoundedCornerShape(8.dp)
    val pillShape = RoundedCornerShape(6.dp)
    Row(
        modifier = Modifier
            .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier)
            .clip(containerShape)
            .background(tokens.colors.surfaceCard.copy(alpha = 0.72f))
            .border(1.dp, tokens.colors.textPrimary.copy(alpha = 0.08f), containerShape)
            .padding(2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        options.forEach { option ->
            val isSelected = option == selected
            Box(
                modifier = Modifier
                    .then(if (fillWidth) Modifier.weight(1f) else Modifier)
                    .clip(pillShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    )
                    .clickable { onSelect(option) }
                    .padding(horizontal = 8.dp, vertical = 5.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = labelOf(option),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else tokens.colors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun ToolbarRowAction(
    icon: ImageVector,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val tokens = MaterialTheme.nuvio
    IconButton(onClick = onClick, enabled = enabled, modifier = Modifier.size(32.dp)) {
        Icon(
            icon,
            contentDescription = description,
            tint = if (enabled) tokens.colors.textPrimary else tokens.colors.textSecondary.copy(alpha = 0.35f),
            modifier = Modifier.size(18.dp),
        )
    }
}
