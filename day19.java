
//--------------------Encapsulation inheritance in java-------------------------\\

public class day19 {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();
        ba.deposit(500);
        ba.withdraw(300);

        System.out.println(ba.getBalance());

    }
}

class BankAccount {
    private double balance;

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) {
        balance -= amount;
    }


    // Getter and Setter function
    public double getBalance() {
        return balance; // Corrected return type to double
    }

}


class Student{
    private String name;
    private int rollNumber;
    private int age;
    private String college;

    Student(String name, int rollNumber, int age, String college){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
    }

    // getter and setter

    public String getName(){
          return name;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getCollege(){
        return college;
    }

    public void setCollege(String college){
        this.college = college;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }
}
