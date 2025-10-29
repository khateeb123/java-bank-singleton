public class App {
    public static void main(String[] args) {

        MeezanBank bank =  MeezanBank.create("Gulber", 7777,1000);
        Person person = new Person("khateeb",20);

        BankAccount account = new BankAccount(person,100, bank);

        account.deposit(10);

        account.info();
        bank.info();


    }
}
