public class Buku07 {
    String kodeBuku;    // Menyimpan Kode Buku
    String judul;       // Menyimpan Judul Buku
    String penulis;     // Menyimpan Nama penulis Buku
    int tahunTerbit;    // Menyimpan Tahun Terbit Buku

    // Konstruktor untuk mengisi nilai atribut saat membuat objek buku
    public Buku07(String kodeBuku, String judul, String penulis, int tahunTerbit) {
        // Keyoword this diguntakan untuk membedakan artibut class, dengan parameter yg memiliki nama sama
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    // Method untuk menampilkan informasi buku
    public void tampilInformasi() {
        System.out.println("Kode Buku   : " + kodeBuku);    // Menampilkan kode buku
        System.out.println("Judul       : " + judul);       // Menampilkan judul buku
        System.out.println("Penulis     : " + penulis);     // Menampilkan nama penulis buku
        System.out.println("Tahun Terbit: " + tahunTerbit); // Menampilkan tahun terbit buku
    }
}