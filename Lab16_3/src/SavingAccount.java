class SavingAccount extends Account {
    SavingAccount(double amount) {
        super("savings", amount);
    }

    @Override
    void computeInterest() {
        amount += amount * 1/100;
    }
}