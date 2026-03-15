class Museum {

    int museumId;
    String museumName;
    String location;
    String city;
    String country;
    int establishedYear;
    String founderName;
    int totalGalleries;
    int totalArtifacts;
    int dailyVisitors;
    String openingTime;
    String closingTime;
    boolean hasGuideService;
    boolean hasTicketSystem;
    boolean hasSecurity;
    String famousExhibit;
    String museumType;
    double ticketPrice;
    String contactNumber;
    String curatorName;
	Diamond diamond;

    public void getMuseumDetails(){

        System.out.println("-------");
        System.out.println("The Museum details : ");
        System.out.println("The museumName : "+this.museumName);
        System.out.println("The location : "+this.location);
        System.out.println("The city : "+this.city);
        System.out.println("The country : "+this.country);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The totalGalleries : "+this.totalGalleries);
        System.out.println("The totalArtifacts : "+this.totalArtifacts);
        System.out.println("The dailyVisitors : "+this.dailyVisitors);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hasGuideService : "+this.hasGuideService);
        System.out.println("The hasTicketSystem : "+this.hasTicketSystem);
        System.out.println("The hasSecurity : "+this.hasSecurity);
        System.out.println("The famousExhibit : "+this.famousExhibit);
        System.out.println("The museumType : "+this.museumType);
        System.out.println("The ticketPrice : "+this.ticketPrice);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The curatorName : "+this.curatorName);
		diamond.getDiamondDetails();
    }
}