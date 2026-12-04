public abstract class Content {

    protected int contentID;
    protected String text;


    public Content(int contentID, String text) {
        this.contentID = contentID;
        this.text = text;
    }

    public int getContentID() {
        return contentID;
    }

    public String getText() {
        return text;
    }

    public void setContentID(int contentID) {
        this.contentID = contentID;
    }

    public void setText(String text) {
        this.text = text;
    }


    public abstract void displayDetails();

    public abstract String toFileString();
}
