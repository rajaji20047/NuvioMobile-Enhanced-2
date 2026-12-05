package com.nuvio.app.features.settings

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistPlay
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.NewReleases
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Power
import androidx.compose.material.icons.filled.QueuePlayNext
import androidx.compose.material.icons.filled.RoundedCorner
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.VideoSettings
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.ui.graphics.vector.ImageVector
import nuvio.composeapp.generated.resources.Res
import nuvio.composeapp.generated.resources.compose_settings_category_about
import nuvio.composeapp.generated.resources.compose_settings_category_general
import nuvio.composeapp.generated.resources.compose_settings_page_account
import nuvio.composeapp.generated.resources.compose_settings_page_addons
import nuvio.composeapp.generated.resources.compose_settings_page_advanced
import nuvio.composeapp.generated.resources.compose_settings_page_appearance
import nuvio.composeapp.generated.resources.compose_settings_page_content_discovery
import nuvio.composeapp.generated.resources.compose_settings_page_debug_logs
import nuvio.composeapp.generated.resources.compose_settings_page_debrid
import nuvio.composeapp.generated.resources.compose_settings_page_discord_rpc
import nuvio.composeapp.generated.resources.compose_settings_page_continue_watching
import nuvio.composeapp.generated.resources.compose_settings_page_homescreen
import nuvio.composeapp.generated.resources.compose_settings_page_integrations
import nuvio.composeapp.generated.resources.compose_settings_page_licenses_attributions
import nuvio.composeapp.generated.resources.compose_settings_page_whats_new
import nuvio.composeapp.generated.resources.compose_settings_page_live_tv
import nuvio.composeapp.generated.resources.compose_settings_page_mdblist_ratings
import nuvio.composeapp.generated.resources.compose_settings_page_media_server
import nuvio.composeapp.generated.resources.compose_settings_page_media_servers
import nuvio.composeapp.generated.resources.compose_settings_page_meta_screen
import nuvio.composeapp.generated.resources.compose_settings_page_notifications
import nuvio.composeapp.generated.resources.compose_settings_page_omdb
import nuvio.composeapp.generated.resources.compose_settings_page_playback
import nuvio.composeapp.generated.resources.compose_settings_page_plugins
import nuvio.composeapp.generated.resources.compose_settings_page_cloudstream
import nuvio.composeapp.generated.resources.compose_settings_page_poster_customization
import nuvio.composeapp.generated.resources.compose_settings_page_profile
import nuvio.composeapp.generated.resources.compose_settings_page_root
import nuvio.composeapp.generated.resources.compose_settings_page_streams
import nuvio.composeapp.generated.resources.compose_settings_page_tmdb_enrichment
import nuvio.composeapp.generated.resources.compose_settings_page_trakt
import nuvio.composeapp.generated.resources.compose_settings_page_tracking
import nuvio.composeapp.generated.resources.compose_settings_page_usenet
import nuvio.composeapp.generated.resources.compose_settings_page_usenet_diagnostics
import nuvio.composeapp.generated.resources.compose_settings_page_usenet_sorting
import nuvio.composeapp.generated.resources.compose_settings_page_usenet_stats
import nuvio.composeapp.generated.resources.compose_settings_root_downloads_title
import nuvio.composeapp.generated.resources.settings_account
import nuvio.composeapp.generated.resources.settings_nuvio_enhanced_category
import nuvio.composeapp.generated.resources.settings_nuvio_enhanced_title
import nuvio.composeapp.generated.resources.settings_playback_page_audio
import nuvio.composeapp.generated.resources.settings_playback_page_buffer
import nuvio.composeapp.generated.resources.settings_playback_page_interface
import nuvio.composeapp.generated.resources.settings_playback_page_p2p
import nuvio.composeapp.generated.resources.settings_playback_page_player
import nuvio.composeapp.generated.resources.settings_playback_page_skip
import nuvio.composeapp.generated.resources.settings_playback_page_stream_selection
import nuvio.composeapp.generated.resources.settings_playback_page_subtitles
import nuvio.composeapp.generated.resources.settings_playback_page_up_next
import nuvio.composeapp.generated.resources.settings_playback_page_video
import org.jetbrains.compose.resources.StringResource

internal enum class SettingsCategory(
    val labelRes: StringResource,
    val icon: ImageVector,
) {
    Account(Res.string.settings_account, Icons.Rounded.AccountCircle),
    General(Res.string.compose_settings_category_general, Icons.Rounded.Settings),
    Enhanced(Res.string.settings_nuvio_enhanced_category, Icons.Rounded.AutoAwesome),
    About(Res.string.compose_settings_category_about, Icons.Rounded.Info),
    Advanced(Res.string.compose_settings_page_advanced, Icons.Rounded.Tune),
}

