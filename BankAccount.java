import java.util.Random;

public class BankAccount {

    private MeezanBank bank;
    private Person user;
    private int number;
    private double balance;

    public BankAccount(Person person, double balance, MeezanBank bank){
        this.user = person;
        this.balance = balance;
        this.bank = bank;
        Random random = new Random();
        this.number = 1000000 + random.nextInt(7777777);
    }

    public void info(){
        System.out.println("name" + this.user.getName());
        System.out.println("balance"+  this.balance);
        System.out.println("account#" + this.number);
    }
  
    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("negative values not allowed");
        }
        if (amount >= this.balance) {
            System.out.println("insufficient balance");
        }
    this.balance += amount;  // Add to existing balance
    bank.add(amount);
    }

    public void withdraw(double amount) {
              if (amount < 0) {
            System.out.println("negative values not allowed");
        }
    this.balance -= amount;  // Subtract from existing balance
    bank.subtract(amount);
    }
}
