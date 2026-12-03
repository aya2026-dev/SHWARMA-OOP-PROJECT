package project;

/*
=========================================================
MODERATOR
---------------------------------------------------------
Subclass of User
=========================================================
*/
class Moderator extends User {

    private int moderatorID;
    private String assignedSection;
    private int moderationLevel;

    public Moderator(
            int userID,
            String username,
            String password,
            String email,
            boolean accountStatus,
            int registrationDate,
            int lastLoginDate,
            int moderatorID,
            String assignedSection,
            int moderationLevel) {

        super(
                userID,
                username,
                password,
                email,
                accountStatus,
                registrationDate,
                lastLoginDate);

        this.moderatorID = moderatorID;
        this.assignedSection = assignedSection;
        this.moderationLevel = moderationLevel;
    }

    public boolean reviewPost(int postID) {
        return true;
    }

    public boolean removePost(int postID) {
        return true;
    }

    public boolean reviewMessage(int messageID) {
        return true;
    }

    public boolean removeMessage(int messageID) {
        return true;
    }

    public boolean suspendUser(int userID) {
        return true;
    }

    public boolean restoreUser(int userID) {
        return true;
    }
}