class FoodStreet {

    int stallId;
    String stallName;
    String foodType;
    String specialtyDish;
    double priceRange;
    String ownerName;
    int openingYear;
    String cuisineType;
    boolean vegAvailable;
    boolean nonVegAvailable;
    boolean takeaway;
    boolean dineIn;
    String openingTime;
    String closingTime;
    int dailyCustomers;
    int rating;
    String famousDish;
    String hygieneLevel;
    String city;
    String stallStatus;

    public FoodStreet(int stallId,String stallName,String foodType,
    String specialtyDish,double priceRange,String ownerName,
    int openingYear,String cuisineType,boolean vegAvailable,
    boolean nonVegAvailable,boolean takeaway,boolean dineIn,
    String openingTime,String closingTime,int dailyCustomers,
    int rating,String famousDish,String hygieneLevel,
    String city,String stallStatus){

        this.stallId=stallId;
        this.stallName=stallName;
        this.foodType=foodType;
        this.specialtyDish=specialtyDish;
        this.priceRange=priceRange;
        this.ownerName=ownerName;
        this.openingYear=openingYear;
        this.cuisineType=cuisineType;
        this.vegAvailable=vegAvailable;
        this.nonVegAvailable=nonVegAvailable;
        this.takeaway=takeaway;
        this.dineIn=dineIn;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.dailyCustomers=dailyCustomers;
        this.rating=rating;
        this.famousDish=famousDish;
        this.hygieneLevel=hygieneLevel;
        this.city=city;
        this.stallStatus=stallStatus;
    }

    public void getFoodStreetDetails(){

        System.out.println("------ FoodStreet Details ------");
        System.out.println("stallId : "+this.stallId);
        System.out.println("stallName : "+this.stallName);
        System.out.println("foodType : "+this.foodType);
        System.out.println("specialtyDish : "+this.specialtyDish);
        System.out.println("priceRange : "+this.priceRange);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("openingYear : "+this.openingYear);
        System.out.println("cuisineType : "+this.cuisineType);
        System.out.println("vegAvailable : "+this.vegAvailable);
        System.out.println("nonVegAvailable : "+this.nonVegAvailable);
        System.out.println("takeaway : "+this.takeaway);
        System.out.println("dineIn : "+this.dineIn);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("dailyCustomers : "+this.dailyCustomers);
        System.out.println("rating : "+this.rating);
        System.out.println("famousDish : "+this.famousDish);
        System.out.println("hygieneLevel : "+this.hygieneLevel);
        System.out.println("city : "+this.city);
        System.out.println("stallStatus : "+this.stallStatus);
    }
}