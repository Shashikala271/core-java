class Channel {

    int channelId;
    String channelName;
    String language;
    String category;
    String ownerCompany;
    int launchYear;
    int totalShows;
    int totalEmployees;
    double trpRating;
    String headquarters;
    boolean isHD;
    boolean isInternational;
    boolean hasMobileApp;
    String broadcastType;
    String popularShow;
    String website;
    String contactEmail;
    int totalAwards;
    String streamingPlatform;
    String status;

    public Channel(int channelId,String channelName,String language,
    String category,String ownerCompany,int launchYear,int totalShows,
    int totalEmployees,double trpRating,String headquarters,
    boolean isHD,boolean isInternational,boolean hasMobileApp,
    String broadcastType,String popularShow,String website,
    String contactEmail,int totalAwards,String streamingPlatform,
    String status){

        this.channelId=channelId;
        this.channelName=channelName;
        this.language=language;
        this.category=category;
        this.ownerCompany=ownerCompany;
        this.launchYear=launchYear;
        this.totalShows=totalShows;
        this.totalEmployees=totalEmployees;
        this.trpRating=trpRating;
        this.headquarters=headquarters;
        this.isHD=isHD;
        this.isInternational=isInternational;
        this.hasMobileApp=hasMobileApp;
        this.broadcastType=broadcastType;
        this.popularShow=popularShow;
        this.website=website;
        this.contactEmail=contactEmail;
        this.totalAwards=totalAwards;
        this.streamingPlatform=streamingPlatform;
        this.status=status;
    }

    public void getChannelDetails(){

        System.out.println("------");
        System.out.println("Channel Details");
        System.out.println("channelId : "+this.channelId);
        System.out.println("channelName : "+this.channelName);
        System.out.println("language : "+this.language);
        System.out.println("category : "+this.category);
        System.out.println("ownerCompany : "+this.ownerCompany);
        System.out.println("launchYear : "+this.launchYear);
        System.out.println("totalShows : "+this.totalShows);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("trpRating : "+this.trpRating);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("isHD : "+this.isHD);
        System.out.println("isInternational : "+this.isInternational);
        System.out.println("hasMobileApp : "+this.hasMobileApp);
        System.out.println("broadcastType : "+this.broadcastType);
        System.out.println("popularShow : "+this.popularShow);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("totalAwards : "+this.totalAwards);
        System.out.println("streamingPlatform : "+this.streamingPlatform);
        System.out.println("status : "+this.status);
    }
}