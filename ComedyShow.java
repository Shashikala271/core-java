class ComedyShow{

    String showName;
    String comedian;
    String language;
    String platform;
    String genre;
    String location;
    String country;

    int duration;
    int ticketPrice;
    int audienceCount;
    int showYear;
    int showId;

    double rating;
    double discount;
    double popularity;

    boolean isLive;
    boolean isRecorded;
    boolean isAvailable;
    boolean isFamilyFriendly;
    boolean isSoldOut;

    public ComedyShow(){

        this("LaughOutLoud","Kapil Sharma","Hindi","TV","Comedy","Mumbai","India",
             120,500,300,2025,101,
             4.5,10.0,95.0,
             true,false,true,true,false);

        System.out.println("Default constructor invoked....");
    }

    public ComedyShow(String showName,String comedian,String language,String platform,String genre,String location,String country,
                      int duration,int ticketPrice,int audienceCount,int showYear,int showId,
                      double rating,double discount,double popularity,
                      boolean isLive,boolean isRecorded,boolean isAvailable,boolean isFamilyFriendly,boolean isSoldOut){

        System.out.println("Parameterized constructor invoked...");

        this.showName=showName;
        this.comedian=comedian;
        this.language=language;
        this.platform=platform;
        this.genre=genre;
        this.location=location;
        this.country=country;

        this.duration=duration;
        this.ticketPrice=ticketPrice;
        this.audienceCount=audienceCount;
        this.showYear=showYear;
        this.showId=showId;

        this.rating=rating;
        this.discount=discount;
        this.popularity=popularity;

        this.isLive=isLive;
        this.isRecorded=isRecorded;
        this.isAvailable=isAvailable;
        this.isFamilyFriendly=isFamilyFriendly;
        this.isSoldOut=isSoldOut;
    }

    public void getComedyShowDetails(){

        System.out.println("******** ComedyShow Details ********");

        System.out.println("Show Name: "+this.showName);
        System.out.println("Comedian: "+this.comedian);
        System.out.println("Language: "+this.language);
        System.out.println("Platform: "+this.platform);
        System.out.println("Genre: "+this.genre);
        System.out.println("Location: "+this.location);
        System.out.println("Country: "+this.country);

        System.out.println("Duration: "+this.duration);
        System.out.println("Ticket Price: "+this.ticketPrice);
        System.out.println("Audience Count: "+this.audienceCount);
        System.out.println("Show Year: "+this.showYear);
        System.out.println("Show ID: "+this.showId);

        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);
        System.out.println("Popularity: "+this.popularity);

        System.out.println("Live: "+this.isLive);
        System.out.println("Recorded: "+this.isRecorded);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Family Friendly: "+this.isFamilyFriendly);
        System.out.println("Sold Out: "+this.isSoldOut);
    }
}