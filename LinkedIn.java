class LinkedIn {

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
    boolean supportsJobs;
    boolean supportsNetworking;
    boolean supportsMessaging;
    boolean supportsLearning;
    String website;
    String contactEmail;
    int totalDownloads;
    String mobilePlatform;
    int rating;
    String appStatus;

    Profile profile;

    public LinkedIn(int appId,String appName,String founderName,
    String headquarters,String country,int launchYear,int totalUsers,
    int totalEmployees,double annualRevenue,String ceoName,
    boolean supportsJobs,boolean supportsNetworking,
    boolean supportsMessaging,boolean supportsLearning,
    String website,String contactEmail,int totalDownloads,
    String mobilePlatform,int rating,String appStatus,
    Profile profile){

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
        this.supportsJobs=supportsJobs;
        this.supportsNetworking=supportsNetworking;
        this.supportsMessaging=supportsMessaging;
        this.supportsLearning=supportsLearning;
        this.website=website;
        this.contactEmail=contactEmail;
        this.totalDownloads=totalDownloads;
        this.mobilePlatform=mobilePlatform;
        this.rating=rating;
        this.appStatus=appStatus;
        this.profile=profile;
    }

    public void getLinkedInDetails(){

        System.out.println("------ LinkedIn Details ------");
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
        System.out.println("supportsJobs : "+this.supportsJobs);
        System.out.println("supportsNetworking : "+this.supportsNetworking);
        System.out.println("supportsMessaging : "+this.supportsMessaging);
        System.out.println("supportsLearning : "+this.supportsLearning);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("totalDownloads : "+this.totalDownloads);
        System.out.println("mobilePlatform : "+this.mobilePlatform);
        System.out.println("rating : "+this.rating);
        System.out.println("appStatus : "+this.appStatus);

        profile.getProfileDetails();
    }
}