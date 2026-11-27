import java.util.*;

public class Demo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Abhishek", 101, 90));
        list.add(new Student("Aditya", 102, 80));
        list.add(new Student("Aniket", 103, 70));
        list.add(new Student("Abhinav", 104, 60));

        // Comparator<Student> c1 = new SortByName();
        // Comparator<Student> c2 = new SortByRollNo();
        // Comparator<Student> c3 = new SortByMarks();

        // Collections.sort(list, new Comparator<Student>() {
        // @Override
        // public int compare(Student s1, Student s2) {
        // return s1.name.compareTo(s2.name);
        // }
        // });

        Collections.sort(list, (s1, s2) -> s1.marks - s2.marks);

        Collections.sort(list, (s1, s2) -> s1.name.compareTo(s2.name));

        Collections.sort(list, (s1, s2) -> s1.rollno - s2.rollno);

        for (Student s : list) {
            System.out.println(s.name + " " + s.rollno + " " + s.marks);
        }

    }

}

class SortByName implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

class SortByRollNo implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.rollno - s2.rollno;
    }
}

class SortByMarks implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.marks - s2.marks;
    }
}

class Student {
    String name;
    int rollno;
    int marks;

    public Student(String name, int rollno, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }
}
