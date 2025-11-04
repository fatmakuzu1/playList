package secondyear.veriLabı.fourthLab;

public class Main {
    public static void main(String[] args) {
        DoubleLinkedPlayList playList = new DoubleLinkedPlayList(); // Create new playlist (Yeni çalma listesi oluştur)
        
        // Add songs to playlist (Çalma listesine şarkıları ekle)
        playList.addSong("Belkis Ozener - Sevemedim Kara Gozlum");
        playList.addSong("Billie Eilish - Ocean Eyes");
        playList.addSong("Sebnem Ferah - Sigara");
        playList.addSong("Justin Timberlake - SexyBack");
        playList.addSong("Yaslı Amca - Yakamoz Guzeli");
        playList.addSong("Barıs Manco - Bal Bocegi");

        playList.printPlaylist(); // Display all songs in playlist (Çalma listesindeki tüm şarkıları göster)

        // Navigate through playlist (Çalma listesinde gezin)
        playList.nextSong();     // Move to next song (Sonraki şarkıya geç)
        playList.nextSong();     // Move to next song (Sonraki şarkıya geç)
        playList.nextSong();     // Move to next song (Sonraki şarkıya geç)
        playList.nextSong();     // Move to next song (Sonraki şarkıya geç)
        playList.prevSong();     // Go back to previous song (Önceki şarkıya dön)
        
        playList.removeCurrent(); // Remove current song (Mevcut şarkıyı sil)
        playList.printPlaylist(); // Display updated playlist (Güncellenmiş çalma listesini göster)
    }
}