class PaytmAccount {
    private int id;
    private String name;
    private String phone;
    private double balance;
    private boolean kycCompleted;

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setBalance(double balance) { this.balance = balance; }
    public void setKycCompleted(boolean kycCompleted) { this.kycCompleted = kycCompleted; }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public double getBalance() { return balance; }
    public boolean isKycCompleted() { return kycCompleted; }
}