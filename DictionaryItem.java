/**
 * DictionaryItem is an abstract class for entries of the cultural dictionary.
 * It extends LanguageEntry and adds a meaning and an example.
 * Objects are created only from its subclasses (SlangTerm and Abbreviation).
 */
public abstract class DictionaryItem extends LanguageEntry {

    private String meaning;
    private String example;

    public DictionaryItem(int entryId, String malayText, String translation, String category,
                          String meaning, String example) {
        super(entryId, malayText, translation, category);
        this.meaning = meaning;
        this.example = example;
    }

    public String getMeaning() { return meaning; }
    public void setMeaning(String meaning) { this.meaning = meaning; }

    public String getExample() { return example; }
    public void setExample(String example) { this.example = example; }

    @Override
    public String toFileString() { return super.toFileString() + "|" + meaning + "|" + example; }
}
