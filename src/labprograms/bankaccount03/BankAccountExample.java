package labprograms.bankaccount03;

class BankAccount {
    private double balance;

    //setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;

        } else {
            System.out.println("negative balance not allowed");
        }


    }

    public double getBalance() {
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        //setting vaild balance
        b1.setBalance(4000);

        System.out.println("balance:" + b1.getBalance());
        //trying to set negitive balance

        b1.setBalance(-3000);
        //balance should remain unchanged
        System.out.println("balance:" + b1.getBalance());

        //direct acces is not allowed
        //b1.balance=-3000;//comilation error

    }
}
