import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount b=new BankAccount(7, "C joseph vijay", 52, "american exprrss");
        while (true) {
            System.out.println("Welcome to our Bank application");
            System.out.println("1->Get details");
            System.out.println("2->Deposit");
            System.out.println("3->Withdraw");
            System.out.println("4->Get Balance");
            System.out.println("5->Exit");

            System.out.println("Enter your chioce");
            int choice = sc.nextInt();
            if (choice == 1) {
                b.getDetails();
            } else if (choice == 2) {
                System.out.println("Enter the amount to deposit");
                int amount = sc.nextInt();
                b.deposit(amount);
            } else if (choice == 3) {
                System.out.println("Enter the amount to withdaraw");
                int amount = sc.nextInt();
                b.Withdraw(amount);
            } else if (choice == 4) {
                b.getBalance();
            } else {
                System.out.println("Thank you for visiting");
                break;
            }
        }
    }
}

class BankAccount {
    int id;
    String name;
    int age;
    String accounttype;
    Double balance = 0.0;

    public BankAccount(int id,String name,int age,String accounttype){
        this.id=id;
        this.name=name;
        this.age=age;
        this.accounttype=accounttype;
    }

    // public BankAccount(){
    // System.out.println("Object is created");
    // }
    // public BankAccount(int a){
    // System.out.println("This is parameterized constructor");
    // }
    public void getDetails() {
        System.out.println("Name" + this.name + "Id" + this.id + "age" + this.age + "Account type" + this.accounttype);
    }

    public void deposit(int amount) {
        this.balance += amount;
        System.out.println("Rs ." + amount + " was Depostited sucessfully");
    }

    public void Withdraw(int amount) {
        if (amount >= balance) {
            this.balance -= amount;
            System.out.println("Rs." + amount + "Is withdrawed from your account");
        } else {
            System.out.println("Insufficient Balance");
        }

    }

    public void getBalance() {
        System.out.println("This is your balance" + this.balance);
    }
}