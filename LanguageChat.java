package project;

public class LanguageChat extends ChatSpace {
    private String language;

    public LanguageChat(int chatId, String name, String description, String language) {
        super(chatId, name, description);
        this.language = language;
    }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    @Override
    public void displayDetails() {
        System.out.println("Language Chat: " + getName() + " (" + language + ")");
        System.out.println("Description: " + getDescription());
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + language;
    }
}
