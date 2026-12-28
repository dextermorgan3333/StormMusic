path = 'app/src/main/java/com/music/storm/MainActivity.kt'
with open(path) as f:
    lines = f.readlines()

old_start = 2787
old_end = 2848

new_block = open('octave_block.txt').read() if False else None
# We'll just use a placeholder; instead read from a file we create separately.
PY