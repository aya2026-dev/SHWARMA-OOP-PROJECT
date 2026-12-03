import java.util.ArrayList;

/** Small test that shows polymorphism: one ArrayList holds all types of entries. */
public class TestLanguageEntry {
    public static void main(String[] args) {
        ArrayList<LanguageEntry> entries = new ArrayList<>();

        entries.add(new Word(1, "Makan", "Eat", "Daily life", "verb"));
        entries.add(new Phrase(2, "Terima kasih", "Thank you", "Greetings", "Thanking someone"));
        entries.add(new Sentence(3, "Di mana tandas?", "Where is the toilet?", "Daily life", "dee mah-nah tahn-dahs"));
        entries.add(new Sign(4, "Dilarang masuk", "No entry", "Campus signs", "Building entrance"));
        entries.add(new SlangTerm(5, "Gempak", "Awesome", "Slang", "Very good or exciting", "Filem tu gempak!", "Among friends"));
        entries.add(new Abbreviation(6, "UIAM", "IIUM", "Abbreviations", "Name of the university",
                "Saya belajar di UIAM.", "Universiti Islam Antarabangsa Malaysia"));

        System.out.println("=== displayDetails() (polymorphism) ===");
        for (LanguageEntry entry : entries) {
            entry.displayDetails(); // each class prints in its own way
        }

        System.out.println("\n=== toFileString() (for the text file) ===");
        for (LanguageEntry entry : entries) {
            System.out.println(entry.toFileString());
        }
    }
}
