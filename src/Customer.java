import java.time.LocalDate;

public class Customer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private LocalDate dateOfBirth;
    private String nationalId; // SSN or National ID
    private LocalDate dateCreated;
    
    // Constructor for new customers (without customerId)
    public Customer(String firstName, String lastName, String email, String phoneNumber, 
                   String address, String city, String state, String zipCode, 
                   LocalDate dateOfBirth, String nationalId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.dateOfBirth = dateOfBirth;
        this.nationalId = nationalId;
        this.dateCreated = LocalDate.now();
    }
    
    // Constructor for existing customers (with customerId)
    public Customer(int customerId, String firstName, String lastName, String email, 
                   String phoneNumber, String address, String city, String state, 
                   String zipCode, LocalDate dateOfBirth, String nationalId, LocalDate dateCreated) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.dateOfBirth = dateOfBirth;
        this.nationalId = nationalId;
        this.dateCreated = dateCreated;
    }
    
    // Getters
    public int getCustomerId() {
        return customerId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getCity() {
        return city;
    }
    
    public String getState() {
        return state;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public String getNationalId() {
        return nationalId;
    }
    
    public LocalDate getDateCreated() {
        return dateCreated;
    }
    
    // Setters
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }
    
    public void setDateCreated(LocalDate dateCreated) {
        this.dateCreated = dateCreated;
    }
    
    // Get formatted address
    public String getFormattedAddress() {
        return address + ", " + city + ", " + state + " " + zipCode;
    }
    
    @Override
    public String toString() {
        return "Customer ID: " + customerId + " | " + getFullName() + " | " + email + " | " + phoneNumber;
    }
    
    // Validation method
    public boolean isValid() {
        return firstName != null && !firstName.trim().isEmpty() &&
               lastName != null && !lastName.trim().isEmpty() &&
               email != null && email.contains("@") &&
               phoneNumber != null && !phoneNumber.trim().isEmpty() &&
               address != null && !address.trim().isEmpty() &&
               city != null && !city.trim().isEmpty() &&
               state != null && !state.trim().isEmpty() &&
               zipCode != null && !zipCode.trim().isEmpty() &&
               dateOfBirth != null &&
               nationalId != null && !nationalId.trim().isEmpty();
    }
}
