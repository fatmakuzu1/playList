package secondyear.veriLabı.fourthLab;

public class Song {
    String songName;    // Name of the song (Şarkının adı)
    Song next;         // Reference to next song in playlist (Çalma listesindeki sonraki şarkıya referans)
    Song prev;         // Reference to previous song in playlist (Çalma listesindeki önceki şarkıya referans)

    // Constructor: Initialize a new song node (Yapıcı: Yeni şarkı düğümünü başlat)
    public Song(String songName) {
        this.songName = songName;    // Set song name (Şarkı adını ayarla)
        this.next = null;            // Initialize next as null - no next song yet (Sonraki bağlantıyı null yap - henüz sonraki şarkı yok)
        this.prev = null;            // Initialize prev as null - no previous song yet (Önceki bağlantıyı null yap - henüz önceki şarkı yok)
    }
}