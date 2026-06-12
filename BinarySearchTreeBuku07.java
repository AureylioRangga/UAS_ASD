public class BinarySearchTreeBuku07 {
    NodeBuku07 root; // Menyimpan refrensi ke node akar root dari pohonnnya

    // KOnstruktor untuk menginisialisasi pohon dengan root null
    public BinarySearchTreeBuku07() {
        this.root = null;
    }

    // Method untuk mengecek apakah pohon kosong atau tidak
    public boolean isEmpty() {
        return root == null;
    }

    // Method untuk menambahkan data buku ke dalam pohon
    public void add(Buku07 data) {
        NodeBuku07 newNode = new NodeBuku07(data); // Membuat node baru dari data buku
        // jika pohon masih kosong, maka node baru akan menjadi root
        if (isEmpty()) {
            root = newNode;
        // Jika pohon tidak kosong, maka kita cari posisi yang tepat untuk menambahkan node baru
        } else {
            NodeBuku07 current = root;
            NodeBuku07 parent = null;
            // Mencari posisi yang tepat untuk node baru
            while (current != null) {
                parent = current;
                  // Jika kode buku lebih kecil, bergerak ke subtree kiri
                if (data.kodeBuku.compareTo(current.data.kodeBuku) < 0) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }
             // Menentukan posisi node baru
            if (data.kodeBuku.compareTo(parent.data.kodeBuku) < 0) {
                parent.left = newNode;
            } else {
                parent.right = newNode;
            }
        }
    }

    // Method untuk mencari buku berdasarkan kode buku
    public boolean find(String kodeBuku) {
        NodeBuku07 current = root; // Mulai pencarian dari root
        while (current != null) {
            int cmp = kodeBuku.compareTo(current.data.kodeBuku);  // Membandingkan kode yang dicari dengan kode pada node saat ini
            // Jika kode yang dicari sama dengan kode pada node saat ini, maka buku ditemukan
            if (cmp == 0) {
                return true;
            // Jika kode yang dicari lebih kecil, bergerak ke subtree kiri
            } else if (cmp < 0) {
                current = current.left;
            // Jika kode yang dicari lebih besar, bergerak ke subtree kanan
            } else {
                current = current.right;
            }
        }
        return false;
    }

    // Method untuk melakukan traversal in-order pada pohon
    public void traverseInOrder(NodeBuku07 node) {
        // Jika node tidak null, kunjungi subtree kiri, tampilkan data, lalu kunjungi subtree kanan
        if (node != null) {
            traverseInOrder(node.left);
            node.data.tampilInformasi();
            System.out.println("----------------------------");
            traverseInOrder(node.right);
        }
    }

    // Method untuk melakukan traversal pre-order pada pohon
    public void traversePreOrder(NodeBuku07 node) {
        if (node != null) {
            node.data.tampilInformasi();
            System.out.println("----------------------------");
            traversePreOrder(node.left);   // Kunjungi subtree kiri
            traversePreOrder(node.right); // Kunjungi subtree kanan
        }
    }

    // Method untuk menghitung jumlah buku dalam pohon
    public int hitungJumlahBuku(NodeBuku07 node) {
         // Jika node kosong, jumlahnya 0
        if (node == null) {
            return 0;
        }
        // 1 untuk node saat ini, ditambah jumlah node kiri dan kanan
        return 1 + hitungJumlahBuku(node.left) + hitungJumlahBuku(node.right);
    }

    // Method untuk mencari buku dengan tahun terbit paling lama
    public Buku07 cariBukuTertua(NodeBuku07 node) {
        // Jika node kosong, tidak ada buku, jadi kembalikan null
        if (node == null) {
            return null;
        }
        Buku07 tertua = node.data;                  // Cari buku tertua di subtree kanan
        Buku07 kiri = cariBukuTertua(node.left);    // Cari buku tertua di subtree kiri
        Buku07 kanan = cariBukuTertua(node.right);  // Cari buku tertua di subtree kanan
        // Bandingkan dengan hasil dari subtree kiri
        if (kiri != null && kiri.tahunTerbit < tertua.tahunTerbit) {
            tertua = kiri;
        }
        // Bandingkan dengan hasil dari subtree kanan
        if (kanan != null && kanan.tahunTerbit < tertua.tahunTerbit) {
            tertua = kanan;
        }
        return tertua;   // Mengembalikan buku tertua
    }
}