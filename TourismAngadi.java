class TourismAngadi {

    int agencyId;
    String agencyName;
    String ownerName;
    String location;
    String contactNumber;
    String email;
    String website;
    int establishedYear;
    int totalEmployees;
    String specialization;
    boolean domesticTours;
    boolean internationalTours;
    boolean onlineBooking;
    boolean hotelBooking;
    boolean flightBooking;
    String openingTime;
    String closingTime;
    double annualRevenue;
    String licenseNumber;
    String agencyStatus;
	Package tourPackage;

    public void getTourismAngadiDetails(){

        System.out.println("-------");
        System.out.println("The TourismAngadi details : ");
        System.out.println("The agencyName : "+this.agencyName);
        System.out.println("The ownerName : "+this.ownerName);
        System.out.println("The location : "+this.location);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The email : "+this.email);
        System.out.println("The website : "+this.website);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The specialization : "+this.specialization);
        System.out.println("The domesticTours : "+this.domesticTours);
        System.out.println("The internationalTours : "+this.internationalTours);
        System.out.println("The onlineBooking : "+this.onlineBooking);
        System.out.println("The hotelBooking : "+this.hotelBooking);
        System.out.println("The flightBooking : "+this.flightBooking);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The licenseNumber : "+this.licenseNumber);
        System.out.println("The agencyStatus : "+this.agencyStatus);
		tourPackage.getPackageDetails();
    }
}