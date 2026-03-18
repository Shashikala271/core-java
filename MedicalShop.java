class MedicalShop{

    String shopName;
    String ownerName;
    String location;
    String license;
    String type;
    String country;
    String contact;

    int shopId;
    int employees;
    int openYear;
    int medicinesCount;
    int ratingCount;

    double rating;
    double revenue;
    double discount;

    boolean isOpen;
    boolean is24Hours;
    boolean isAvailable;
    boolean isCertified;
    boolean hasDelivery;

    public MedicalShop(){

        this("HealthCare","Ramesh","Bangalore","LIC123","Retail","India","9876543210",
             1,5,2015,500,200,
             4.5,50000.0,10.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public MedicalShop(String shopName,String ownerName,String location,String license,String type,String country,String contact,
                       int shopId,int employees,int openYear,int medicinesCount,int ratingCount,
                       double rating,double revenue,double discount,
                       boolean isOpen,boolean is24Hours,boolean isAvailable,boolean isCertified,boolean hasDelivery){

        System.out.println("Parameterized constructor invoked...");

        this.shopName=shopName;
        this.ownerName=ownerName;
        this.location=location;
        this.license=license;
        this.type=type;
        this.country=country;
        this.contact=contact;

        this.shopId=shopId;
        this.employees=employees;
        this.openYear=openYear;
        this.medicinesCount=medicinesCount;
        this.ratingCount=ratingCount;

        this.rating=rating;
        this.revenue=revenue;
        this.discount=discount;

        this.isOpen=isOpen;
        this.is24Hours=is24Hours;
        this.isAvailable=isAvailable;
        this.isCertified=isCertified;
        this.hasDelivery=hasDelivery;
    }

    public void getMedicalShopDetails(){

        System.out.println("******** MedicalShop Details ********");

        System.out.println("Shop Name: "+this.shopName);
        System.out.println("Owner Name: "+this.ownerName);
        System.out.println("Location: "+this.location);
        System.out.println("License: "+this.license);
        System.out.println("Type: "+this.type);
        System.out.println("Country: "+this.country);
        System.out.println("Contact: "+this.contact);

        System.out.println("Shop ID: "+this.shopId);
        System.out.println("Employees: "+this.employees);
        System.out.println("Open Year: "+this.openYear);
        System.out.println("Medicines Count: "+this.medicinesCount);
        System.out.println("Rating Count: "+this.ratingCount);

        System.out.println("Rating: "+this.rating);
        System.out.println("Revenue: "+this.revenue);
        System.out.println("Discount: "+this.discount);

        System.out.println("Open: "+this.isOpen);
        System.out.println("24 Hours: "+this.is24Hours);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Certified: "+this.isCertified);
        System.out.println("Delivery: "+this.hasDelivery);
    }
}