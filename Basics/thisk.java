public class thisk {
    public static void main(String[] args) {
        Stnd s1 = new Stnd();
        Stnd s2 = new Stnd("Abhishek");
        Stnd s3 = new Stnd("Aniket", 21);
        Stnd s4 = new Stnd("Rohan", 22, 101);
        Stnd s5 = new Stnd("Aditya", 28, 102, "IITG");

        System.out.println(s1.name);
        System.out.println(s2.age);
        System.out.println(s3.name);
        System.out.println(s4.rollNum);
        System.out.println(s5.college);
    }

}

class Stnd {
    String name;
    int age;
    int rollNum;
    String college;

    Stnd() {
        this("Unknown");
    }

    Stnd(String name) {
        this(name, 0);
    }

    Stnd(String name, int age) {
        this(name, age, 0);
    }

    Stnd(String name, int age, int rollNum) {
        this(name, age, rollNum, "LNCTS");
    }

    Stnd(String name, int age, int rollNum, String college) {
        this.name = name;
        this.age = age;
        this.rollNum = rollNum;
        this.college = college;
    }

    void markAttendence() {
        System.out.println("Attendemce marked by student " + name);
    };
}
