class ZomatoAccount {
    private int id;
    private String name;
    private String email;
    private String location;
    private int orders;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setLocation(String location) { this.location = location; }
    public void setOrders(int orders) { this.orders = orders; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getLocation() { return location; }
    public int getOrders() { return orders; }
}