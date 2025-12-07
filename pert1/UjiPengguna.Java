class UjiPengguna {
    public static void main(String[] args) {

        // 1. Membuat objek pengguna sesuai data uji coba
        Pengguna p = new Pengguna(25, 60, 170);

        // 2. Memanggil method untuk menampilkan seluruh informasi
        p.tampilInfo();

        // 3. Demonstrasi bahwa faktor aktivitas adalah konstanta (final)
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + Pengguna.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi\n");

        System.out.println("Jika kita mencoba menulis:");
        System.out.println("p.FAKTOR_AKTIVITAS = 1.5;");
        System.out.println("\nMaka compiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable FAKTOR_AKTIVITAS'");
    }
}
