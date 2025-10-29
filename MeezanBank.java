public class MeezanBank {

    private static MeezanBank bank;
    private static String branch;
    private static int id;
    private static double balance;

    private MeezanBank(String branch, int id, double balance){
        this.branch = branch;
        this.id = id;
        this.balance = balance;
        System.out.println("bank instance is created");
    }

    public static MeezanBank create(String branch, int id, double balance){

        if (bank == null) {
            return new MeezanBank(branch,id,balance);
        }
        return bank;
    }

    public void add(double balance){
        this.balance += balance;
    }

      public void subtract(double balance){
        this.balance -= balance;
    }

    public void info(){
        System.out.println("=============================== ");
        System.out.println("branch : "+ branch);
        System.out.println("branch id : "+ id);
        System.out.println("branch balance : "+ balance);
        System.out.println("=============================== ");

    }


}
