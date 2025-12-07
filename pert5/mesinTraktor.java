class mesinTraktor extends defaultMesin {

    // Variabel khusus mesin traktor
    double kapasitasTarik;   // dalam ton

    // Constructor
    mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);     // panggil constructor mesin dasar
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Traktor " + namaMesin +
                        " | Tarik: " + kapasitasTarik + " ton" +
                        " | Tenaga: " + tenagaHP + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        // Rumus traktor:
        // performa = (tenagaHP × 0.9) + (kapasitasTarik × 10)
        return (tenagaHP * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }

    void suaraMesin() {
        System.out.println("GGGRRRR! Hidup mesinnn!");
    }
}
