# DoubleLinkedPlayList 🎵

This project is a simple **playlist application** built using a **doubly linked list** structure. Each song is stored as a `Song` node, allowing you to move forward/backward, remove the current song, or print the entire playlist.

---

## 📁 Classes

* **Song.java** → Represents a single song node (`songName`, `next`, `prev`).
* **DoubleLinkedPlayList.java** → Handles playlist operations:

  * `addSong(title)` → Adds a song to the playlist.
  * `nextSong()` / `prevSong()` → Navigate between songs.
  * `removeCurrent()` → Removes the current song.
  * `printPlaylist()` → Prints all songs in the playlist.
* **Main.java** → Demonstrates how to use the playlist.

---

## 🚀 How to Run

```bash
# Compile
javac -d bin src/secondyear/veriLabi/fourthLab/*.java

# Run
java -cp bin secondyear.veriLabi.fourthLab.Main
```

> Note: Avoid using Turkish characters in package names (use `veriLabi` instead of `veriLabı`). Otherwise, compilation may fail.

---

## 💡 Example Output

```
PLAYLIST:
1: -> Belkis Ozener - Sevemedim Kara Gozlum
2: -> Billie Eilish - Ocean Eyes
3: -> Sebnem Ferah - Sigara
...
END
Removing: Justin Timberlake - SexyBack
```

---

## 🔧 Suggestions

* Add looping support (return to start when reaching the end).
* Add a simple GUI or JUnit tests for better visualization and testing.

---

🧠 **Purpose:** Practice and understand the logic of doubly linked lists for Data Structures and Algorithms courses.
