public class ths {
    public static void main(String[] args) {
        Stdt s1 = new Stdt("Abhishek", 20, 240, "LNCTS");
        Stdt s2 = new Stdt();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNum);
        System.out.println(s1.college);

        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.rollNum);
        System.out.println(s2.college);
    }

}

class Stdt {
    String name;
    int age;
    int rollNum;
    String college;

    Stdt() {

    }

    Stdt(String name, int age, int rollNum, String college) {
        this.name = name;
        this.age = age;
        this.rollNum = rollNum;
        this.college = college;
    }
}
