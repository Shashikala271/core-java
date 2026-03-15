class Salon {

    int salonId;
    String salonName;
    String ownerName;
    String location;
    String contactNumber;
    String email;
    int establishedYear;
    int totalEmployees;
    String openingTime;
    String closingTime;
    boolean hairCutAvailable;
    boolean facialAvailable;
    boolean spaAvailable;
    boolean makeupService;
    boolean onlineBooking;
    String salonType;
    double averageServicePrice;
    int totalChairs;
    String managerName;
    String salonStatus;
	Service service;

    public void getSalonDetails(){

        System.out.println("-------");
        System.out.println("The Salon details : ");
        System.out.println("The salonName : "+this.salonName);
        System.out.println("The ownerName : "+this.ownerName);
        System.out.println("The location : "+this.location);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The email : "+this.email);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hairCutAvailable : "+this.hairCutAvailable);
        System.out.println("The facialAvailable : "+this.facialAvailable);
        System.out.println("The spaAvailable : "+this.spaAvailable);
        System.out.println("The makeupService : "+this.makeupService);
        System.out.println("The onlineBooking : "+this.onlineBooking);
        System.out.println("The salonType : "+this.salonType);
        System.out.println("The averageServicePrice : "+this.averageServicePrice);
        System.out.println("The totalChairs : "+this.totalChairs);
        System.out.println("The managerName : "+this.managerName);
        System.out.println("The salonStatus : "+this.salonStatus);
		service.getServiceDetails();
    }
}