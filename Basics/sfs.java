public class sfs {
    public static void main(String[] args) {
        Bech s1 = new Bech();
        Bech s2 = new Bech();

        s1.name = "Abhishek";
        s1.age = 20;
        s1.rollNum = 240;

        s2.name = "Aditya";
        s2.age = 28;
        s2.rollNum = 101;

        System.out.println(
                s1.name + " , " + s1.age + " , " + s1.rollNum + " , " + Bech.college + " , " + Bech.grade);
        System.out.println(
                s2.name + " , " + s2.age + " , " + s2.rollNum + " , " + Bech.college + " , " + Bech.grade);

        Random r1 = new Random(3.14);
        System.out.println(r1.PI);
    }

}

class Bech {
    String name;
    int age;
    int rollNum;
    static String college;
    static int grade;

    static {
        college = "LNCTS";
        grade = 9;
    }
}

class Random {
    final double PI;

    Random(final double PI) {
        this.PI = PI;
    }
}
