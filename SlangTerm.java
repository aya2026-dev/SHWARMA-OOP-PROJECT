/** An informal or everyday Malay expression. */
public class SlangTerm extends DictionaryItem {

    private String usageContext; // where the slang is used, for example: among friends

    public SlangTerm(int entryId, String malayText, String translation, String category,
                     String meaning, String example, String usageContext) {
        super(entryId, malayText, translation, category, meaning, example);
        this.usageContext = usageContext;
    }

    public String getUsageContext() { return usageContext; }
    public void setUsageContext(String usageContext) { this.usageContext = usageContext; }

    @Override
    public String getType() { return "SlangTerm"; }

    @Override
    public void displayDetails() {
        System.out.println("[Slang #" + getEntryId() + "] " + getMalayText() + " = " + getTranslation()
                + " | Meaning: " + getMeaning() + " | Example: " + getExample()
                + " | Used: " + usageContext);
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + usageContext; }
}
