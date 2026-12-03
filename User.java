package project;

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

    private int userID;
    private String username;
    private String password;
    private String email;
    private boolean accountStatus;
    private int registrationDate;
    private int lastLoginDate;

    public User(
            int userID,
            String username,
            String password,
            String email,
            boolean accountStatus,
            int registrationDate,
            int lastLoginDate) {

        this.userID = userID;
        this.username = username;
        this.password = password;
        this.email = email;
        this.accountStatus = accountStatus;
        this.registrationDate = registrationDate;
        this.lastLoginDate = lastLoginDate;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)&& this.password.equals(password);
    }

    public void logout() {
        System.out.println("User logged out.");
    }

    public boolean updatePassword(
            String oldPassword,
            String newPassword) {

        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            return true;
        }

        return false;
    }

    public void viewDashboard() {
        System.out.println("Displaying dashboard...");
    }
}
