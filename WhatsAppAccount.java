class WhatsAppAccount {
    private int id;
    private String name;
    private String phone;
    private String status;
    private boolean business;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setStatus(String status) { this.status = status; }
    public void setBusiness(boolean business) { this.business = business; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getStatus() { return status; }
    public boolean isBusiness() { return business; }
}