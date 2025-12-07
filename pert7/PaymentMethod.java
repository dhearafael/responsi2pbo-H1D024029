public interface PaymentMethod {

    // Memproses pembayaran dan mengembalikan status proses
    String processPayment();

    // Mengembalikan informasi detail pembayaran
    String getPaymentDetails();

    // Mengembalikan biaya transaksi
    double getTransactionFee();

    // Mengembalikan saldo pengguna
    double getBalance();
}
