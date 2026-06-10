package lr2;

class BankDemo {
    public static void main(String[] args) {
        Bank account1 = new Bank("2281137", "Катя Дмитриевна", 1000);
        Bank account2 = new Bank("1337228", "Вера Алексеевна", 500);

        account1.deposit(200);
        account1.withdraw(150);
        System.out.println("Баланс " + account1.getHolderName() + ": " + account1.getBalance());

        account2.deposit(300);
        account2.withdraw(1000);
        System.out.println("Баланс " + account2.getHolderName() + ": " + account2.getBalance());
    }
}


