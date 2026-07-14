import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add  Student
    public void addStudent(Student student) {

        students.add(student);
        System.out.println("\n✅ Student Added Successfully!");
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Records Found!");
            return;
        }

        System.out.println("\n================== STUDENT LIST ==================");

        System.out.printf("%-10s %-20s %-8s %-10s %-15s\n",
                "ID", "Name", "Age", "Grade", "Contact");

        System.out.println("---------------------------------------------------------------");

        for (Student student : students) {

            System.out.printf("%-10s %-20s %-8d %-10.2f %-15s\n",
                    student.getStudentId(),
                    student.getName(),
                    student.getAge(),
                    student.getGrade(),
                    student.getContact());
        }

        System.out.println("---------------------------------------------------------------");
    }
    // Search Student
    public void searchStudent(String keyword) {

        boolean found = false;

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(keyword)
                    || student.getName().equalsIgnoreCase(keyword)) {

                student.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    // Update Student
    public void updateStudent(String id, String name, int age, double grade, String contact) {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(id)) {

                student.setName(name);
                student.setAge(age);
                student.setGrade(grade);
                student.setContact(contact);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student ID Not Found!");
    }

}