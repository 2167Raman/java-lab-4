class Student {
    int rollno;
    String name;

    Student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    public boolean equals(Object obj) {
        Student s = (Student) obj;
        return this.rollno == s.rollno && this.name.equals(s.name);
    }
}

public class EqualsDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(101, "Rahul");

        if (s1.equals(s2)) {
            System.out.println("Both students are equal");
        } else {
            System.out.println("Students are not equal");
        }
    }
}
