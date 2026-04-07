class OlaAccount {
    private int id;
    private String name;
    private String phone;
    private int rides;
    private double rating;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRides(int rides) { this.rides = rides; }
    public void setRating(double rating) { this.rating = rating; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public int getRides() { return rides; }
    public double getRating() { return rating; }
}