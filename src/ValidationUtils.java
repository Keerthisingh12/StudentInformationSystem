// Contains validation methods for input checking

class ValidationUtils {

    public static boolean isValidAge(int age) {
        return age > 0;
    }
    //no letters only numbers 
    public static boolean isValidGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

    // Allows only letters and spaces no numbers 
    public static boolean isValidName(String name) {
        return name != null && name.trim().matches("[a-zA-Z ]+");
    }

    // Contact must be 10 digits
    public static boolean isValidContact(String contact) {
        return contact.matches("\\d{10}");
    }
}
