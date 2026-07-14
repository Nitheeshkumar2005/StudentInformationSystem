public class ValidationUtils {

    // Validate Age
    public static boolean validateAge(int age) {
        return age > 0;
    }

    // Validate Grade
    public static boolean validateGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

}