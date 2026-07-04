import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
      
        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(new Buku("Pemrograman", 4));
        daftarBuku.add(new Buku("Matematika", 2));
        daftarBuku.add(new Buku("Dongeng", 3));
        daftarBuku.add(new Buku("Cerita Rakyat", 5));
        daftarBuku.add(new Buku("Novel", 6));
        daftarBuku.add(new Buku("Bahasa Indonesia", 3));
        daftarBuku.add(new Buku("Kimia", 1));
        daftarBuku.add(new Buku("Keluarga", 3));
        daftarBuku.add(new Buku("Fun Fiction", 3));
 
        BukuFileIO.simpanKeFile(daftarBuku,"data_buku.txt");
    }
}
