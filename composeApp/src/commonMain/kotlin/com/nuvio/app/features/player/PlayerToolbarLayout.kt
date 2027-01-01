package com.nuvio.app.features.player

/**
 * Customisable layout for the default player's bottom actions pill, ported
 * from Luqman's "Player buttons" option (Settings -> Playback -> Player).
 *
 * Default player only: the legacy player's header buttons are hard-coded and
 * do not read this layout, exactly like Luqman, where the option is hidden
 * while the legacy layout is on.
 *
 * The fork's button set is wider than Luqman's: Watch Party, PiP, Shuffle,
 * Orientation and Cast were added by the fork's bottom-pill work and are
 * included here, after the shared buttons' order is preserved in the default.
 * The default mirrors the fork's current pill: the old primary pool is
 * visible on the bar, the old secondary pool sits behind the arrow.
 */
enum class PlayerToolbarButton(val storageId: String) {
    WATCH_PARTY("watch_party"),
    PICTURE_IN_PICTURE("picture_in_picture"),
    QUALITY("quality"),
    SUBTITLES("subtitles"),
    AUDIO("audio"),
    NIGHT_MODE("night_mode"),
    NEXT_EPISODE("next_episode"),
    LIVE_CHANNELS("live_channels"),
    MATCH_DETAILS("match_details"),
    SPEED("speed"),
    RESIZE("resize"),
    CHAPTERS("chapters"),
    SWITCH_ENGINE("switch_engine"),
    SHUFFLE("shuffle"),
    ORIENTATION("orientation"),
    CAST("cast"),
    SOURCES("sources"),
    EPISODES("episodes"),
    RATE("rate"),
    EXTERNAL_PLAYER("external_player"),
    PLAYBACK_INFO("playback_info"),
    VIDEO_SETTINGS("video_settings"),
    SLEEP_TIMER("sleep_timer"),
    SUBMIT_INTRO("submit_intro"),
    ;

    companion object {
        fun fromStorageId(value: String): PlayerToolbarButton? =
            entries.firstOrNull { it.storageId == value }
    }
}

enum class PlayerControlBarAlignment(val storageId: String) {
    LEFT("left"),
    CENTER("center"),
    RIGHT("right"),
    ;

    companion object {
        fun fromStorageId(value: String?): PlayerControlBarAlignment =
            entries.firstOrNull { it.storageId.equals(value?.trim(), ignoreCase = true) } ?: LEFT
    }
}

enum class PlayerToolbarPlacement(val storageCode: String) {
    BAR("v"),
    OVERFLOW("o"),
    HIDDEN("h"),
    ;

    companion object {
        fun fromStorageCode(code: String, legacyHiddenMeansOverflow: Boolean): PlayerToolbarPlacement =
            when (code.trim().lowercase()) {
                "o" -> OVERFLOW
                "h" -> if (legacyHiddenMeansOverflow) OVERFLOW else HIDDEN
                else -> BAR
            }
    }
}

data class PlayerToolbarEntry(
    val button: PlayerToolbarButton,
    val placement: PlayerToolbarPlacement = PlayerToolbarPlacement.BAR,
) {
    constructor(button: PlayerToolbarButton, visible: Boolean) : this(
        button = button,
        placement = if (visible) PlayerToolbarPlacement.BAR else PlayerToolbarPlacement.OVERFLOW,
    )

    val visible: Boolean
        get() = placement == PlayerToolbarPlacement.BAR
}

