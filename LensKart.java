class LensKart {

    int companyId;
    String companyName;
    String founder;
    String headquarters;
    String country;
    int establishedYear;
    int totalStores;
    boolean onlineStore;
    boolean homeEyeTest;
    boolean returnPolicy;
    String mainProduct;
    int employees;
    String website;
    int deliveryDays;
    boolean internationalShipping;
    String mobileApp;
    int rating;
    String brandAmbassador;
    String customerSupport;
    String companyStatus;

    Frame frame;

    public LensKart(int companyId,String companyName,String founder,
    String headquarters,String country,int establishedYear,
    int totalStores,boolean onlineStore,boolean homeEyeTest,
    boolean returnPolicy,String mainProduct,int employees,
    String website,int deliveryDays,boolean internationalShipping,
    String mobileApp,int rating,String brandAmbassador,
    String customerSupport,String companyStatus,Frame frame){

        this.companyId=companyId;
        this.companyName=companyName;
        this.founder=founder;
        this.headquarters=headquarters;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalStores=totalStores;
        this.onlineStore=onlineStore;
        this.homeEyeTest=homeEyeTest;
        this.returnPolicy=returnPolicy;
        this.mainProduct=mainProduct;
        this.employees=employees;
        this.website=website;
        this.deliveryDays=deliveryDays;
        this.internationalShipping=internationalShipping;
        this.mobileApp=mobileApp;
        this.rating=rating;
        this.brandAmbassador=brandAmbassador;
        this.customerSupport=customerSupport;
        this.companyStatus=companyStatus;
        this.frame=frame;
    }

    public void getLensKartDetails(){

        System.out.println("companyId : "+this.companyId);
        System.out.println("companyName : "+this.companyName);
        System.out.println("founder : "+this.founder);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalStores : "+this.totalStores);
        System.out.println("onlineStore : "+this.onlineStore);
        System.out.println("homeEyeTest : "+this.homeEyeTest);
        System.out.println("returnPolicy : "+this.returnPolicy);
        System.out.println("mainProduct : "+this.mainProduct);
        System.out.println("employees : "+this.employees);
        System.out.println("website : "+this.website);
        System.out.println("deliveryDays : "+this.deliveryDays);
        System.out.println("internationalShipping : "+this.internationalShipping);
        System.out.println("mobileApp : "+this.mobileApp);
        System.out.println("rating : "+this.rating);
        System.out.println("brandAmbassador : "+this.brandAmbassador);
        System.out.println("customerSupport : "+this.customerSupport);
        System.out.println("companyStatus : "+this.companyStatus);

        frame.getFrameDetails();
    }
}