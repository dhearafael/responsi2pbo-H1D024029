public class EWalletPayment implements PaymentMethod {

    // Atribut yang diperlukan
    private String serviceName;      // Nama layanan e-wallet (OVO, Dana, Gopay)
    private double paymentAmount;    // Nominal transaksi
    private double balance;          // Saldo pengguna

    // Constructor
    public EWalletPayment(String serviceName, double paymentAmount, double balance) {
        this.serviceName = serviceName;
        this.paymentAmount = paymentAmount;
        this.balance = balance;
    }

    // Implementasi method dari interface

    @Override
    public String processPayment() {
        double fee = getTransactionFee();
        double total = paymentAmount + fee;

        if (balance >= total) {
            balance -= total;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + serviceName;
    }

    @Override
    public double getTransactionFee() {
        return 2000; // biaya tetap
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
