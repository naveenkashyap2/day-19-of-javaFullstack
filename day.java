//--------------------------------------types of inheritance------------------------------\\

// 1. Single Inheritance
// 2. Multilevel Inheritance
// 3. Hierarchical Inheritance
// 4. Multiple Inheritance (Not Supported in Java Classes)
// 5. Hybrid Inheritance

public class day {
    public static void main(String[] args) {

        // Single + Multilevel Inheritance Example
        CSEEngineerStudent s1 = new CSEEngineerStudent();

        s1.name = "Naveen";
        s1.age = 22;
        s1.rollNo = 101;
        s1.college = "ABC College";

        s1.markAttendance();
        s1.attendLab();

        System.out.println("----------------");

        // super keyword example
        Dog d1 = new Dog();
        d1.display();
    }
}

class Student {
    String name;
    int age;
    int rollNo;

    public void markAttendance() {
        System.out.println("Attendance marked");
    }
}

class EngineerStudent extends Student {
    String college;

    void attendLab() {
        System.out.println(
                super.name + " , " +
                        super.age + " , " +
                        super.rollNo + " , " +
                        college);
    }
}

class CSEEngineerStudent extends EngineerStudent {
    void leloLab() {
        System.out.println("CSE Lab Attended");
    }
}

// -------------------- super keyword --------------------

class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog Bark");
    }

    void display() {
        super.sound(); // Parent Method
        sound(); // Current Class Method
    }
}