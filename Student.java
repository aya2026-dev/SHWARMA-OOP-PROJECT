package project;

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

    private int matricNumber;
    private String fullName;
    private String bio;
    private String country;
    private String profilePicture;

    public Student(
            int userID,
            String username,
            String password,
            String email,
            boolean accountStatus,
            int registrationDate,
            int lastLoginDate,
            int matricNumber,
            String fullName,
            String bio,
            String country,
            String profilePicture) {

        super(
                userID,
                username,
                password,
                email,
                accountStatus,
                registrationDate,
                lastLoginDate);

        this.matricNumber = matricNumber;
        this.fullName = fullName;
        this.bio = bio;
        this.country = country;
        this.profilePicture = profilePicture;
    }

    public void editProfile(
            String bio,
            String country,
            String profilePicture) {

        this.bio = bio;
        this.country = country;
        this.profilePicture = profilePicture;
    }

    public Post createPost(String content) {
        return new Post(content);
    }

    public List<Post> viewPosts() {
        return new ArrayList<>();
    }

    public boolean joinChat(int chatID) {
        return true;
    }

    public Message sendMessage(
            int chatID,
            String messageText) {

        return new Message(messageText);
    }

    public void viewDictionary() {
        System.out.println("Opening dictionary...");
    }

    public String useTranslator(String word) {
        return "Translated: " + word;
    }
}