class Member extends Customer {
    // TODO: Tambahkan atribut tambahan
    private int poin;
    private String level;

    // TODO: Buat constructor dengan super
    public Member(String nama, String idCustomer, int totalBelanja, int poin, String level) {
        super(nama, idCustomer, totalBelanja); // memanggil constructor parent
        this.poin = poin;
        this.level = level;
    }

    @Override
    void tampilkanInfo() {
        // TODO: panggil super, lalu tampilkan data tambahan
        super.tampilkanInfo();  // memanggil info dari Customer
        System.out.println("Poin Reward: " + poin + " | Level: " + level);
    }
}
