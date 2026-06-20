
//----------------------------------Inheritance------------------------------------------\\


public class new19 {
  public static void main(String[] args) {
    EngineerStudent es = new EngineerStudent();
    es.markAttendance();
    es.attendLab();

    Student s1 = new Student();
    s1.markAttendance();
   


  }
}


class Student{
  String name;
  int age;

  public void markAttendance(){
    System.out.println("Attendance marked");
  }
}


class EngineerStudent extends Student{
    void attendLab(){
      System.out.println("lab attendance");
    }
}