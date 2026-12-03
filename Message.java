class Message {
    private int chatID;
    private String messageText;

    Message(int chatID, String messageText) {
        this.chatID = chatID;
        this.messageText = messageText;
    }

    int getChatID() {
        return chatID;
    }

    String getMessageText() {
        return messageText;
    }
    
    // ----- Encapsulation -----
    /**
     * @param chatID the chatID to set
     */
    public void setChatID(int chatID) {
        this.chatID = chatID;
    }

    /**
     * @param messageText the messageText to set
     */
    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }
}
