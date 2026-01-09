//Q3.
class StudentRecord {
    int rollNo;
    String name;
    StudentRecord(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        StudentRecord s = (StudentRecord) obj;
        return this.rollNo == s.rollNo && this.name.equals(s.name);
    }
}
public class Equals {
    public static void main(String[] args) {
        StudentRecord s1 = new StudentRecord(101, "Sanchi");
        StudentRecord s2 = new StudentRecord(101, "Sanchi");
        if (s1.equals(s2))
            System.out.println("Both students are equal");
        else
            System.out.println("Both students are not equal");
    }
}
