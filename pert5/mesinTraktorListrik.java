class mesinTraktorListrik extends mesinTraktor {
    // Variabel khusus mesin traktor listrik
    double kapasitasBaterai;

    // Constructor
    mesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);  // panggil constructor traktor
        this.kapasitasBaterai = baterai;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Traktor Listrik " + namaMesin +
                        " | Tarik: " + kapasitasTarik + " ton" +
                        " | Baterai: " + kapasitasBaterai + " kWh" +
                        " | Tenaga: " + tenagaHP + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        // Rumus override: tenagaHP × 1.1 + kapasitasBaterai × 5
        return (tenagaHP * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}
