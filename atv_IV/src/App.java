public class App {
    public static void main(String[] args){
        ContaCorrente conta1 = new ContaCorrente();
        ContaCorrente conta2 = new ContaCorrente();
        ContaCorrente conta3 = new ContaCorrente();
        Banco banco = new Banco(
        "Hugo", conta1,
        "Matheus", conta2,
        "Iasmin", conta3);
        System.out.println("Saldo de hugo é " + banco.getSaldo("Hugo"));
        System.out.println("Saldo de Iasmin é " + banco.getSaldo("Iasmin"));
        System.out.println("Saldo de Matheus é " + banco.getSaldo("Matheus"));
        banco.creditar("Hugo", 400);
        System.out.println("Foi Creditado 400 reais na conta de Hugo");
        banco.debitar("Iasmin", 200);
        System.out.println("Foi Debitado 200 reais na conta de Iasmin");
        banco.creditar("Matheus", 500);
        System.out.println("Foi Creditado 500 reais na conta de Matheus");
        System.out.println("Saldo de hugo é " + banco.getSaldo("Hugo"));
        System.out.println("Saldo de Iasmin é " + banco.getSaldo("Iasmin"));
        System.out.println("Saldo de Matheus é " + banco.getSaldo("Matheus"));
        banco.transferir("Hugo", "Iasmin", 300);
        System.out.println("Foi transferido 300 reais da conta de Hugo para a Conta de Iasmin");
        System.out.println("Saldo de hugo é " + banco.getSaldo("Hugo"));
        System.out.println("Saldo de Iasmin é " + banco.getSaldo("Iasmin"));
        System.out.println("Saldo de Matheus é " + banco.getSaldo("Matheus"));
    }
}