public class Message extends Content {

    private String sender;

    public Message(int contentID, String text, String sender) {
        super(contentID, text);
        this.sender = sender;
    }


    public String getSender() {
        return sender;
    }


    public void setSender(String sender) {
        this.sender = sender;
    }

    @Override
    public void displayDetails() {
        System.out.println("Message ID: " + contentID);
        System.out.println("Sender: " + sender);
        System.out.println("Message: " + text);
    }

    @Override
    public String toFileString() {
        return contentID + "," + sender + "," + text;
    }
}
