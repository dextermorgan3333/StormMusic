package com.music.storm.data.settings

/**
 * The Octave Player look's options, as the "octave-player" look pack declares
 * them in its `settings` block.
 *
 * The pack is a declarative description of a now-playing screen — artwork size,
 * button size, where shuffle and repeat sit, the pause shrink, the quality tag,
 * the volume bar, the bottom bar and the output name. Storm draws its player
 * itself, so the pack's blocks become [com.music.storm.ui.player.octave.OctavePlayerScreen]
 * and these are the switches that screen reads. Defaults match the pack's own,
 * so a fresh install of the look looks like the pack author's screenshots.
 */

/** `coverSize`: how large the artwork is drawn, relative to the space it has. */
enum class OctaveCoverSize(val label: String, val fraction: Float) {
    SMALL("Small", 0.74f),
    MEDIUM("Medium", 0.88f),
    FULL("Full", 1.0f),
}

/** `buttonSize`: the transport row's scale. */
enum class OctaveButtonSize(val label: String, val scale: Float) {
    SMALL("Small", 0.86f),
    MEDIUM("Medium", 1.0f),
    LARGE("Large", 1.16f),
}

/** `modes`: whether shuffle and repeat sit beside the transport at all. */
enum class OctaveModes(val label: String) {
    SIDES("Beside controls"),
    OFF("Hidden"),
}

/** `badge`, `volume` and `deviceName` — each one is simply shown or hidden. */
enum class OctaveSwitch(val label: String) {
    ON("Shown"),
    OFF("Hidden"),
}

/** `bottomPos`: how far the bottom bar (lyrics / output / queue) sits from the edge. */
enum class OctaveBottomPos(val label: String) {
    HIGH("Higher"),
    NORMAL("Normal"),
    LOW("Lower"),
}

data class OctaveLook(
    val shrink: Boolean = true,
    val lyricsFocus: Boolean = false,
    val coverSize: OctaveCoverSize = OctaveCoverSize.FULL,
    val buttonSize: OctaveButtonSize = OctaveButtonSize.MEDIUM,
    val modes: OctaveModes = OctaveModes.SIDES,
    val badge: OctaveSwitch = OctaveSwitch.ON,
    val volume: OctaveSwitch = OctaveSwitch.ON,
    val bottomPos: OctaveBottomPos = OctaveBottomPos.NORMAL,
    val deviceName: OctaveSwitch = OctaveSwitch.OFF,
) {
    /** One prefs string — `key=value;key=value` — so a bad entry can only cost that one key. */
    fun encode(): String = listOf(
        "shrink=${shrink}",
        "lyricsFocus=${lyricsFocus}",
        "coverSize=${coverSize.name}",
        "buttonSize=${buttonSize.name}",
        "modes=${modes.name}",
        "badge=${badge.name}",
        "volume=${volume.name}",
        "bottomPos=${bottomPos.name}",
        "deviceName=${deviceName.name}",
    ).joinToString(";")

    companion object {
        fun decode(raw: String?): OctaveLook {
            val defaults = OctaveLook()
            if (raw.isNullOrBlank()) return defaults
            val map = raw.split(';').mapNotNull { part ->
                val cut = part.indexOf('=')
                if (cut <= 0) null else part.substring(0, cut) to part.substring(cut + 1)
            }.toMap()
            return OctaveLook(
                shrink = map["shrink"]?.toBooleanStrictOrNull() ?: defaults.shrink,
                lyricsFocus = map["lyricsFocus"]?.toBooleanStrictOrNull() ?: defaults.lyricsFocus,
                coverSize = enumOr(OctaveCoverSize.entries, map["coverSize"], defaults.coverSize),
                buttonSize = enumOr(OctaveButtonSize.entries, map["buttonSize"], defaults.buttonSize),
                modes = enumOr(OctaveModes.entries, map["modes"], defaults.modes),
                badge = enumOr(OctaveSwitch.entries, map["badge"], defaults.badge),
                volume = enumOr(OctaveSwitch.entries, map["volume"], defaults.volume),
                bottomPos = enumOr(OctaveBottomPos.entries, map["bottomPos"], defaults.bottomPos),
                deviceName = enumOr(OctaveSwitch.entries, map["deviceName"], defaults.deviceName),
            )
        }

        private fun <T : Enum<T>> enumOr(values: List<T>, raw: String?, fallback: T): T =
            values.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: fallback
    }
}