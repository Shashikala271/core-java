class Google {

    String name;
    String founder;
    int foundedYear;
    String ceo;
    String headquarters;
    int employees;
    String product1;
    String product2;
    String product3;
    double revenue;
    double profit;
    int offices;
    boolean aiResearch;
    boolean cloudService;
    String searchEngine;
    String emailService;
    String os;
    String videoPlatform;
    String mapService;
    String browser;

    Google(String name,String founder,int foundedYear,String ceo,String headquarters,
           int employees,String product1,String product2,String product3,double revenue,
           double profit,int offices,boolean aiResearch,boolean cloudService,
           String searchEngine,String emailService,String os,String videoPlatform,
           String mapService,String browser){

        this.name = name;
        this.founder = founder;
        this.foundedYear = foundedYear;
        this.ceo = ceo;
        this.headquarters = headquarters;
        this.employees = employees;
        this.product1 = product1;
        this.product2 = product2;
        this.product3 = product3;
        this.revenue = revenue;
        this.profit = profit;
        this.offices = offices;
        this.aiResearch = aiResearch;
        this.cloudService = cloudService;
        this.searchEngine = searchEngine;
        this.emailService = emailService;
        this.os = os;
        this.videoPlatform = videoPlatform;
        this.mapService = mapService;
        this.browser = browser;
    }

    void display(){

        System.out.println("Name : " + this.name);
        System.out.println("Founder : " + this.founder);
        System.out.println("Founded Year : " + this.foundedYear);
        System.out.println("CEO : " + this.ceo);
        System.out.println("Headquarters : " + this.headquarters);
        System.out.println("Employees : " + this.employees);
        System.out.println("Product1 : " + this.product1);
        System.out.println("Product2 : " + this.product2);
        System.out.println("Product3 : " + this.product3);
        System.out.println("Revenue : " + this.revenue);
        System.out.println("Profit : " + this.profit);
        System.out.println("Offices : " + this.offices);
        System.out.println("AI Research : " + this.aiResearch);
        System.out.println("Cloud Service : " + this.cloudService);
        System.out.println("Search Engine : " + this.searchEngine);
        System.out.println("Email Service : " + this.emailService);
        System.out.println("OS : " + this.os);
        System.out.println("Video Platform : " + this.videoPlatform);
        System.out.println("Map Service : " + this.mapService);
        System.out.println("Browser : " + this.browser);
    }
}