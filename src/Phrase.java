/** A short Malay expression used in a certain situation. */
public class Phrase extends LanguageEntry {

    private String situation; // when the phrase is used, for example: greeting someone

    public Phrase(int entryId, String malayText, String translation, String category, String situation) {
        super(entryId, malayText, translation, category);
        this.situation = situation;
    }

    public String getSituation() { return situation; }
    public void setSituation(String situation) { this.situation = situation; }

    @Override
    public String getType() { return "Phrase"; }

    @Override
    public void displayDetails() {
        System.out.println("[Phrase #" + getEntryId() + "] \"" + getMalayText() + "\" means \""
                + getTranslation() + "\". Used when: " + situation);
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + situation; }
}
