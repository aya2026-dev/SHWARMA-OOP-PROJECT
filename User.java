/*
=========================================================
USER (PARENT CLASS)
---------------------------------------------------------
Superclass for:
- Student
- Moderator
=========================================================
*/
class User {

    // ----- Attributes (all private, per the diagram) -----
    private int userID;               // unique identifier of the account
    private String username;          // login name
    private String password;          // login password
    private String email;             // contact email
    private boolean accountStatus;    // true = active, false = suspended/inactive
    private int registrationDate;     // registration date 
    private int lastLoginDate;        // last login date 

    // ----- Constructor -----
    /**
     * Creates a user with every attribute defined in the diagram.
     */
    public User(int userID, String username, String password, String email,
                boolean accountStatus, int registrationDate, int lastLoginDate) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.email = email;
        this.accountStatus = accountStatus;
        this.registrationDate = registrationDate;
        this.lastLoginDate = lastLoginDate;
    }

    // ----- Methods -----

    /**
     * Authenticates the user.
     * @return true if the credentials match and the account is active.
     */
    public boolean login(String username, String password) {
        boolean credentialsMatch = this.getUsername().equals(username)
                && this.getPassword().equals(password);
        return credentialsMatch && isAccountStatus();
    }

    /**
     * Ends the current session.
     * for subclasses/the application to extend.
     */
    public void logout() {
        // No session attribute exists in the diagram; nothing to clear.
    }

    /**
     * Changes the password only if the old password is correct.
     * @return true if the password was changed, false otherwise.
     */
    public boolean updatePassword(String oldPassword, String newPassword) {
        if (this.getPassword().equals(oldPassword)) {
            this.setPassword(newPassword);
            return true;
        }
        return false;
    }

    /**
     * Shows the user's dashboard.
     * Subclasses may override this to show role-specific content.
     */
    public void viewDashboard() {
        System.out.println("Dashboard for user: " + getUsername() + " (ID " + getUserID() + ")");
    }
    
    // ----- Encapsulation -----
    /**
     * @return the userID
     */
    public int getUserID() {
        return userID;
    }

    /**
     * @param userID the userID to set
     */
    public void setUserID(int userID) {
        this.userID = userID;
    }

    /**
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the accountStatus
     */
    public boolean isAccountStatus() {
        return accountStatus;
    }

    /**
     * @param accountStatus the accountStatus to set
     */
    public void setAccountStatus(boolean accountStatus) {
        this.accountStatus = accountStatus;
    }

    /**
     * @return the registrationDate
     */
    public int getRegistrationDate() {
        return registrationDate;
    }

    /**
     * @param registrationDate the registrationDate to set
     */
    public void setRegistrationDate(int registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * @return the lastLoginDate
     */
    public int getLastLoginDate() {
        return lastLoginDate;
    }

    /**
     * @param lastLoginDate the lastLoginDate to set
     */
    public void setLastLoginDate(int lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }
}

