import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        int[] ids = new int[5];
        int[][] marks = new int[5][3]; // 3 subjects per student

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter details for student " + (i + 1));
            System.out.print("ID: ");
            ids[i] = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            names[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.print("Marks for subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n--- Student Records ---");
        for (int i = 0; i < 5; i++) {
            int total = 0;
            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }
            double average = total / 3.0;

            System.out.println("ID: " + ids[i] + ", Name: " + names[i]
                    + ", Total: " + total + ", Average: " + average);
        }

        sc.close();
    }
}
