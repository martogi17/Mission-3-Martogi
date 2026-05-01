public class BankAccount {
    private String idRekening;
    private String pemilik;
    private double totalSaldo;

    public BankAccount(String idRekening, String pemilik) {
        this.idRekening = idRekening;
        this.pemilik = pemilik;
        this.totalSaldo = 0.0;
    }

    public String lihatPemilik() {
        return pemilik;
    }

    public double lihatSaldo() {
        return totalSaldo;
    }

    public void setor(double uang) {
        if (uang > 0) {
            totalSaldo = totalSaldo + uang;
            System.out.println("Setor berhasil, saldo kini: " + totalSaldo);
        } else {
            System.out.println("Setor gagal! Nominal tidak valid.");
        }
    }

    public void ambil(double uang) {
        if (uang <= totalSaldo) {
            totalSaldo = totalSaldo - uang;
            System.out.println("Ambil uang berhasil, sisa saldo: " + totalSaldo);
        } else {
            System.out.println("Pengambilan gagal! Saldo kurang.");
        }
    }
}