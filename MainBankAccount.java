public class Main {
    public static void main(String[] args) {
        try {
            BankAccount account = new BankAccount("FR7630006000011234567890189", 15000);
            System.out.println("Solde initial : " + account.getFormattedBalance());

            account.deposit(5000);
            System.out.println("Après dépôt : " + account.getFormattedBalance());

            account.withdraw(12000);
            System.out.println("Après retrait : " + account.getFormattedBalance());

            account.withdraw(10000);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception : " + e.getMessage());
        }

        try {
            BankAccount invalidAccount = new BankAccount("   ", 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception : " + e.getMessage());
        }
    }
}
