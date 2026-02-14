import java.util.Stack;

// Class Aksi untuk merepresentasikan setiap aksi pengguna
class Aksi {
    private String deskripsiAksi;
    private long timestamp;
    
    public Aksi(String deskripsiAksi) {
        this.deskripsiAksi = deskripsiAksi;
        this.timestamp = System.currentTimeMillis();
    }
    
    public String getDeskripsiAksi() {
        return deskripsiAksi;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return "Aksi: " + deskripsiAksi + " (pada: " + timestamp + ")";
    }
}

// Class ManajerUndo yang mengelola semua aksi menggunakan Stack
class ManajerUndo {
    private Stack<Aksi> stackAksi;
    private int kapasitasMaksimal;
    
    // Konstruktor dengan kapasitas tak terbatas
    public ManajerUndo() {
        this.stackAksi = new Stack<>();
        this.kapasitasMaksimal = -1; // -1 berarti tak terbatas
    }
    
    // Konstruktor dengan kapasitas maksimal
    public ManajerUndo(int kapasitasMaksimal) {
        this.stackAksi = new Stack<>();
        this.kapasitasMaksimal = kapasitasMaksimal;
    }
    
    // Menambahkan aksi baru
    public void tambahAksi(Aksi aksi) {
        if (kapasitasMaksimal != -1 && stackAksi.size() >= kapasitasMaksimal) {
            System.out.println("Peringatan: Kapasitas undo penuh. Aksi tertua akan dihapus.");
        }
        stackAksi.push(aksi);
        System.out.println("Aksi ditambahkan: " + aksi.getDeskripsiAksi());
    }
    
    // Membatalkan aksi terakhir
    public Aksi batalkanAksi() {
        if (apakahKosong()) {
            System.out.println("Tidak ada aksi yang bisa dibatalkan.");
            return null;
        }
        Aksi aksiDibatalkan = stackAksi.pop();
        System.out.println("Aksi dibatalkan: " + aksiDibatalkan.getDeskripsiAksi());
        return aksiDibatalkan;
    }
    
    // Melihat aksi terakhir tanpa menghapus
    public Aksi lihatAksiTerakhir() {
        if (apakahKosong()) {
            System.out.println("Tidak ada aksi dalam riwayat.");
            return null;
        }
        return stackAksi.peek();
    }
    
    // Memeriksa apakah stack kosong
    public boolean apakahKosong() {
        return stackAksi.isEmpty();
    }
    
    // Mendapatkan jumlah aksi yang tersimpan
    public int jumlahAksi() {
        return stackAksi.size();
    }
    
    // Menampilkan semua aksi dalam riwayat
    public void tampilkanSemuaAksi() {
        if (apakahKosong()) {
            System.out.println("Tidak ada aksi dalam riwayat.");
            return;
        }
        
        System.out.println("\n=== Daftar Semua Aksi (dari terlama ke terbaru) ===");
        Stack<Aksi> tempStack = new Stack<>();
        tempStack.addAll(stackAksi);
        
        int nomor = 1;
        for (Aksi aksi : tempStack) {
            System.out.println(nomor + ". " + aksi.getDeskripsiAksi());
            nomor++;
        }
        System.out.println("===============================================\n");
    }
}

// Class Main untuk demonstrasi
public class SistemUndoEditor {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRASI SISTEM UNDO EDITOR TEKS ===\n");
        
        // Membuat objek ManajerUndo
        ManajerUndo manajerUndo = new ManajerUndo();
        
        // Simulasi beberapa aksi pengguna
        System.out.println("--- Melakukan beberapa aksi ---");
        manajerUndo.tambahAksi(new Aksi("Mengetik 'Halo'"));
        manajerUndo.tambahAksi(new Aksi("Mengetik ' dunia'"));
        manajerUndo.tambahAksi(new Aksi("Menebalkan teks"));
        manajerUndo.tambahAksi(new Aksi("Menghapus baris terakhir"));
        manajerUndo.tambahAksi(new Aksi("Menyisipkan gambar"));
        
        // Menampilkan jumlah aksi
        System.out.println("\nJumlah aksi tersimpan: " + manajerUndo.jumlahAksi());
        
        // Melihat aksi terakhir tanpa menghapus
        System.out.println("\n--- Melihat aksi terakhir ---");
        Aksi aksiTerakhir = manajerUndo.lihatAksiTerakhir();
        if (aksiTerakhir != null) {
            System.out.println("Aksi terakhir: " + aksiTerakhir.getDeskripsiAksi());
        }
        
        // Menampilkan semua aksi
        manajerUndo.tampilkanSemuaAksi();
        
        // Simulasi Undo beberapa kali
        System.out.println("--- Melakukan Undo beberapa kali ---");
        manajerUndo.batalkanAksi(); // Membatalkan "Menyisipkan gambar"
        manajerUndo.batalkanAksi(); // Membatalkan "Menghapus baris terakhir"
        manajerUndo.batalkanAksi(); // Membatalkan "Menebalkan teks"
        
        // Menampilkan sisa aksi setelah Undo
        System.out.println("\nSisa aksi setelah 3x Undo: " + manajerUndo.jumlahAksi());
        manajerUndo.tampilkanSemuaAksi();
        
        // Melakukan aksi baru setelah beberapa Undo
        System.out.println("--- Melakukan aksi baru setelah Undo ---");
        manajerUndo.tambahAksi(new Aksi("Memiringkan teks"));
        
        // Menampilkan aksi terkini
        manajerUndo.tampilkanSemuaAksi();
        
        // Melakukan Undo hingga habis
        System.out.println("--- Mengosongkan riwayat Undo ---");
        while (!manajerUndo.apakahKosong()) {
            manajerUndo.batalkanAksi();
        }
        
        // Mencoba Undo saat tidak ada aksi
        System.out.println("\n--- Mencoba Undo saat kosong ---");
        manajerUndo.batalkanAksi();
        
        // Memeriksa apakah kosong
        System.out.println("Apakah riwayat kosong? " + manajerUndo.apakahKosong());
        
        System.out.println("\n=== DEMONSTRASI SELESAI ===");
    }
}