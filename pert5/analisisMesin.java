class analisisMesin {
    public static void main(String[] args) {

        // Buat array berisi berbagai jenis mesin
        defaultMesin[] daftarMesin = new defaultMesin[5];

        // Isi dengan objek mesinMotor
        daftarMesin[0] = new mesinMotor("MotorSport X", 150, "Sport");
        daftarMesin[1] = new mesinMotor("MotoCity Z", 125, "Matic");

        // Isi dengan objek mesinTraktor
        daftarMesin[2] = new mesinTraktor("Traktor MaxPro", 250, 500);

        // Isi dengan objek mesinTraktorListrik
        daftarMesin[3] = new mesinTraktorListrik("TrakVolt R1", 200, 450, 80);
        daftarMesin[4] = new mesinTraktorListrik("EcoTrak S", 180, 400, 95);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop tampilkan info masing-masing mesin
        for (defaultMesin m : daftarMesin) {
            m.tampilInfo();
            System.out.println("----------------------------");
        }

        System.out.println("\n=== KATEGORI & PERFORMA MESIN ===");

        // Loop kategori + performa
        for (defaultMesin m : daftarMesin) {
            System.out.println("Mesin: " + m.namaMesin +
                    " | Kategori: " + m.kategoriMesin() +
                    " | Performa: " + m.nilaiPerforma());
        }

        System.out.println("\n=== SUARA MESIN ===");

        // Loop menghasilkan suara mesin (instanceof)
        for (defaultMesin m : daftarMesin) {
            System.out.print(m.namaMesin + " -> ");

            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();

            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();

            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();

            } else {
                System.out.println("Mesin tidak memiliki suara khusus.");
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Cari mesin dengan performa tertinggi
        defaultMesin maxMesin = daftarMesin[0];
        for (defaultMesin m : daftarMesin) {
            if (m.nilaiPerforma() > maxMesin.nilaiPerforma()) {
                maxMesin = m;
            }
        }

        System.out.println("Mesin Terkuat: " + maxMesin.namaMesin +
                " | Performa: " + maxMesin.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Sorting berdasarkan performa (descending)
        java.util.Arrays.sort(daftarMesin, (a, b) ->
                Double.compare(b.nilaiPerforma(), a.nilaiPerforma())
        );

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + daftarMesin[i].namaMesin +
                    " | Performa: " + daftarMesin[i].nilaiPerforma());
        }
    }
}
