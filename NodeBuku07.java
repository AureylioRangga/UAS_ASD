public class NodeBuku07 {
    Buku07 data;        // Menyimpan data buku pada node
    NodeBuku07 left;    // Pointer/refrensi ke kiri
    NodeBuku07 right;   // Pointer/refrensi ke kanan

    // Konstruktor untuk membuat node baru dengan data buku
    public NodeBuku07(Buku07 data) {
        this.data = data;   // Mengisi data buku pada node
        this.left = null;   // Menginisialisasi pointer kiri dengan null
        this.right = null;  // Menginisialisasi pointer kanan dengan null
    }
}