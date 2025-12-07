class mesinMotor extends defaultMesin {

    // Variabel khusus mesin motor
    String tipeMotor;

    // Constructor
    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);      // panggil constructor parent
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Motor " + namaMesin +
                        " | Tipe: " + tipeMotor +
                        " | Tenaga: " + tenagaHP + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        // Rumus performa mesin motor:
        // performa = tenagaHP × 1.2
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}
