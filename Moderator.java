/*
=========================================================
MODERATOR
---------------------------------------------------------
Subclass of User
=========================================================
*/

class Moderator extends User {

    // ----- Attributes -----
    private int moderatorID;          // moderator identifier (as in the diagram)
    private String assignedSection;   // section of the platform this moderator oversees
    private int moderationLevel;      // authority level of the moderator

    // ----- Constructor -----
    /**
     * The diagram's constructor only receives Moderator fields, so inherited
     * User fields get default values. moderatorID is reused as userID.
     */
    public Moderator(int moderatorID, String assignedSection, int moderationLevel) {
        super(moderatorID, "", "", "", true, 0, 0);
        this.moderatorID = moderatorID;
        this.assignedSection = assignedSection;
        this.moderationLevel = moderationLevel;
    }

    // ----- Methods -----

    /**
     * Reviews a post for rule violations.
     * @return true if the post ID is valid and the review was performed.
     */
    public boolean reviewPost(int postID) {
        return postID > 0; // placeholder: no Post storage in the diagram
    }

    /**
     * Removes a post from the platform.
     * @return true if the post ID is valid and the post was removed.
     */
    public boolean removePost(int postID) {
        return postID > 0; // placeholder: no Post storage in the diagram
    }

    /**
     * Reviews a chat message for rule violations.
     * @return true if the message ID is valid and the review was performed.
     */
    public boolean reviewMessage(int messageID) {
        return messageID > 0; // placeholder: no Message storage in the diagram
    }

    /**
     * Removes a chat message.
     * @return true if the message ID is valid and the message was removed.
     */
    public boolean removeMessage(int messageID) {
        return messageID > 0; // placeholder: no Message storage in the diagram
    }

    /**
     * Suspends a user account.
     * @return true if the user ID is valid and the account was suspended.
     */
    public boolean suspendUser(int userID) {
        return userID > 0; // placeholder: no User registry in the diagram
    }

    /**
     * Restores a previously suspended user account.
     * @return true if the user ID is valid and the account was restored.
     */
    public boolean restoreUser(int userID) {
        return userID > 0; // placeholder: no User registry in the diagram
    }
    
    // ----- Encapsulation -----
    /**
     * @return the moderatorID
     */
    public int getModeratorID() {
        return moderatorID;
    }

    /**
     * @param moderatorID the moderatorID to set
     */
    public void setModeratorID(int moderatorID) {
        this.moderatorID = moderatorID;
    }

    /**
     * @return the assignedSection
     */
    public String getAssignedSection() {
        return assignedSection;
    }

    /**
     * @param assignedSection the assignedSection to set
     */
    public void setAssignedSection(String assignedSection) {
        this.assignedSection = assignedSection;
    }

    /**
     * @return the moderationLevel
     */
    public int getModerationLevel() {
        return moderationLevel;
    }

    /**
     * @param moderationLevel the moderationLevel to set
     */
    public void setModerationLevel(int moderationLevel) {
        this.moderationLevel = moderationLevel;
    }
}
