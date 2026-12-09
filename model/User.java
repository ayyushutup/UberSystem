package model;

public class User {
    private final String userId;
    private String name;
    private String emailId;
    private String phoneNumber;
    private final String passwordHash;

    public User(String userId, String name, String emailId, String phoneNumber, String passwordHash ) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("User Id cannot be null or blank!");            
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password cannot be null or blank!");            
        }

        this.userId = userId;
        setName(name);
        setEmailId(emailId);
        setPhoneNumber(phoneNumber);
        this.passwordHash = passwordHash;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmailId() { return emailId; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPasswordHash() { return passwordHash; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank!");            
        }
        
        this.name = name;

    }

    public void setEmailId(String emailId) {
        if (emailId == null || emailId.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank!");            
        }

        this.emailId = emailId;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone Number cannot be null or blank!");            
        }

        this.phoneNumber = phoneNumber;
    }
    
}