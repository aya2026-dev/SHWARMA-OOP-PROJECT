/** A sign seen on campus (for example: "Dilarang Masuk") and where it is found. */
public class Sign extends LanguageEntry {

    private String location; // where the sign is found

    public Sign(int entryId, String malayText, String translation, String category, String location) {
        super(entryId, malayText, translation, category);
        this.location = location;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String getType() { return "Sign"; }

    @Override
    public void displayDetails() {
        System.out.println("[Sign #" + getEntryId() + "] " + getMalayText() + " = " + getTranslation()
                + " (found at: " + location + ")");
    }

    @Override
    public String toFileString() { return super.toFileString() + "|" + location; }
}
