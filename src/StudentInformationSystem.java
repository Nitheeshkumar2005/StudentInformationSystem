import java.util.Scanner;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n========== STUDENT INFORMATION SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    while (!ValidationUtils.validateAge(age)) {
                        System.out.print("Invalid Age! Enter Again: ");
                        age = scanner.nextInt();
                    }

                    System.out.print("Enter Grade: ");
                    double grade = scanner.nextDouble();

                    while (!ValidationUtils.validateGrade(grade)) {
                        System.out.print("Invalid Grade! Enter Again: ");
                        grade = scanner.nextDouble();
                    }

                    scanner.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = scanner.nextLine();

                    Student student = new Student(id, name, age, grade, contact);

                    manager.addStudent(student);

                    break;

                case 2:

                    manager.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID or Name: ");
                    String keyword = scanner.nextLine();

                    manager.searchStudent(keyword);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    String updateId = scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = scanner.nextInt();

                    while (!ValidationUtils.validateAge(newAge)) {
                        System.out.print("Invalid Age! Enter Again: ");
                        newAge = scanner.nextInt();
                    }

                    System.out.print("Enter New Grade: ");
                    double newGrade = scanner.nextDouble();

                    while (!ValidationUtils.validateGrade(newGrade)) {
                        System.out.print("Invalid Grade! Enter Again: ");
                        newGrade = scanner.nextDouble();
                    }

                    scanner.nextLine();

                    System.out.print("Enter New Contact: ");
                    String newContact = scanner.nextLine();

                    manager.updateStudent(updateId, newName, newAge, newGrade, newContact);

                    break;

                case 5:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        scanner.close();
    }
}