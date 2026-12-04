public class Post extends Content {

    private String title;

    public Post(int contentID, String text, String title) {
        super(contentID, text);
        this.title = title;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void displayDetails() {
        System.out.println("Post ID: " + contentID);
        System.out.println("Title: " + title);
        System.out.println("Text: " + text);
    }

    @Override
    public String toFileString() {
        return contentID + "," + title + "," + text;
    }
}
