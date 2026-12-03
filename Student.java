import java.util.ArrayList;
import java.util.List;

/*
=========================================================
STUDENT
---------------------------------------------------------
Inherits from User
Parent Class for:
- InternationalStudent
- LocalStudent
=========================================================
*/
class Student extends User {

    // ----- Attributes -----
    private int matricNumber;         // student matriculation number
    private String fullName;          // student's full name
    private String bio;               // short profile biography
    private String country;           // student's country
    private String profilePicture;    // profile picture (String, as in the attribute list)

    // ----- Constructor -----
    /**
     * The diagram's constructor only receives Student fields, so inherited
     * User fields get default values. matricNumber is reused as userID.
     * NOTE: the diagram lists profilePicture as boolean in this constructor
     * but as String in the attribute list and editProfile; String is used
     * everywhere here so the code stays type-consistent.
     */
    public Student(int matricNumber, String fullName, String bio,
                   String country, String profilePicture) {
        super(matricNumber, fullName, "", "", true, 0, 0);
        this.matricNumber = matricNumber;
        this.fullName = fullName;
        this.bio = bio;
        this.country = country;
        this.profilePicture = profilePicture;
    }

    // ----- Methods -----

    /** Updates the editable parts of the student's profile. */
    public void editProfile(String bio, String country, String profilePicture) {
        this.setBio(bio);
        this.setCountry(country);
        this.setProfilePicture(profilePicture);
    }

    /** Creates a new post with the given content. */
    public Post createPost(String content) {
        return new Post(content);
    }

    /**
     * Returns the posts visible to the student.
     * Post storage is not in the diagram, so an empty list is returned.
     */
    public List<Post> viewPosts() {
        return new ArrayList<>();
    }

    /**
     * Joins a chat.
     * @return true if the chat ID is valid and the student joined.
     */
    public boolean joinChat(int chatID) {
        return chatID > 0; // placeholder: no Chat class in the diagram
    }

    /** Sends a message to the given chat and returns the created Message. */
    public Message sendMessage(int chatID, String messageText) {
        return new Message(chatID, messageText);
    }

    /** Opens the shared dictionary of local terms. */
    public void viewDictionary() {
        System.out.println(getFullName() + " is viewing the dictionary.");
    }

    /**
     * Translates a word.
     * Translation logic is not in the diagram, so the word is returned as-is.
     */
    public String useTranslator(String word) {
        return word;
    }

    // ----- Encapsulation -----
    /**
     * @return the matricNumber
     */
    public int getMatricNumber() {
        return matricNumber;
    }

    /**
     * @param matricNumber the matricNumber to set
     */
    public void setMatricNumber(int matricNumber) {
        this.matricNumber = matricNumber;
    }

    /**
     * @return the fullName
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * @param fullName the fullName to set
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * @return the bio
     */
    public String getBio() {
        return bio;
    }

    /**
     * @param bio the bio to set
     */
    public void setBio(String bio) {
        this.bio = bio;
    }

    /**
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * @param country the country to set
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * @return the profilePicture
     */
    public String getProfilePicture() {
        return profilePicture;
    }

    /**
     * @param profilePicture the profilePicture to set
     */
    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }
}
