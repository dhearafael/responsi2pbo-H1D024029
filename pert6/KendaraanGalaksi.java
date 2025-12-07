public abstract class KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT/STATE
    // ==========================================================

    private String namaKendaraan;
    protected int energi;                // 0 - 100, boleh diakses subclass
    private int kapasitasPenumpang;


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.energi = 100;  // default
    }


    // ==========================================================
    // GETTER
    // ==========================================================

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public int getEnergi() {
        return energi;
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }


    // ==========================================================
    // METHOD BIASA
    // ==========================================================

    public final void tampilkanStatus() {
        System.out.println(
                namaKendaraan + " | Energi: " + energi + "% | Kapasitas: " + kapasitasPenumpang + " orang"
        );
    }


    // ==========================================================
    // ABSTRACT METHODS
    // ==========================================================

    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi(int jumlah);
}
