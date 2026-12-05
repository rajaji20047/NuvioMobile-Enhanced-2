package com.nuvio.app.features.player

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nuvio.app.core.ui.nuvio
import com.nuvio.app.features.settings.LegacyPlayerButtonsEditorContent
import com.nuvio.app.features.settings.NuvioEnhancedSettingsRepository
import com.nuvio.app.features.settings.PlayerToolbarEditorContent
import com.nuvio.app.features.settings.labelRes
import nuvio.composeapp.generated.resources.Res
import nuvio.composeapp.generated.resources.action_done
import nuvio.composeapp.generated.resources.action_reset
import nuvio.composeapp.generated.resources.settings_playback_legacy_bottom_buttons
import nuvio.composeapp.generated.resources.settings_playback_legacy_top_buttons
import nuvio.composeapp.generated.resources.settings_playback_toolbar_layout
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun PlayerToolbarSidePanel(
    visible: Boolean,
    layout: PlayerToolbarLayout,
    onLayoutChange: (PlayerToolbarLayout) -> Unit,
    onDismiss: () -> Unit,
) {
    // Buttons hidden by Nuvio Enhanced "Hide player buttons" toggles are not
    // listed at all: they are gone from the player, so showing them here
    // would lie about what the layout controls. Same as
    // PlayerToolbarSettingsDialog; display-only, the layout keeps their
    // saved position.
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
    PlayerSidePanel(
        visible = visible,
        onDismiss = onDismiss,
        width = 460.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PlayerPanelHeader(
                title = stringResource(Res.string.settings_playback_toolbar_layout),
                actions = {
                    PlayerDialogButton(
                        label = stringResource(Res.string.action_reset),
                        onClick = { onLayoutChange(PlayerToolbarLayout.Default) },
                    )
                    PlayerDialogButton(
                        label = stringResource(Res.string.action_done),
                        onClick = onDismiss,
                    )
                },
            )
            PlayerToolbarEditorContent(
                layout = layout,
                hiddenButtons = hiddenByEnhanced,
                onLayoutChange = onLayoutChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            )
        }
    }
}

@Composable
internal fun LegacyPlayerButtonsSidePanel(
    visible: Boolean,
    topLayout: LegacyTopButtonLayout,
    bottomLayout: LegacyBottomButtonLayout,
    onDismiss: () -> Unit,
) {
    val tokens = MaterialTheme.nuvio
    PlayerSidePanel(
        visible = visible,
        onDismiss = onDismiss,
        width = 460.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PlayerPanelHeader(
                title = stringResource(Res.string.settings_playback_toolbar_layout),
                actions = {
                    PlayerDialogButton(
                        label = stringResource(Res.string.action_reset),
                        onClick = {
                            PlayerSettingsRepository.setLegacyTopButtons(LegacyPlayerButtonLayouts.DefaultTop)
                            PlayerSettingsRepository.setLegacyBottomButtons(LegacyPlayerButtonLayouts.DefaultBottom)
                        },
                    )
                    PlayerDialogButton(
                        label = stringResource(Res.string.action_done),
                        onClick = onDismiss,
                    )
                },
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = stringResource(Res.string.settings_playback_legacy_top_buttons),
                    style = MaterialTheme.typography.titleSmall,
                    color = tokens.colors.textPrimary,
                )
                LegacyPlayerButtonsEditorContent(
                    layout = topLayout,
                    label = { it.labelRes },
                    onLayoutChange = PlayerSettingsRepository::setLegacyTopButtons,
                )
                Text(
                    text = stringResource(Res.string.settings_playback_legacy_bottom_buttons),
                    style = MaterialTheme.typography.titleSmall,
                    color = tokens.colors.textPrimary,
                    modifier = Modifier.padding(top = 16.dp),
                )
                LegacyPlayerButtonsEditorContent(
                    layout = bottomLayout,
                    label = { it.labelRes },
                    onLayoutChange = PlayerSettingsRepository::setLegacyBottomButtons,
                )
            }
        }
    }
}