data class PlayerToolbarLayout(
    val entries: List<PlayerToolbarEntry>,
    val alignment: PlayerControlBarAlignment = PlayerControlBarAlignment.LEFT,
) {
    val visibleButtons: List<PlayerToolbarButton>
        get() = entries.filter { it.placement == PlayerToolbarPlacement.BAR }.map { it.button }

    val overflowButtons: List<PlayerToolbarButton>
        get() = entries.filter { it.placement == PlayerToolbarPlacement.OVERFLOW }.map { it.button }

    val hiddenButtons: List<PlayerToolbarButton>
        get() = entries.filter { it.placement == PlayerToolbarPlacement.HIDDEN }.map { it.button }

    val showOverflowArrow: Boolean
        get() = overflowButtons.isNotEmpty()

    fun withPlacement(button: PlayerToolbarButton, placement: PlayerToolbarPlacement): PlayerToolbarLayout =
        copy(entries = entries.map { if (it.button == button) it.copy(placement = placement) else it })

    fun withVisibility(button: PlayerToolbarButton, visible: Boolean): PlayerToolbarLayout =
        withPlacement(button, if (visible) PlayerToolbarPlacement.BAR else PlayerToolbarPlacement.HIDDEN)

    fun withAlignment(newAlignment: PlayerControlBarAlignment): PlayerToolbarLayout =
        copy(alignment = newAlignment)

    fun moved(fromIndex: Int, toIndex: Int): PlayerToolbarLayout {
        if (fromIndex !in entries.indices || toIndex !in entries.indices || fromIndex == toIndex) return this
        val updated = entries.toMutableList()
        updated.add(toIndex, updated.removeAt(fromIndex))
        return copy(entries = updated)
    }

    fun encode(): String {
        val base = entries.joinToString(",") { entry ->
            "${entry.button.storageId}:${entry.placement.storageCode}"
        }
        return "$base;v2;align=${alignment.storageId}"
    }

    companion object {
        val Default = PlayerToolbarLayout(
            listOf(
                PlayerToolbarButton.WATCH_PARTY,
                PlayerToolbarButton.PICTURE_IN_PICTURE,
                PlayerToolbarButton.QUALITY,
                PlayerToolbarButton.SUBTITLES,
                PlayerToolbarButton.AUDIO,
                PlayerToolbarButton.NIGHT_MODE,
                PlayerToolbarButton.NEXT_EPISODE,
                PlayerToolbarButton.LIVE_CHANNELS,
                PlayerToolbarButton.MATCH_DETAILS,
                PlayerToolbarButton.SPEED,
                PlayerToolbarButton.RESIZE,
                PlayerToolbarButton.CHAPTERS,
                PlayerToolbarButton.SWITCH_ENGINE,
                PlayerToolbarButton.SHUFFLE,
                PlayerToolbarButton.ORIENTATION,
                PlayerToolbarButton.CAST,
            ).map { PlayerToolbarEntry(it, PlayerToolbarPlacement.BAR) } +
                listOf(
                    PlayerToolbarButton.SLEEP_TIMER,
                    PlayerToolbarButton.SOURCES,
                    PlayerToolbarButton.EPISODES,
                    PlayerToolbarButton.RATE,
                    PlayerToolbarButton.EXTERNAL_PLAYER,
                    PlayerToolbarButton.PLAYBACK_INFO,
                    PlayerToolbarButton.VIDEO_SETTINGS,
                    PlayerToolbarButton.SUBMIT_INTRO,
                ).map { PlayerToolbarEntry(it, PlayerToolbarPlacement.OVERFLOW) },
        )

        fun decode(value: String?): PlayerToolbarLayout {
            if (value.isNullOrBlank()) return Default
            val segments = value.split(';')
            val entriesPart = segments.firstOrNull().orEmpty()
            var isV2 = false
            var alignment = PlayerControlBarAlignment.LEFT
            var legacyOverflowEnabled = true
            for (meta in segments.drop(1)) {
                val trimmed = meta.trim()
                if (trimmed.equals("v2", ignoreCase = true)) {
                    isV2 = true
                    continue
                }
                val key = trimmed.substringBefore('=').trim().lowercase()
                val rawVal = trimmed.substringAfter('=', "").trim()
                when (key) {
                    "align" -> alignment = PlayerControlBarAlignment.fromStorageId(rawVal)
                    "overflow" -> legacyOverflowEnabled = rawVal == "1" || rawVal.equals("true", ignoreCase = true)
                }
            }
            val rawTokens = entriesPart.split(',')
            val hasExplicitOverflowToken = rawTokens.any { token ->
                token.substringAfter(':', "").trim().equals("o", ignoreCase = true)
            }
            val legacyHiddenMeansOverflow = !isV2 && !hasExplicitOverflowToken && legacyOverflowEnabled
            val parsed = rawTokens.mapNotNull { token ->
                val button = PlayerToolbarButton.fromStorageId(token.substringBefore(':').trim())
                    ?: return@mapNotNull null
                val rawCode = token.substringAfter(':', "v")
                PlayerToolbarEntry(
                    button = button,
                    placement = PlayerToolbarPlacement.fromStorageCode(
                        code = rawCode,
                        legacyHiddenMeansOverflow = legacyHiddenMeansOverflow,
                    ),
                )
            }.distinctBy { it.button }
            val missing = Default.entries.filter { default -> parsed.none { it.button == default.button } }
            return PlayerToolbarLayout(
                entries = parsed + missing,
                alignment = alignment,
            )
        }
    }
}
