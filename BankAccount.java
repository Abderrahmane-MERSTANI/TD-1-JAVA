public class BankAccount {
    private String iban;
    private long balanceInCents;

    public BankAccount(String iban, long initBalance) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("IBAN ne peut pas être null ou vide");
        }
        if (initBalance < 0) {
            throw new IllegalArgumentException("Solde initial ne peut pas être négatif");
        }
        this.iban = iban;
        this.balanceInCents = initBalance;
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être supérieur à 0");
        }
        this.balanceInCents += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être supérieur à 0");
        }
        if (amount > this.balanceInCents) {
            throw new IllegalArgumentException("Solde insuffisant pour le retrait");
        }
        this.balanceInCents -= amount;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;
        return String.format("%d.%02d EUR", euros, cents);
    }

    public String getIban() {
        return iban;
    }
}
