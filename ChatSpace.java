package project;

import java.util.ArrayList;

public abstract class ChatSpace {
    private int chatId;
    private String name;
    private String description;
    private ArrayList<Message> messages;

    public ChatSpace(int chatId, String name, String description) {
        this.chatId = chatId;
        this.name = name;
        this.description = description;
        this.messages = new ArrayList<>();
    }

    public abstract void displayDetails();

    public void addMessage(Message m) {
        messages.add(m);
    }

    public void removeMessage(int index) {
        if (index >= 0 && index < messages.size()) {
            messages.remove(index);
        }
    }

    public String toFileString() {
        return chatId + "|" + name + "|" + description;
    }

    public int getChatId() { return chatId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ArrayList<Message> getMessages() { return messages; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
}
