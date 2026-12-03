/** A complete Malay sentence with a note on how to pronounce it. */
public class Sentence extends LanguageEntry {

    private String pronunciation; // how to say the sentence

    public Sentence(int entryId, String malayText, String translation, String category, String pronunciation) {
        super(entryId, malayText, translation, category);
        this.pronunciation = pronunciation;
    }

    public String getPronunciation() { return pronunciation; }
    public void setPronunciation(String pronunciation) { this.pronunciation = pronunciation; }

    @Override
    public String getType() { return "Sentence"; }

    @Override
    public void displayDetails() {
        System.out.println("[Sentence #" + getEntryId() + "] " + getMalayText() + " -> " + getTranslation()
                + " | Pronunciation: " + pronunciation);
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + pronunciation; }
}
