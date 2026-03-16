class Salon {

    int salonId;
    String salonName;
    String ownerName;
    String location;
    String city;
    String country;
    int establishedYear;
    int totalEmployees;
    int totalChairs;
    double annualRevenue;
    String managerName;
    boolean unisexSalon;
    boolean onlineBooking;
    boolean parkingAvailable;
    boolean acAvailable;
    String website;
    String contactEmail;
    String phoneNumber;
    int rating;
    String salonStatus;

    Service service;

    public Salon(int salonId,String salonName,String ownerName,
    String location,String city,String country,int establishedYear,
    int totalEmployees,int totalChairs,double annualRevenue,
    String managerName,boolean unisexSalon,boolean onlineBooking,
    boolean parkingAvailable,boolean acAvailable,String website,
    String contactEmail,String phoneNumber,int rating,
    String salonStatus,Service service){

        this.salonId=salonId;
        this.salonName=salonName;
        this.ownerName=ownerName;
        this.location=location;
        this.city=city;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalEmployees=totalEmployees;
        this.totalChairs=totalChairs;
        this.annualRevenue=annualRevenue;
        this.managerName=managerName;
        this.unisexSalon=unisexSalon;
        this.onlineBooking=onlineBooking;
        this.parkingAvailable=parkingAvailable;
        this.acAvailable=acAvailable;
        this.website=website;
        this.contactEmail=contactEmail;
        this.phoneNumber=phoneNumber;
        this.rating=rating;
        this.salonStatus=salonStatus;
        this.service=service;
    }

    public void getSalonDetails(){

        System.out.println("------ Salon Details ------");
        System.out.println("salonId : "+this.salonId);
        System.out.println("salonName : "+this.salonName);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("totalChairs : "+this.totalChairs);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("managerName : "+this.managerName);
        System.out.println("unisexSalon : "+this.unisexSalon);
        System.out.println("onlineBooking : "+this.onlineBooking);
        System.out.println("parkingAvailable : "+this.parkingAvailable);
        System.out.println("acAvailable : "+this.acAvailable);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("phoneNumber : "+this.phoneNumber);
        System.out.println("rating : "+this.rating);
        System.out.println("salonStatus : "+this.salonStatus);

        service.getServiceDetails();
    }
}