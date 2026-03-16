class TourismAngadi {

    int agencyId;
    String agencyName;
    String ownerName;
    String location;
    String country;
    int establishedYear;
    int totalEmployees;
    int totalPackages;
    double annualRevenue;
    String managerName;
    boolean internationalTours;
    boolean domesticTours;
    boolean onlineBooking;
    boolean customerSupport;
    String website;
    String contactEmail;
    String phoneNumber;
    int rating;
    int totalCustomers;
    String agencyStatus;

    Package pkg;

    public TourismAngadi(int agencyId,String agencyName,String ownerName,
    String location,String country,int establishedYear,int totalEmployees,
    int totalPackages,double annualRevenue,String managerName,
    boolean internationalTours,boolean domesticTours,
    boolean onlineBooking,boolean customerSupport,
    String website,String contactEmail,String phoneNumber,
    int rating,int totalCustomers,String agencyStatus,
    Package pkg){

        this.agencyId=agencyId;
        this.agencyName=agencyName;
        this.ownerName=ownerName;
        this.location=location;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalEmployees=totalEmployees;
        this.totalPackages=totalPackages;
        this.annualRevenue=annualRevenue;
        this.managerName=managerName;
        this.internationalTours=internationalTours;
        this.domesticTours=domesticTours;
        this.onlineBooking=onlineBooking;
        this.customerSupport=customerSupport;
        this.website=website;
        this.contactEmail=contactEmail;
        this.phoneNumber=phoneNumber;
        this.rating=rating;
        this.totalCustomers=totalCustomers;
        this.agencyStatus=agencyStatus;
        this.pkg=pkg;
    }

    public void getTourismDetails(){

        System.out.println("------ TourismAngadi Details ------");
        System.out.println("agencyId : "+this.agencyId);
        System.out.println("agencyName : "+this.agencyName);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("location : "+this.location);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("totalPackages : "+this.totalPackages);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("managerName : "+this.managerName);
        System.out.println("internationalTours : "+this.internationalTours);
        System.out.println("domesticTours : "+this.domesticTours);
        System.out.println("onlineBooking : "+this.onlineBooking);
        System.out.println("customerSupport : "+this.customerSupport);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("phoneNumber : "+this.phoneNumber);
        System.out.println("rating : "+this.rating);
        System.out.println("totalCustomers : "+this.totalCustomers);
        System.out.println("agencyStatus : "+this.agencyStatus);

        pkg.getPackageDetails();
    }
}