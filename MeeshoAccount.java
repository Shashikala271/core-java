class MeeshoAccount {
    private int id; private String name; private String phone;
    private int products; private double earnings;

    public void setId(int id){this.id=id;}
    public void setName(String name){this.name=name;}
    public void setPhone(String phone){this.phone=phone;}
    public void setProducts(int products){this.products=products;}
    public void setEarnings(double earnings){this.earnings=earnings;}

    public int getId(){return id;}
    public String getName(){return name;}
    public String getPhone(){return phone;}
    public int getProducts(){return products;}
    public double getEarnings(){return earnings;}
}