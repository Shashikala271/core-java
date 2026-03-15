class FoodStreet {

    int streetId;
    String streetName;
    String location;
    int totalFoodStalls;
    String famousDish;
    String popularSnack;
    String dessertSpecial;
    String beverageSpecial;
    boolean vegetarianOnly;
    boolean spicyFoods;
    boolean sweetsAvailable;
    boolean nightOpen;
    String busiestDay;
    String peakTime;
    int averagePrice;
    int seatingCapacity;
    String cleanlinessRating;
    String streetManager;
    int popularityRank;
    String streetStatus;

    public void getFoodStreetDetails(){

        System.out.println("-------");
        System.out.println("The FoodStreet details : ");
        System.out.println("The streetName : "+this.streetName);
        System.out.println("The location : "+this.location);
        System.out.println("The totalFoodStalls : "+this.totalFoodStalls);
        System.out.println("The famousDish : "+this.famousDish);
        System.out.println("The popularSnack : "+this.popularSnack);
        System.out.println("The dessertSpecial : "+this.dessertSpecial);
        System.out.println("The beverageSpecial : "+this.beverageSpecial);
        System.out.println("The vegetarianOnly : "+this.vegetarianOnly);
        System.out.println("The spicyFoods : "+this.spicyFoods);
        System.out.println("The sweetsAvailable : "+this.sweetsAvailable);
        System.out.println("The nightOpen : "+this.nightOpen);
        System.out.println("The busiestDay : "+this.busiestDay);
        System.out.println("The peakTime : "+this.peakTime);
        System.out.println("The averagePrice : "+this.averagePrice);
        System.out.println("The seatingCapacity : "+this.seatingCapacity);
        System.out.println("The cleanlinessRating : "+this.cleanlinessRating);
        System.out.println("The streetManager : "+this.streetManager);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The streetStatus : "+this.streetStatus);
    }
}