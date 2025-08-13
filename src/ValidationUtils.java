import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class ValidationUtils {
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"
    );
    
    // Phone number pattern (basic US format)
    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^(\\+1-)?\\(?[0-9]{3}\\)?-?[0-9]{3}-?[0-9]{4}$"
    );
    
    // ZIP code pattern (US format)
    private static final Pattern ZIP_PATTERN = Pattern.compile(
        "^[0-9]{5}(-[0-9]{4})?$"
    );
    
    // National ID pattern (basic format)
    private static final Pattern NATIONAL_ID_PATTERN = Pattern.compile(
        "^[A-Z]{3}[0-9]{9}$"
    );
    
    /**
     * Validates email format
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Validates phone number format
     */
    public static boolean isValidPhoneNumber(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
    
    /**
     * Validates ZIP code format
     */
    public static boolean isValidZipCode(String zipCode) {
        return zipCode != null && ZIP_PATTERN.matcher(zipCode).matches();
    }
    
    /**
     * Validates national ID format
     */
    public static boolean isValidNationalId(String nationalId) {
        return nationalId != null && NATIONAL_ID_PATTERN.matcher(nationalId).matches();
    }
    
    /**
     * Validates date string and returns LocalDate
     */
    public static LocalDate parseDate(String dateString) throws DateTimeParseException {
        if (dateString == null || dateString.trim().isEmpty()) {
            throw new DateTimeParseException("Date string is empty", dateString, 0);
        }
        return LocalDate.parse(dateString.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
    }
    
    /**
     * Validates that a string is not null or empty
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Validates that a double value is positive
     */
    public static boolean isPositiveAmount(double amount) {
        return amount > 0;
    }
    
    /**
     * Validates that a double value is non-negative
     */
    public static boolean isNonNegativeAmount(double amount) {
        return amount >= 0;
    }
    
    /**
     * Validates age (must be at least 18 years old)
     */
    public static boolean isValidAge(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            return false;
        }
        return LocalDate.now().minusYears(18).isAfter(dateOfBirth) || 
               LocalDate.now().minusYears(18).isEqual(dateOfBirth);
    }
    
    /**
     * Formats phone number to standard format
     */
    public static String formatPhoneNumber(String phone) {
        if (phone == null) return null;
        
        // Remove all non-digit characters
        String digitsOnly = phone.replaceAll("[^0-9]", "");
        
        // Format as +1-XXX-XXX-XXXX
        if (digitsOnly.length() == 10) {
            return "+1-" + digitsOnly.substring(0, 3) + "-" + 
                   digitsOnly.substring(3, 6) + "-" + digitsOnly.substring(6);
        } else if (digitsOnly.length() == 11 && digitsOnly.startsWith("1")) {
            return "+1-" + digitsOnly.substring(1, 4) + "-" + 
                   digitsOnly.substring(4, 7) + "-" + digitsOnly.substring(7);
        }
        
        return phone; // Return original if can't format
    }
    
    /**
     * Validates and provides error message for customer data
     */
    public static String validateCustomerData(String firstName, String lastName, String email, 
                                            String phoneNumber, String address, String city, 
                                            String state, String zipCode, String dobString, 
                                            String nationalId) {
        
        if (!isNotEmpty(firstName)) {
            return "First name is required.";
        }
        
        if (!isNotEmpty(lastName)) {
            return "Last name is required.";
        }
        
        if (!isValidEmail(email)) {
            return "Please enter a valid email address.";
        }
        
        if (!isValidPhoneNumber(phoneNumber)) {
            return "Please enter a valid phone number (e.g., 555-123-4567).";
        }
        
        if (!isNotEmpty(address)) {
            return "Address is required.";
        }
        
        if (!isNotEmpty(city)) {
            return "City is required.";
        }
        
        if (!isNotEmpty(state)) {
            return "State is required.";
        }
        
        if (!isValidZipCode(zipCode)) {
            return "Please enter a valid ZIP code (e.g., 12345 or 12345-6789).";
        }
        
        if (!isValidNationalId(nationalId)) {
            return "Please enter a valid National ID (format: ABC123456789).";
        }
        
        try {
            LocalDate dob = parseDate(dobString);
            if (!isValidAge(dob)) {
                return "Customer must be at least 18 years old.";
            }
        } catch (DateTimeParseException e) {
            return "Please enter a valid date of birth (format: YYYY-MM-DD).";
        }
        
        return null; // No validation errors
    }
    
    /**
     * Validates account data
     */
    public static String validateAccountData(String accountType, double initialDeposit) {
        if (!isNotEmpty(accountType)) {
            return "Account type is required.";
        }
        
        if (!isNonNegativeAmount(initialDeposit)) {
            return "Initial deposit must be a non-negative amount.";
        }
        
        return null; // No validation errors
    }
    
    /**
     * Validates transaction data
     */
    public static String validateTransactionData(String accountNumber, double amount) {
        if (!isNotEmpty(accountNumber)) {
            return "Account number is required.";
        }
        
        if (!isPositiveAmount(amount)) {
            return "Transaction amount must be positive.";
        }
        
        return null; // No validation errors
    }
}
