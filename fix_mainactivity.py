path = 'app/src/main/java/com/music/storm/MainActivity.kt'
with open(path) as f:
    lines = f.readlines()

# Delete lines 2788-2847 (0-indexed: 2787 to 2846 inclusive)
del lines[2787:2847]

# OctavePlayerScreen block - each line is a list element
octave_block = [
    '            OctavePlayerScreen(\n',
    '                song = displayedSong,\n',
    '                accountName = account?.name,\n',
    '                playedBy = playedBy,\n',
    '                isPlaying = player.isPlaying,\n',
    '                isLoading = playPauseBusy,\n',
    '                position = player.position,\n',
    '                durationMs = player.durationMs,\n',
    '                repeatMode = player.repeatMode,\n',
    '                shuffleEnabled = shuffleEnabled,\n',
    '                isLiked = likeStatusOf(displayedSong) == LikeStatus.LIKE,\n',
    '                lyrics = lyrics.orEmpty(),\n',
    '                onPlayPause = { togglePlayPause() },\n',
    '                onNext = { controller?.seekToNextMediaItem() },\n',
    '                onPrevious = { controller?.seekToPrevious() },\n',
    '                onSeekMs = { targetMs ->\n',
    '                    controller?.let { p ->\n',
    '                        val duration = p.duration\n',
    '                        if (duration > 0) {\n',
    '                            p.seekTo(targetMs.coerceIn(0L, (duration - SEEK_END_GUARD_MS).coerceAtLeast(0L)))\n',
    '                        }\n',
    '                    }\n',
    '                },\n',
    '                onToggleShuffle = { controller?.toggleShuffle() },\n',
    '                onCycleRepeat = {\n',
    '                    controller?.let {\n',
    '                        val next = when (it.repeatMode) {\n',
    '                            Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL\n',
    '                            Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE\n',
    '                            else -> Player.REPEAT_MODE_OFF\n',
    '                        }\n',
    '                        AppSettings.setRepeatMode(next)\n',
    '                        it.repeatMode = next\n',
    '                    }\n',
    '                },\n',
    '                onToggleLike = { toggleLikeOf(displayedSong) },\n',
    '                onOpenSongMenu = {\n',
    '                    menuFromQueue = false\n',
    '                    menuFromPlayer = true\n',
    '                    songMenuOrigin = null\n',
    '                    songMenuAnchor = MenuAnchor.consume()\n',
    '                    songActions = song\n',
    '                    if (!AppSettings.reduceDynamicBlur.value && !playerLiveCanvas) playerBackdrop.capture()\n',
    '                },\n',
    '                onOpenQueue = {\n',
    '                    AppSettings.setLastPlayerScreen(com.music.storm.data.settings.LastPlayerScreen.QUEUE)\n',
    '                    posterSubScreen = com.music.storm.data.settings.LastPlayerScreen.QUEUE\n',
    '                },\n',
    '                onDismiss = { dismissPlayer() },\n',
    '            )\n',
]

# Insert at index 2787 (after the if condition line at index 2786)
new_lines = lines[:2787] + octave_block + lines[2787:]

with open(path, 'w') as f:
    f.writelines(new_lines)
print('Done')