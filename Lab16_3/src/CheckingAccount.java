class CheckingAccount extends Account{
    CheckingAccount(double amount){
        super("checking", amount);
    }
    void withdraw(double amount) {
        setAmount(getAmount() - amount);
    }
    @Override
    void computeInterest() {
        amount += amount * 0.5/100;
    }
}
