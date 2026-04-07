class AirbnbAccount {
    private int id;
    private String name;
    private String email;
    private int bookings;
    private boolean isHost;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setBookings(int bookings) { this.bookings = bookings; }
    public void setHost(boolean isHost) { this.isHost = isHost; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getBookings() { return bookings; }
    public boolean isHost() { return isHost; }
}