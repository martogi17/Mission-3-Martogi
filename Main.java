public class Main {
    public static void main(String[] args) {
        BankAccount data = new BankAccount("ACC-001", "Sharon");

        System.out.println("Saldo saat ini: " + data.lihatSaldo());

        data.setor(500);
        data.setor(-100);
        data.ambil(1000);
        data.ambil(200);

        System.out.println("Saldo terakhir: " + data.lihatSaldo());
    }
}