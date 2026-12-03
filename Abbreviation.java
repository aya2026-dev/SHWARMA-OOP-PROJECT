/** A shortened form of a word or phrase and its full form. */
public class Abbreviation extends DictionaryItem {

    private String fullForm; // the complete words, for example: Universiti Islam Antarabangsa

    public Abbreviation(int entryId, String malayText, String translation, String category,
                        String meaning, String example, String fullForm) {
        super(entryId, malayText, translation, category, meaning, example);
        this.fullForm = fullForm;
    }

    public String getFullForm() { return fullForm; }
    public void setFullForm(String fullForm) { this.fullForm = fullForm; }

    @Override
    public String getType() { return "Abbreviation"; }

    @Override
    public void displayDetails() {
        System.out.println("[Abbreviation #" + getEntryId() + "] " + getMalayText() + " stands for "
                + fullForm + " | Meaning: " + getMeaning() + " | Example: " + getExample());
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + fullForm; }
}