internal enum class SettingsPage(
    val titleRes: StringResource,
    val category: SettingsCategory,
    val parentPage: SettingsPage?,
) {
    Root(
        titleRes = Res.string.compose_settings_page_root,
        category = SettingsCategory.General,
        parentPage = null,
    ),
    Account(
        titleRes = Res.string.compose_settings_page_account,
        category = SettingsCategory.Account,
        parentPage = Root,
    ),
    Profile(
        titleRes = Res.string.compose_settings_page_profile,
        category = SettingsCategory.Account,
        parentPage = Root,
    ),
    LicensesAttributions(
        titleRes = Res.string.compose_settings_page_licenses_attributions,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    WhatsNew(
        titleRes = Res.string.compose_settings_page_whats_new,
        category = SettingsCategory.About,
        parentPage = Root,
    ),
    Playback(
        titleRes = Res.string.compose_settings_page_playback,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    PlaybackPlayer(
        titleRes = Res.string.settings_playback_page_player,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackStreamSelection(
        titleRes = Res.string.settings_playback_page_stream_selection,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackUpNext(
        titleRes = Res.string.settings_playback_page_up_next,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackSkipSegments(
        titleRes = Res.string.settings_playback_page_skip,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackInterface(
        titleRes = Res.string.settings_playback_page_interface,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackAudio(
        titleRes = Res.string.settings_playback_page_audio,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackSubtitles(
        titleRes = Res.string.settings_playback_page_subtitles,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackVideo(
        titleRes = Res.string.settings_playback_page_video,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackBuffer(
        titleRes = Res.string.settings_playback_page_buffer,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    PlaybackP2p(
        titleRes = Res.string.settings_playback_page_p2p,
        category = SettingsCategory.General,
        parentPage = Playback,
    ),
    Appearance(
        titleRes = Res.string.compose_settings_page_appearance,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    Streams(
        titleRes = Res.string.compose_settings_page_streams,
        category = SettingsCategory.General,
        parentPage = Appearance,
    ),
    Advanced(
        titleRes = Res.string.compose_settings_page_advanced,
        category = SettingsCategory.Advanced,
        parentPage = Root,
    ),
    DebugLogs(
        titleRes = Res.string.compose_settings_page_debug_logs,
        category = SettingsCategory.Advanced,
        parentPage = Advanced,
    ),
    Notifications(
        titleRes = Res.string.compose_settings_page_notifications,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    NuvioEnhanced(
        titleRes = Res.string.settings_nuvio_enhanced_title,
        category = SettingsCategory.Enhanced,
        parentPage = Root,
    ),
    Downloads(
        titleRes = Res.string.compose_settings_root_downloads_title,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    ContinueWatching(
        titleRes = Res.string.compose_settings_page_continue_watching,
        category = SettingsCategory.General,
        parentPage = Appearance,
    ),
    PosterCustomization(
        titleRes = Res.string.compose_settings_page_poster_customization,
        category = SettingsCategory.General,
        parentPage = Appearance,
    ),
    ContentDiscovery(
        titleRes = Res.string.compose_settings_page_content_discovery,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    Addons(
        titleRes = Res.string.compose_settings_page_addons,
        category = SettingsCategory.General,
        parentPage = ContentDiscovery,
    ),
    Plugins(
        titleRes = Res.string.compose_settings_page_plugins,
        category = SettingsCategory.General,
        parentPage = ContentDiscovery,
    ),
    CloudStream(
        titleRes = Res.string.compose_settings_page_cloudstream,
        category = SettingsCategory.General,
        parentPage = ContentDiscovery,
    ),
    MediaServers(
        titleRes = Res.string.compose_settings_page_media_servers,
        category = SettingsCategory.General,
        parentPage = ContentDiscovery,
    ),
    MediaServer(
        titleRes = Res.string.compose_settings_page_media_server,
        category = SettingsCategory.General,
        parentPage = MediaServers,
    ),
    Homescreen(
        titleRes = Res.string.compose_settings_page_homescreen,
        category = SettingsCategory.General,
        parentPage = Appearance,
    ),
    MetaScreen(
        titleRes = Res.string.compose_settings_page_meta_screen,
        category = SettingsCategory.General,
        parentPage = Appearance,
    ),
    Integrations(
        titleRes = Res.string.compose_settings_page_integrations,
        category = SettingsCategory.General,
        parentPage = Root,
    ),
    TmdbEnrichment(
        titleRes = Res.string.compose_settings_page_tmdb_enrichment,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    MdbListRatings(
        titleRes = Res.string.compose_settings_page_mdblist_ratings,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    Omdb(
        titleRes = Res.string.compose_settings_page_omdb,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    Debrid(
        titleRes = Res.string.compose_settings_page_debrid,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    LiveTv(
        titleRes = Res.string.compose_settings_page_live_tv,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    DiscordRpc(
        titleRes = Res.string.compose_settings_page_discord_rpc,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    Usenet(
        titleRes = Res.string.compose_settings_page_usenet,
        category = SettingsCategory.General,
        parentPage = Integrations,
    ),
    UsenetSorting(
        titleRes = Res.string.compose_settings_page_usenet_sorting,
        category = SettingsCategory.General,
        parentPage = Usenet,
    ),
    UsenetDiagnostics(
        titleRes = Res.string.compose_settings_page_usenet_diagnostics,
        category = SettingsCategory.General,
        parentPage = Usenet,
    ),
    UsenetStats(
        titleRes = Res.string.compose_settings_page_usenet_stats,
        category = SettingsCategory.General,
        parentPage = Usenet,
    ),
    TraktAuthentication(
        // Keep the enum name for saved navigation-state compatibility.
        titleRes = Res.string.compose_settings_page_tracking,
        category = SettingsCategory.Account,
        parentPage = Root,
    ),
}

internal val SettingsPage.opensInlineOnTablet: Boolean
    get() = parentPage != null

internal fun SettingsPage.previousPage(): SettingsPage? = parentPage

internal fun settingsCategoryForName(name: String): SettingsCategory = when (name) {
    "Account" -> SettingsCategory.Account
    "General" -> SettingsCategory.General
    "About" -> SettingsCategory.About
    "Advanced" -> SettingsCategory.Advanced
    else -> SettingsCategory.entries.firstOrNull { it.name == name } ?: SettingsCategory.General
}

internal val SettingsPage.icon: ImageVector
    get() = when (this) {
        SettingsPage.Root -> Icons.Rounded.Settings
        SettingsPage.Account -> Icons.Default.Person
        SettingsPage.LicensesAttributions -> Icons.Default.Info
        SettingsPage.Playback -> Icons.Rounded.PlayArrow
        SettingsPage.Appearance -> Icons.Default.Palette
        SettingsPage.Streams -> Icons.AutoMirrored.Filled.ViewList
        SettingsPage.Advanced -> Icons.Default.Build
        SettingsPage.Notifications -> Icons.Rounded.Notifications
        SettingsPage.ContinueWatching -> Icons.Default.History
        SettingsPage.PosterCustomization -> Icons.Default.RoundedCorner
        SettingsPage.ContentDiscovery -> Icons.Default.Explore
        SettingsPage.Addons -> Icons.Default.Extension
        SettingsPage.Plugins -> Icons.Default.Power
        SettingsPage.CloudStream -> Icons.Default.Power
        SettingsPage.MediaServers -> Icons.Default.Dns
        SettingsPage.MediaServer -> Icons.Default.Dns
        SettingsPage.Usenet -> Icons.Default.Dns
        SettingsPage.UsenetSorting -> Icons.Default.Dns
        SettingsPage.UsenetDiagnostics -> Icons.Default.Dns
        SettingsPage.UsenetStats -> Icons.Default.Dns
        SettingsPage.Homescreen -> Icons.Default.Dashboard
        SettingsPage.MetaScreen -> Icons.Default.Description
        SettingsPage.Integrations -> Icons.Default.Link
        SettingsPage.TmdbEnrichment -> Icons.Default.Link
        SettingsPage.MdbListRatings -> Icons.Default.Link
        SettingsPage.Debrid -> Icons.Default.Link
        SettingsPage.TraktAuthentication -> Icons.Default.Sync
        SettingsPage.PlaybackPlayer -> Icons.Default.SmartDisplay
        SettingsPage.PlaybackStreamSelection -> Icons.AutoMirrored.Filled.PlaylistPlay
        SettingsPage.PlaybackUpNext -> Icons.Default.QueuePlayNext
        SettingsPage.PlaybackSkipSegments -> Icons.Default.FastForward
        SettingsPage.PlaybackInterface -> Icons.Default.Layers
        SettingsPage.PlaybackAudio -> Icons.AutoMirrored.Filled.VolumeUp
        SettingsPage.PlaybackSubtitles -> Icons.Default.Subtitles
        SettingsPage.PlaybackVideo -> Icons.Default.VideoSettings
        SettingsPage.PlaybackBuffer -> Icons.Default.NetworkCheck
        SettingsPage.PlaybackP2p -> Icons.Default.Hub
        SettingsPage.Profile -> Icons.Default.Person
        SettingsPage.WhatsNew -> Icons.Default.NewReleases
        SettingsPage.DebugLogs -> Icons.Default.BugReport
        SettingsPage.Downloads -> Icons.Default.Download
        SettingsPage.Omdb -> Icons.Default.Link
        SettingsPage.LiveTv -> Icons.Default.LiveTv
        SettingsPage.DiscordRpc -> Icons.Default.Link
        SettingsPage.NuvioEnhanced -> Icons.Rounded.AutoAwesome
    }
