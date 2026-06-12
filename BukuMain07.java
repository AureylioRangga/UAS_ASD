public class BukuMain07 {
    public static void main(String[] args) {

        // Membuat objek Binary Search Tree untuk menyimpan data buku
        BinarySearchTreeBuku07 bst = new BinarySearchTreeBuku07();

        // Menambahkan data buku ke dalam BST
        bst.add(new Buku07("BK105", "Struktur Data", "Andi", 2020));
        bst.add(new Buku07("BK102", "Algoritma Dasar", "Budi", 2019));
        bst.add(new Buku07("BK108", "Basis Data", "Citra", 2021));
        bst.add(new Buku07("BK101", "Pemrograman Java", "Dewi", 2018));
        bst.add(new Buku07("BK104", "Sistem Operasi", "Eka", 2022));
        bst.add(new Buku07("BK107", "Jaringan Komputer", "Fajar", 2017));

        // Menampilkan seluruh data buku dengan traversal InOrder, (Kiri - Root - Kanan)
        System.out.println("======== Data Buku In-Order ========");
        bst.traverseInOrder(bst.root);

        // Menampilkan seluruh data buku dengan traversal PreOrder, (Root - Kiri - Kanan)
        System.out.println("\n======== Data Buku Pre-Order ========");
        bst.traversePreOrder(bst.root);

        //  Melakukan pencarian buku berdasarkan kode buku
        System.out.println("\n======== Hasil Pencarian Buku ========");
        // Mencari buku dengan kode BK104
        String cari1 = "BK104";
        if (bst.find(cari1)) {
            System.out.println("Pencarian " + cari1 + ": ditemukan");
        } else {
            System.out.println("Pencarian " + cari1 + ": tidak ditemukan");
        }

        // Mencari buku dengan kode BK110
        String cari2 = "BK110";
        if (bst.find(cari2)) {
            System.out.println("Pencarian " + cari2 + ": ditemukan");
        } else {
            System.out.println("Pencarian " + cari2 + ": tidak ditemukan");
        }

        // Menampilkan jumlah seluruh buku
        System.out.println("\n======== Jumlah Seluruh Buku =========");
        int jumlah = bst.hitungJumlahBuku(bst.root);
        System.out.println("Jumlah buku: " + jumlah);

        // Menampilkan data buku dengan tahun terbit paling lama
        System.out.println("\n======== Data Buku Tahun Terbit Paling Lama =========");
        Buku07 tertua = bst.cariBukuTertua(bst.root);
        if (tertua != null) {
            tertua.tampilInformasi();
        }
    }
}