package project;

/*
=========================================================
INTERNATIONAL STUDENT
---------------------------------------------------------
Subclass of Student
=========================================================
*/
class InternationalStudent extends Student {

    private String homeCountry;
    private String nativeLanguage;
    private String culturalBackground;

    public InternationalStudent(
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
            String profilePicture,
            String homeCountry,
            String nativeLanguage,
            String culturalBackground) {

        super(
                userID,
                username,
                password,
                email,
                accountStatus,
                registrationDate,
                lastLoginDate,
                matricNumber,
                fullName,
                bio,
                country,
                profilePicture);

        this.homeCountry = homeCountry;
        this.nativeLanguage = nativeLanguage;
        this.culturalBackground = culturalBackground;
    }

    public Post shareCulture(String culturePost) {
        return new Post(culturePost);
    }

    public String searchMalayMeaning(String word) {
        return "Malay meaning for: " + word;
    }

    public String viewLocalSlang(String term) {
        return "Meaning of slang: " + term;
    }
}