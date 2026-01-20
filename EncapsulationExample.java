/*package OOPS;

//concrete class
public class EncapsulationExample {

    private int id;
    private String name;
    private long phoneno;
   //public double balance; // is calulated via deposit() and withdraw()
    private double balance;

    
    public int getId() {
        return id;
    }
 
    public String getName() {
        return name;
    }
    public void setName(String Aadharname) {
        
        this.name = Aadharname;
    }
    public long getPhoneno() {
        return phoneno;
    }
    public void setPhoneno(long phoneno) {

        if(phoneno >= 10)
        this.phoneno = phoneno;
    }

    public  void deposit(double amount)
    {
        if(amount>0)
        {
            balance += amount;
        }
    }
    public double getBalance() {
        return balance;
    }

    public static void main(String[] ar)
    {

        EncapsulationExample obj = new EncapsulationExample();
        obj.setName("Varun");

        obj.deposit(5000);
        System.out.println("Hi!" + obj.getName() +"After depositing the updated Balance is:" + obj.getBalance());
    }
    
}
*/


package OOPS;

public class EncapsulationExample {

    static class BankAccount {
        private String accountHolder;
        private double balance;

        public BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            balance += amount;
        }

        public void withdraw(double amount) {
            balance -= amount;
        }
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Varun", 5000);
        acc.deposit(2000);
        acc.withdraw(1000);

        System.out.println("Balance: " + acc.getBalance());
    }
}
