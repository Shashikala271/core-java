
class YouTubeAccount {
    private int id;
    private String channelName;
    private String email;
    private int subscribers;
    private String category;

    public void setId(int id) { this.id = id; }
    public void setChannelName(String channelName) { this.channelName = channelName; }
    public void setEmail(String email) { this.email = email; }
    public void setSubscribers(int subscribers) { this.subscribers = subscribers; }
    public void setCategory(String category) { this.category = category; }

    public int getId() { return id; }
    public String getChannelName() { return channelName; }
    public String getEmail() { return email; }
    public int getSubscribers() { return subscribers; }
    public String getCategory() { return category; }
}