/** Placeholder for the Post type returned by createPost, shareCulture, etc. */
class Post {
    private String content;

    Post(String content) {
        this.content = content;
    }

    String getContent() {
        return content;
    }

    // ----- Encapsulation -----
    /**
     * @param content the content to set
     */
    public void setContent(String content) {
        this.content = content;
    }
}
