import java.util.ArrayList;

public class ContentManager {

    private ArrayList<Content> contents;

    public ContentManager() {
        contents = new ArrayList<>();
    }

    public void addContent(Content content) {
        contents.add(content);
    }

    public void displayAllContents() {
        for (Content content : contents) {
            content.displayDetails();
        }
    }
}
