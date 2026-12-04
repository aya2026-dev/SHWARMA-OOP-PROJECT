public class CulturalPost extends Post {

    private String culturalCategory;

    public CulturalPost(int contentID, String text,
                        String title, String culturalCategory) {

        super(contentID, text, title);
        this.culturalCategory = culturalCategory;
    }

    public String getCulturalCategory() {
        return culturalCategory;
    }

    public void setCulturalCategory(String culturalCategory) {
        this.culturalCategory = culturalCategory;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Category: " + culturalCategory);
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + culturalCategory;
    }
}
