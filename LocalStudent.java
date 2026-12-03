/*
=========================================================
LOCAL STUDENT
---------------------------------------------------------
Subclass of Student
=========================================================
*/
class LocalStudent extends Student {

    // ----- Attributes -----
    private String culturalExpertise;    // area of local culture the student knows well
    private int contributedTermsCount;   // number of dictionary terms contributed
    private double contributionRating;   // rating of the student's contributions

    // ----- Constructor -----
    /**
     * Inherited Student fields get default values because the diagram's
     * constructor only receives LocalStudent fields.
     */
    public LocalStudent(String culturalExpertise, int contributedTermsCount,
                        double contributionRating) {
        super(0, "", "", "", "");
        this.culturalExpertise = culturalExpertise;
        this.contributedTermsCount = contributedTermsCount;
        this.contributionRating = contributionRating;
    }

    // ----- Methods -----

    /** Shares a post about local culture. */
    public Post shareLocalCulture(String content) {
        return new Post(content);
    }

    /**
     * Adds a term and its meaning to the dictionary.
     * @return true if the entry was accepted (term and meaning not empty);
     *         the contributed-terms counter is increased on success.
     */
    public boolean contributeDictionaryEntry(String term, String meaning) {
        if (term == null || term.isEmpty() || meaning == null || meaning.isEmpty()) {
            return false;
        }
        setContributedTermsCount(getContributedTermsCount() + 1);
        return true;
    }

    /**
     * Explains a slang term to other students.
     * Slang data is not in the diagram, so a placeholder is returned.
     */
    public String explainSlang(String term) {
        return "Explanation of '" + term + "' not available.";
    }

    // ----- Encapsulation -----
    /**
     * @return the culturalExpertise
     */
    public String getCulturalExpertise() {
        return culturalExpertise;
    }

    /**
     * @param culturalExpertise the culturalExpertise to set
     */
    public void setCulturalExpertise(String culturalExpertise) {
        this.culturalExpertise = culturalExpertise;
    }

    /**
     * @return the contributedTermsCount
     */
    public int getContributedTermsCount() {
        return contributedTermsCount;
    }

    /**
     * @param contributedTermsCount the contributedTermsCount to set
     */
    public void setContributedTermsCount(int contributedTermsCount) {
        this.contributedTermsCount = contributedTermsCount;
    }

    /**
     * @return the contributionRating
     */
    public double getContributionRating() {
        return contributionRating;
    }

    /**
     * @param contributionRating the contributionRating to set
     */
    public void setContributionRating(double contributionRating) {
        this.contributionRating = contributionRating;
    }
}
