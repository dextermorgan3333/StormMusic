package com.music.storm.ui.player.octave

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun OctavePlayerScreen(
    song: Any,
    accountName: String? = null,
    playedBy: String? = null,
    isPlaying: Boolean = false,
    isLoading: Boolean = false,
    position: Any? = null,
    durationMs: Long = 0L,
    repeatMode: Int = 0,
    shuffleEnabled: Boolean = false,
    isLiked: Boolean = false,
    lyrics: List<Any> = emptyList(),
    onPlayPause: () -> Unit = {},
    onNext: () -> Unit = {},
    onPrevious: () -> Unit = {},
    onSeekMs: (Long) -> Unit = {},
    onToggleShuffle: () -> Unit = {},
    onCycleRepeat: () -> Unit = {},
    onToggleLike: () -> Unit = {},
    onOpenSongMenu: () -> Unit = {},
    onOpenQueue: () -> Unit = {},
    onDismiss: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    // Minimal stub to satisfy compilation; full implementation omitted.
}