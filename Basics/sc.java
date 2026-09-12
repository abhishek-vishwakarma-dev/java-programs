public class sc {
    public static void main(String[] args) {
        Stndt s1 = new Stndt();

        s1.name = "Abhishek";
        s1.age = 20;
        s1.rollNumber = 240;
        s1.college = "LNCTS";
        s1.markAttendence();
        s1.print();

    }

}

class Stndt {
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendence() {
        System.out.println("Attendence marked by " + name);
    }

    void print() {
        System.out.println(name + " ," + age + " , " + rollNumber + " , " + college);
    }
}