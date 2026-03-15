class ProductionHouse {

    int productionHouseId;
    String productionHouseName;
    String founderName;
    int establishedYear;
    String headquarters;
    String country;
    int totalEmployees;
    int totalMoviesProduced;
    String ceoName;
    String famousMovie;
    String industryType;
    double annualRevenue;
    String contactNumber;
    String email;
    boolean hasGlobalDistribution;
    boolean hasOTTPartnership;
    String website;
    int totalAwards;
    String mainStudioLocation;
    String companyStatus;
	Movie movie;

    public void getProductionHouseDetails(){

        System.out.println("-------");
        System.out.println("The Production House details : ");
        System.out.println("The productionHouseName : "+this.productionHouseName);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The country : "+this.country);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The totalMoviesProduced : "+this.totalMoviesProduced);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The famousMovie : "+this.famousMovie);
        System.out.println("The industryType : "+this.industryType);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The email : "+this.email);
        System.out.println("The hasGlobalDistribution : "+this.hasGlobalDistribution);
        System.out.println("The hasOTTPartnership : "+this.hasOTTPartnership);
        System.out.println("The website : "+this.website);
        System.out.println("The totalAwards : "+this.totalAwards);
        System.out.println("The mainStudioLocation : "+this.mainStudioLocation);
        System.out.println("The companyStatus : "+this.companyStatus);
		movie.getMovieDetails();
    }
}