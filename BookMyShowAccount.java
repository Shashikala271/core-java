class BookMyShowAccount {
    private int id;
    private String name;
    private String email;
    private int ticketsBooked;
    private String preferredLanguage;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setTicketsBooked(int ticketsBooked) { this.ticketsBooked = ticketsBooked; }
    public void setPreferredLanguage(String preferredLanguage) { this.preferredLanguage = preferredLanguage; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getTicketsBooked() { return ticketsBooked; }
    public String getPreferredLanguage() { return preferredLanguage; }
}