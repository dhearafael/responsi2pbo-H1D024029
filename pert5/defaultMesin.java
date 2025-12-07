class defaultMesin {

    // Variabel umum mesin
    String namaMesin;
    int tenagaHP;

    // Constructor
    defaultMesin(String nama, int hp) {
        this.namaMesin = nama;
        this.tenagaHP = hp;
    }

    // Method tampilInfo default
    void tampilInfo() {
        System.out.println("Mesin: " + namaMesin + " | Tenaga: " + tenagaHP + " HP");
    }

    // Performa dasar (bisa dioverride di subclass)
    double nilaiPerforma() {
        return tenagaHP * 1.0;   // default performa = hp × 1
    }

    // Kategori default
    String kategoriMesin() {
        return "Mesin Umum";
    }
}
