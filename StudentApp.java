import java.util.ArrayList;

public class StudentApp {

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        // Add 10 students
        students.add(new Student(3, "Zoe", "Wilmington, NC"));
        students.add(new Student(1, "Ryan", "Raleigh, NC"));
        students.add(new Student(10, "Amanda", "Asheville, NC"));
        students.add(new Student(8, "Lloyd", "Charlotte, NC"));
        students.add(new Student(4, "Gabriel", "Greensboro, NC"));
        students.add(new Student(2, "Samantha", "Durham, NC"));
        students.add(new Student(9, "Olivia", "Fayetteville, NC"));
        students.add(new Student(7, "Ethan", "Cary, NC"));
        students.add(new Student(6, "Mia", "Chapel Hill, NC"));
        students.add(new Student(5, "Noah", "Jacksonville, NC"));

        System.out.println("Original list:");
        for (Student s : students)
            System.out.println(s);

        System.out.println("\nSorted by name:");
        SelectionSort.sort(students, new NameComparator());
        for (Student s : students)
            System.out.println(s);

        System.out.println("\nSorted by roll number:");
        SelectionSort.sort(students, new RollNoComparator());
        for (Student s : students)
            System.out.println(s);
    }
}