//Q2.
abstract class Student {
    int rollNo;
    long regNo;
    void getInput() {
        rollNo = 2205180;
        regNo = 1234567890L;
    }
    abstract void course();
}
class Kiitian extends Student {
    @Override
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }
    void display() {
        System.out.println("Rollno - " + rollNo);
        System.out.println("Registration no - " + regNo);
        course();
    }
}
public class Abstract{
    public static void main(String[] args) {
        Kiitian k = new Kiitian();
        k.getInput();
        k.display();
    }
}

