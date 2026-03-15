class Groww {

    int growwId;
    String appName;
    String companyName;
    String founderName;
    int establishedYear;
    String headquarters;
    String country;
    int totalUsers;
    String ceoName;
    String mainService;
    boolean supportsStocks;
    boolean supportsMutualFunds;
    boolean supportsETFs;
    boolean supportsUSStocks;
    String mobilePlatform;
    String website;
    String contactEmail;
    double annualRevenue;
    int totalEmployees;
    String companyStatus;
	Stock stock;

    public void getGrowwDetails(){

        System.out.println("-------");
        System.out.println("The Groww details : ");
        System.out.println("The appName : "+this.appName);
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The country : "+this.country);
        System.out.println("The totalUsers : "+this.totalUsers);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The mainService : "+this.mainService);
        System.out.println("The supportsStocks : "+this.supportsStocks);
        System.out.println("The supportsMutualFunds : "+this.supportsMutualFunds);
        System.out.println("The supportsETFs : "+this.supportsETFs);
        System.out.println("The supportsUSStocks : "+this.supportsUSStocks);
        System.out.println("The mobilePlatform : "+this.mobilePlatform);
        System.out.println("The website : "+this.website);
        System.out.println("The contactEmail : "+this.contactEmail);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The companyStatus : "+this.companyStatus);
		stock.getStockDetails();
    }
}