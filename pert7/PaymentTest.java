public class PaymentTest {

    public static void main(String[] args) {

        // Membuat objek EWalletPayment
        EWalletPayment pay = new EWalletPayment("OVO", 50000, 150000);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + pay.getBalance());
        System.out.println("Memproses pembayaran sebesar " + 50000 + "...");

        // Memproses pembayaran
        String result = pay.processPayment();
        System.out.println("\n" + result);

        // Menampilkan data setelah transaksi
        System.out.println("Sisa saldo: " + pay.getBalance());
        System.out.println("Detail Transaksi: " + pay.getPaymentDetails());
    }
}
