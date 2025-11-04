package secondyear.veriLabı.fourthLab;

public class DoubleLinkedPlayList {
    private Song head;    // First node in the playlist (Çalma listesindeki ilk düğüm)
    private Song tail;    // Last node in the playlist (Çalma listesindeki son düğüm)
    private Song current; // Currently playing song (Şu an çalan şarkı)

    public void addSong(String title){
        Song newSong = new Song(title);  // Create new song node (Yeni şarkı düğümü oluştur)
        if (head == null) {              // If list is empty (Liste boşsa)
            head = tail = current = newSong;  // Set all pointers to new song (Tüm işaretçileri yeni şarkıya ayarla)
            return;  
        }
        tail.next = newSong;     // Link new song after tail (Yeni şarkıyı kuyruğa bağla)
        newSong.prev = tail;     // Set backward link (Geriye doğru bağlantıyı ayarla)
        tail = newSong;          // Update tail to new song (Kuyruğu yeni şarkı olarak güncelle)
    }

    public void nextSong(){
        if (current != null && current.next != null) {    // If there is a next song (Sonraki şarkı varsa)
            current = current.next;                        // Move to next song (Sonraki şarkıya geç)
            System.out.println("Now Playing: "+ current.songName);
        }else{
            System.out.println("End of Playlist. ");       // Reached end of list (Liste sonuna ulaşıldı)
        }
    }

    public void prevSong(){
        if (current != null && current.prev != null) {    // If there is a previous song (Önceki şarkı varsa)
            current = current.prev;                        // Move to previous song (Önceki şarkıya geç)
            System.out.println("Now Playing: "+ current.songName);
        }else{
            System.out.println("Start of PLaylist. ");     // At start of list (Liste başında)
        }
    }

    public void removeCurrent(){
        if (current == null) return;                      // Nothing to remove (Silinecek bir şey yok)
        System.out.println("Removing: "+current.songName);
        if (current.prev != null) {                       // If not removing head (Baş düğüm değilse)
            current.prev.next = current.next;             // Update forward link (İleri bağlantıyı güncelle)
        }else{
            head = current.next;                          // Update head (Başı güncelle)
        }
        if (current.next != null) {                       // If not removing tail (Son düğüm değilse)
            current.next.prev = current.prev;             // Update backward link (Geri bağlantıyı güncelle)
        }else{
            tail = current.prev;                          // Update tail (Sonu güncelle)
        }
        current = current.next != null ? current.next : head;  // Move current to next or head (Current'i sonraki veya başa taşı)
    }

    public void printPlaylist(){
        if (head == null) {                              // If list is empty (Liste boşsa)
            System.out.println("No SONG ");
            return;
        }else{
            Song currentSong = head;
            int idx = 1;                                 // Counter for songs (Şarkı sayacı)
            System.out.println("PLAYLIST: ");
            while (currentSong != null) {                // Traverse list (Listeyi dolaş)
                System.out.println(idx+": -> "+currentSong.songName );
                currentSong = currentSong.next;
                idx++;
            }
            System.out.println("END");
        }
    }
}