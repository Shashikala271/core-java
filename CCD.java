class CCD {

    int cafeId;
    String cafeName;
    String founderName;
    int establishedYear;
    String headquarters;
    String country;
    int totalOutlets;
    int totalEmployees;
    String ceoName;
    String mainProduct;
    boolean dineInAvailable;
    boolean takeawayAvailable;
    boolean wifiAvailable;
    boolean onlineOrder;
    String openingTime;
    String closingTime;
    double annualRevenue;
    String popularDrink;
    String contactNumber;
    String cafeStatus;
	Coffee coffee;

    public void getCCDDetails(){

        System.out.println("-------");
        System.out.println("The CCD details : ");
        System.out.println("The cafeName : "+this.cafeName);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The country : "+this.country);
        System.out.println("The totalOutlets : "+this.totalOutlets);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The mainProduct : "+this.mainProduct);
        System.out.println("The dineInAvailable : "+this.dineInAvailable);
        System.out.println("The takeawayAvailable : "+this.takeawayAvailable);
        System.out.println("The wifiAvailable : "+this.wifiAvailable);
        System.out.println("The onlineOrder : "+this.onlineOrder);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The popularDrink : "+this.popularDrink);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The cafeStatus : "+this.cafeStatus);
		coffee.getCoffeeDetails();
    }
}