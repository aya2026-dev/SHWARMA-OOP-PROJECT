package project;

public class InterestChat extends ChatSpace {
    private String topic;

    public InterestChat(int chatId, String name, String description, String topic) {
        super(chatId, name, description);
        this.topic = topic;
    }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    @Override
    public void displayDetails() {
        System.out.println("Interest Chat: " + getName() + " (" + topic + ")");
        System.out.println("Description: " + getDescription());
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + topic;
    }
}
