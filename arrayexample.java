import java.util.Scanner;

class Student {
    String s_name;
    int s_rollNo;
    int s_class;
    double s_marks;
}

public class ArrayExample {

    public static void main(String[] args) {

        // Primitive and non-primitive examples
        int a2 = 10;
        int[] a1 = {56, 78, 45, 34};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int size = sc.nextInt();

        int[] students = new int[size];

        // Safely assigning values to array
        for (int i = 0; i < students.length; i++) {
            students[i] = i + 101;
        }

        System.out.println("Array Length: " + students.length);

        System.out.println("Student at index 2 (if exists):");
        if (students.length > 2) {
            System.out.println(students[2]);
        } else {
            System.out.println("Index 2 not available");
        }

        // Enhanced for loop
        for (int stud : students) {
            System.out.println("Student Data: " + stud);
        }

        // Multidimensional array
        int[][] studentarray = new int[4][2];
        studentarray[0][0] = 101; studentarray[0][1] = 12;
        studentarray[1][0] = 102; studentarray[1][1] = 12;
        studentarray[2][0] = 103; studentarray[2][1] = 12;
        studentarray[3][0] = 104; studentarray[3][1] = 12;

        // Jagged array
        int[][] marks = {
            {23, 45},
            {45, 56, 67},
            {34, 56, 34, 56}
        };

        sc.close();
    }
}
