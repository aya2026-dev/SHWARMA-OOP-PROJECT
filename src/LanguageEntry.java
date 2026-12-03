/**
 * LanguageEntry is the abstract superclass of everything the students log
 * in the system (words, phrases, sentences, signs and dictionary items).
 * It stores the data common to all entries and forces every subclass
 * to provide its own displayDetails() (polymorphism).
 */
public abstract class LanguageEntry {

    // Private attributes (encapsulation)
    private int entryId;
    private String malayText;
    private String translation;
    private String category;

    /** Creates a language entry with its common data. */
    public LanguageEntry(int entryId, String malayText, String translation, String category) {
        this.entryId = entryId;
        this.malayText = malayText;
        this.translation = translation;
        this.category = category;
    }

    // Getters and setters
    public int getEntryId() { return entryId; }
    public void setEntryId(int entryId) { this.entryId = entryId; }

    public String getMalayText() { return malayText; }
    public void setMalayText(String malayText) { this.malayText = malayText; }

    public String getTranslation() { return translation; }
    public void setTranslation(String translation) { this.translation = translation; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    /** Each subclass prints its own details in its own way. */
    public abstract void displayDetails();

    /** Returns the type name that is written at the start of each line in the text file. */
    public abstract String getType();

    /**
     * Returns the data of this entry as one line for the text file,
     * for example: Word|1|Terima kasih|Thank you|Greeting|phrase
     * Subclasses add their own extra field to the end of this line.
     */
    public String toFileString() {
        return getType() + "|" + entryId + "|" + malayText + "|" + translation + "|" + category;
    }
}
