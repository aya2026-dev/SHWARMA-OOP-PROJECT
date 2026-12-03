/*
=========================================================
INTERNATIONAL STUDENT
---------------------------------------------------------
Subclass of Student
=========================================================
*/
class InternationalStudent extends Student {

    // ----- Attributes -----
    private String homeCountry;         // country the student comes from
    private String nativeLanguage;      // student's first language
    private String culturalBackground;  // description of the student's culture

    // ----- Constructor -----
    /**
     * Inherited Student fields get default values because the diagram's
     * constructor only receives InternationalStudent fields.
     */
    public InternationalStudent(String homeCountry, String nativeLanguage,
                                String culturalBackground) {
        super(0, "", "", homeCountry, "");
        this.homeCountry = homeCountry;
        this.nativeLanguage = nativeLanguage;
        this.culturalBackground = culturalBackground;
    }

    // ----- Methods -----

    /** Shares a post about the student's own culture. */
    public Post shareCulture(String culturePost) {
        return new Post(culturePost);
    }

    /**
     * Looks up the meaning of a Malay word.
     * Dictionary data is not in the diagram, so a placeholder is returned.
     */
    public String searchMalayMeaning(String word) {
        return "Meaning of '" + word + "' not available.";
    }

    /**
     * Looks up the meaning of a local slang term.
     * Dictionary data is not in the diagram, so a placeholder is returned.
     */
    public String viewLocalSlang(String term) {
        return "Slang meaning of '" + term + "' not available.";
    }

    // ----- Encapsulation -----
    /**
     * @return the homeCountry
     */
    public String getHomeCountry() {
        return homeCountry;
    }

    /**
     * @param homeCountry the homeCountry to set
     */
    public void setHomeCountry(String homeCountry) {
        this.homeCountry = homeCountry;
    }

    /**
     * @return the nativeLanguage
     */
    public String getNativeLanguage() {
        return nativeLanguage;
    }

    /**
     * @param nativeLanguage the nativeLanguage to set
     */
    public void setNativeLanguage(String nativeLanguage) {
        this.nativeLanguage = nativeLanguage;
    }

    /**
     * @return the culturalBackground
     */
    public String getCulturalBackground() {
        return culturalBackground;
    }

    /**
     * @param culturalBackground the culturalBackground to set
     */
    public void setCulturalBackground(String culturalBackground) {
        this.culturalBackground = culturalBackground;
    }
}
