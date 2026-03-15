class LinkedIn {

    int appId;
    String appName;
    String companyName;
    String founderName;
    int establishedYear;
    String headquarters;
    String country;
    int totalUsers;
    String ceoName;
    String mainPurpose;
    boolean jobSearchFeature;
    boolean messagingFeature;
    boolean learningCourses;
    boolean premiumSubscription;
    String mobilePlatform;
    String website;
    String contactEmail;
    double annualRevenue;
    int totalEmployees;
    String companyStatus;
	Profile profile;

    public void getLinkedInDetails(){

        System.out.println("-------");
        System.out.println("The LinkedIn details : ");
        System.out.println("The appName : "+this.appName);
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The country : "+this.country);
        System.out.println("The totalUsers : "+this.totalUsers);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The mainPurpose : "+this.mainPurpose);
        System.out.println("The jobSearchFeature : "+this.jobSearchFeature);
        System.out.println("The messagingFeature : "+this.messagingFeature);
        System.out.println("The learningCourses : "+this.learningCourses);
        System.out.println("The premiumSubscription : "+this.premiumSubscription);
        System.out.println("The mobilePlatform : "+this.mobilePlatform);
        System.out.println("The website : "+this.website);
        System.out.println("The contactEmail : "+this.contactEmail);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The companyStatus : "+this.companyStatus);
		profile.getProfileDetails();
    }
}