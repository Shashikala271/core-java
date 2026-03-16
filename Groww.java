class Groww {

    int appId;
    String appName;
    String founderName;
    String headquarters;
    String country;
    int launchYear;
    int totalUsers;
    int totalEmployees;
    double annualRevenue;
    String ceoName;
    boolean supportsStocks;
    boolean supportsMutualFunds;
    boolean supportsIPO;
    boolean supportsUSStocks;
    String website;
    String contactEmail;
    int totalDownloads;
    String mobilePlatform;
    int rating;
    String appStatus;

    Stock stock;

    public Groww(int appId,String appName,String founderName,
    String headquarters,String country,int launchYear,
    int totalUsers,int totalEmployees,double annualRevenue,
    String ceoName,boolean supportsStocks,boolean supportsMutualFunds,
    boolean supportsIPO,boolean supportsUSStocks,String website,
    String contactEmail,int totalDownloads,String mobilePlatform,
    int rating,String appStatus,Stock stock){

        this.appId=appId;
        this.appName=appName;
        this.founderName=founderName;
        this.headquarters=headquarters;
        this.country=country;
        this.launchYear=launchYear;
        this.totalUsers=totalUsers;
        this.totalEmployees=totalEmployees;
        this.annualRevenue=annualRevenue;
        this.ceoName=ceoName;
        this.supportsStocks=supportsStocks;
        this.supportsMutualFunds=supportsMutualFunds;
        this.supportsIPO=supportsIPO;
        this.supportsUSStocks=supportsUSStocks;
        this.website=website;
        this.contactEmail=contactEmail;
        this.totalDownloads=totalDownloads;
        this.mobilePlatform=mobilePlatform;
        this.rating=rating;
        this.appStatus=appStatus;
        this.stock=stock;
    }

    public void getGrowwDetails(){

        System.out.println("------");
        System.out.println("Groww Details");
        System.out.println("appId : "+this.appId);
        System.out.println("appName : "+this.appName);
        System.out.println("founderName : "+this.founderName);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("launchYear : "+this.launchYear);
        System.out.println("totalUsers : "+this.totalUsers);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("ceoName : "+this.ceoName);
        System.out.println("supportsStocks : "+this.supportsStocks);
        System.out.println("supportsMutualFunds : "+this.supportsMutualFunds);
        System.out.println("supportsIPO : "+this.supportsIPO);
        System.out.println("supportsUSStocks : "+this.supportsUSStocks);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("totalDownloads : "+this.totalDownloads);
        System.out.println("mobilePlatform : "+this.mobilePlatform);
        System.out.println("rating : "+this.rating);
        System.out.println("appStatus : "+this.appStatus);

        stock.getStockDetails();
    }
}