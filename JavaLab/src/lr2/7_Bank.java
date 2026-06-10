package lr2;

interface BankInterface {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
}

class Bank implements BankInterface {
    private String acctNo;
    private String holderName;
    private double acctBalance;

    public Bank(String acctNo, String holderName, double initialBalance) {
        this.acctNo = acctNo;
        this.holderName = holderName;
        this.acctBalance = initialBalance;
    }

    public String getAcctNo() {
        return acctNo;
    }

    public String getHolderName() {
        return holderName;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            acctBalance += amount;
            System.out.println("На счёт " + holderName + " внесено: " + amount + ". Новый баланс: " + acctBalance);
        } else {
            System.out.println("Сумма пополнения должна быть положительной.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= acctBalance) {
            acctBalance -= amount;
            System.out.println("Со счёта " + holderName + " снято: " + amount + ". Новый баланс: " + acctBalance);
        } else if (amount > acctBalance) {
            System.out.println("Недостаточно средств для снятия " + amount + " со счёта " + holderName);
        } else {
            System.out.println("Сумма снятия должна быть положительной.");
        }
    }

    @Override
    public double getBalance() {
        return acctBalance;
    }
}


