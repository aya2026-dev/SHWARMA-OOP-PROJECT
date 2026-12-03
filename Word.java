/** A single Malay word with its translation. */
public class Word extends LanguageEntry {

    private String partOfSpeech; // for example: noun, verb, adjective

    public Word(int entryId, String malayText, String translation, String category, String partOfSpeech) {
        super(entryId, malayText, translation, category);
        this.partOfSpeech = partOfSpeech;
    }

    public String getPartOfSpeech() { return partOfSpeech; }
    public void setPartOfSpeech(String partOfSpeech) { this.partOfSpeech = partOfSpeech; }

    @Override
    public String getType() { return "Word"; }

    @Override
    public void displayDetails() {
        System.out.println("[Word #" + getEntryId() + "] " + getMalayText() + " = " + getTranslation()
                + " (" + partOfSpeech + ", " + getCategory() + ")");
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + partOfSpeech; }
}
