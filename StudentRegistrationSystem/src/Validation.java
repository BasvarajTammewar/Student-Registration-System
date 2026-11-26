import java.awt.Component;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

/**
 * Validation.java
 * Utility class providing validation methods for the Student Registration System.
 * Ensures data integrity across registration input fields and displays informative
 * error dialogs using standard JOptionPane.
 */
public class Validation {

    // Regex pattern for standard email addresses
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"
    );

    // Regex pattern for 10-digit mobile number
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[0-9]{10}$");

    // Regex pattern for YYYY-MM-DD date format
    private static final Pattern DOB_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    /**
     * Private constructor to prevent instantiation (Utility class).
     */
    private Validation() {}

    /**
     * Checks if a string is null or empty.
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Validates that an email string adheres to standard email formatting.
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates that a mobile number contains exactly 10 numeric digits.
     */
    public static boolean isValidMobile(String mobile) {
        if (isEmpty(mobile)) {
            return false;
        }
        return MOBILE_PATTERN.matcher(mobile.trim()).matches();
    }

    /**
     * Validates Date of Birth format (YYYY-MM-DD) and reasonable range.
     */
    public static boolean isValidDOB(String dob) {
        if (isEmpty(dob)) {
            return false;
        }
        String trimmed = dob.trim();
        if (!DOB_PATTERN.matcher(trimmed).matches()) {
            return false;
        }

        try {
            String[] parts = trimmed.split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);

            if (year < 1970 || year > 2026) return false;
            if (month < 1 || month > 12) return false;
            if (day < 1 || day > 31) return false;

            // Simple days in month check
            if ((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
                return false;
            }
            if (month == 2) {
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                if (isLeap && day > 29) return false;
                if (!isLeap && day > 28) return false;
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Performs comprehensive validation of the student registration form inputs.
     * Displays a friendly JOptionPane warning dialog if any validation fails.
     *
     * @param parentComponent Parent UI component for positioning JOptionPane dialog.
     * @param rollNumber Roll Number input.
     * @param fullName Full Name input.
     * @param email Email input.
     * @param mobile Mobile number input.
     * @param gender Selected gender string.
     * @param department Selected department string.
     * @param academicYear Selected academic year string.
     * @param dob Date of birth input.
     * @param address Address input.
     * @param studentManager Reference to StudentManager for duplicate roll checks.
     * @return true if all fields are valid, false otherwise.
     */
    public static boolean validateStudentForm(Component parentComponent,
                                              String rollNumber,
                                              String fullName,
                                              String email,
                                              String mobile,
                                              String gender,
                                              String department,
                                              String academicYear,
                                              String dob,
                                              String address,
                                              StudentManager studentManager) {

        // 1. Roll Number check
        if (isEmpty(rollNumber)) {
            showError(parentComponent, "Roll Number is required. Please enter a valid roll number.");
            return false;
        }
        if (studentManager != null && studentManager.isRollNumberExists(rollNumber)) {
            showError(parentComponent, "A student with Roll Number '" + rollNumber.trim() + "' is already registered!\nRoll number must be unique.");
            return false;
        }

        // 2. Full Name check
        if (isEmpty(fullName)) {
            showError(parentComponent, "Full Name is required. Please enter the student's name.");
            return false;
        }
        if (fullName.trim().length() < 3) {
            showError(parentComponent, "Full Name must be at least 3 characters long.");
            return false;
        }

        // 3. Email check
        if (isEmpty(email)) {
            showError(parentComponent, "Email Address is required.");
            return false;
        }
        if (!isValidEmail(email)) {
            showError(parentComponent, "Please enter a valid email address (e.g., student@college.edu).");
            return false;
        }

        // 4. Mobile number check
        if (isEmpty(mobile)) {
            showError(parentComponent, "Mobile Number is required.");
            return false;
        }
        if (!isValidMobile(mobile)) {
            showError(parentComponent, "Mobile number must contain exactly 10 digits without spaces or special characters.");
            return false;
        }

        // 5. Gender check
        if (isEmpty(gender)) {
            showError(parentComponent, "Please select a gender (Male, Female, or Other).");
            return false;
        }

        // 6. Department check
        if (isEmpty(department) || department.equalsIgnoreCase("-- Select Department --")) {
            showError(parentComponent, "Please select an academic Department.");
            return false;
        }

        // 7. Academic Year check
        if (isEmpty(academicYear) || academicYear.equalsIgnoreCase("-- Select Academic Year --")) {
            showError(parentComponent, "Please select an Academic Year.");
            return false;
        }

        // 8. Date of Birth check
        if (isEmpty(dob)) {
            showError(parentComponent, "Date of Birth is required.");
            return false;
        }
        if (!isValidDOB(dob)) {
            showError(parentComponent, "Please enter a valid Date of Birth in YYYY-MM-DD format (e.g., 2004-08-15).");
            return false;
        }

        // 9. Address check
        if (isEmpty(address)) {
            showError(parentComponent, "Address is required. Please provide the residential address.");
            return false;
        }

        return true;
    }

    /**
     * Helper to show standardized error dialog.
     */
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                message,
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );
    }

    /**
     * Helper to show standardized success dialog.
     */
    public static void showSuccess(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
