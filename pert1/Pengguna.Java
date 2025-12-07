class Pengguna {
    // State (variabel)
    int umur;            // tahun
    double berat;        // kg
    double tinggi;       // cm

    // Konstanta faktor aktivitas (tidak boleh diubah)
    public static final double FAKTOR_AKTIVITAS = 1.2;

    // Constructor untuk mengisi data pengguna
    public Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // 1. Fungsi hitung BMI
    double hitungBMI() {
        double tinggiMeter = tinggi / 100.0;
        return berat / (tinggiMeter * tinggiMeter);
    }

    // 2. Prosedur tampil kategori BMI
    void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // 3. Menghitung kebutuhan kalori
    double hitungKalori() {
        return berat * FAKTOR_AKTIVITAS * 10;
    }

    // 4. Menampilkan semua info
    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("BMI: " + String.format("%.2f", hitungBMI()));
        tampilKategori();
        System.out.println("Kebutuhan Kalori: " + hitungKalori() + " kal/hari");
        System.out.println("====================================");
    }
}
