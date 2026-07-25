 import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + marks;
    }
}
class IdComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.id - s2.id;
    }
}
class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}
class MarksComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.marks - s2.marks;
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(103, "Goutham", 85));
        students.add(new Student(101, "Prabha", 90));
        students.add(new Student(102, "Carlos", 80));

        Collections.sort(students, new IdComparator());
        System.out.println("Sorted by ID:");
        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students, new MarksComparator());
        System.out.println("\nSorted by Marks:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}