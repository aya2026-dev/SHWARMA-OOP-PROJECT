package project;

/*
=========================================================
LOCAL STUDENT
---------------------------------------------------------
Subclass of Student
=========================================================
*/
class LocalStudent extends Student {

    private String culturalExpertise;
    private int contributedTermsCount;
    private double contributionRating;

    public LocalStudent(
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
            String culturalExpertise,
            int contributedTermsCount,
            double contributionRating) {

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

        this.culturalExpertise = culturalExpertise;
        this.contributedTermsCount = contributedTermsCount;
        this.contributionRating = contributionRating;
    }

    public Post shareLocalCulture(String content) {
        return new Post(content);
    }

    public boolean contributeDictionaryEntry(
            String term,
            String meaning) {

        return true;
    }

    public String explainSlang(String term) {
        return "Explanation for: " + term;
    }
}