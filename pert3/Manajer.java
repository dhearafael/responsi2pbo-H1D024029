// Gunakan keyword 'extends' untuk mewarisi class Karyawan
class Manajer extends Karyawan {

    // Variabel tambahan khusus Manajer
    double tunjangan;

    // Constructor
    public Manajer(String nama, double gaji, double tunjangan) {
        super(nama, gaji); // memanggil constructor parent
        this.tunjangan = tunjangan;
    }

    // Override method tampilInfo
    @Override
    void tampilInfo() {
        super.tampilInfo(); // tampilkan info dasar dari parent
        System.out.println("Tunjangan: Rp " + tunjangan);
        System.out.println("Total Gaji: Rp " + (gajiPokok + tunjangan));
    }
}
