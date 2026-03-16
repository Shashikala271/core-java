class CCD {

    int cafeId;
    String cafeName;
    String founderName;
    String headquarters;
    String country;
    int establishedYear;
    int totalOutlets;
    int totalEmployees;
    double annualRevenue;
    String ceoName;
    boolean dineIn;
    boolean takeaway;
    boolean wifiAvailable;
    boolean onlineOrder;
    String website;
    String contactEmail;
    String phoneNumber;
    int rating;
    int dailyCustomers;
    String cafeStatus;

    Coffee coffee;

    public CCD(int cafeId,String cafeName,String founderName,
    String headquarters,String country,int establishedYear,
    int totalOutlets,int totalEmployees,double annualRevenue,
    String ceoName,boolean dineIn,boolean takeaway,
    boolean wifiAvailable,boolean onlineOrder,
    String website,String contactEmail,String phoneNumber,
    int rating,int dailyCustomers,String cafeStatus,
    Coffee coffee){

        this.cafeId=cafeId;
        this.cafeName=cafeName;
        this.founderName=founderName;
        this.headquarters=headquarters;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalOutlets=totalOutlets;
        this.totalEmployees=totalEmployees;
        this.annualRevenue=annualRevenue;
        this.ceoName=ceoName;
        this.dineIn=dineIn;
        this.takeaway=takeaway;
        this.wifiAvailable=wifiAvailable;
        this.onlineOrder=onlineOrder;
        this.website=website;
        this.contactEmail=contactEmail;
        this.phoneNumber=phoneNumber;
        this.rating=rating;
        this.dailyCustomers=dailyCustomers;
        this.cafeStatus=cafeStatus;
        this.coffee=coffee;
    }

    public void getCCDDetails(){

        System.out.println("------ CCD Details ------");
        System.out.println("cafeId : "+this.cafeId);
        System.out.println("cafeName : "+this.cafeName);
        System.out.println("founderName : "+this.founderName);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalOutlets : "+this.totalOutlets);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("ceoName : "+this.ceoName);
        System.out.println("dineIn : "+this.dineIn);
        System.out.println("takeaway : "+this.takeaway);
        System.out.println("wifiAvailable : "+this.wifiAvailable);
        System.out.println("onlineOrder : "+this.onlineOrder);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("phoneNumber : "+this.phoneNumber);
        System.out.println("rating : "+this.rating);
        System.out.println("dailyCustomers : "+this.dailyCustomers);
        System.out.println("cafeStatus : "+this.cafeStatus);

        coffee.getCoffeeDetails();
    }
}