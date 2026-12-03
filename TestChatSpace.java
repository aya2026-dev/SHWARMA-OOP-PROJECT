package project;

public class TestChatSpace {
    public static void main(String[] args) {
        LanguageChat lc = new LanguageChat(1, "Malay Helpers", "Ask about Malay words", "Malay");
        InterestChat ic = new InterestChat(2, "Food Lovers", "Share food from your country", "Food");

        lc.addMessage(new Message("What does 'tak apa' mean?"));
        ic.addMessage(new Message("Try nasi lemak!"));

        ChatSpace[] chats = { lc, ic };
        for (ChatSpace c : chats) {
            c.displayDetails();
            System.out.println("Messages: " + c.getMessages().size());
            System.out.println();
        }
    }
}
