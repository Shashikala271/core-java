class AmazonAccount {
    private int id;
    private String username;
    private String email;
    private String address;
    private boolean primeMember;

    public void setId(int id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setPrimeMember(boolean primeMember) { this.primeMember = primeMember; }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public boolean isPrimeMember() { return primeMember; }
}