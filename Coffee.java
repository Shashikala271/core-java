class Coffee {

    int coffeeId;
    String coffeeName;
    String coffeeType;
    String beanType;
    String originCountry;
    String roastingLevel;
    String flavor;
    String servingStyle;
    boolean hotCoffee;
    boolean coldCoffee;
    boolean milkAdded;
    boolean sugarAdded;
    double price;
    int caffeineLevel;
    int calories;
    String cupSize;
    String brandName;
    int popularityRank;
    String preparationMethod;
    String coffeeStatus;

    public void getCoffeeDetails(){

        System.out.println("-------");
        System.out.println("The Coffee details : ");
        System.out.println("The coffeeName : "+this.coffeeName);
        System.out.println("The coffeeType : "+this.coffeeType);
        System.out.println("The beanType : "+this.beanType);
        System.out.println("The originCountry : "+this.originCountry);
        System.out.println("The roastingLevel : "+this.roastingLevel);
        System.out.println("The flavor : "+this.flavor);
        System.out.println("The servingStyle : "+this.servingStyle);
        System.out.println("The hotCoffee : "+this.hotCoffee);
        System.out.println("The coldCoffee : "+this.coldCoffee);
        System.out.println("The milkAdded : "+this.milkAdded);
        System.out.println("The sugarAdded : "+this.sugarAdded);
        System.out.println("The price : "+this.price);
        System.out.println("The caffeineLevel : "+this.caffeineLevel);
        System.out.println("The calories : "+this.calories);
        System.out.println("The cupSize : "+this.cupSize);
        System.out.println("The brandName : "+this.brandName);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The preparationMethod : "+this.preparationMethod);
        System.out.println("The coffeeStatus : "+this.coffeeStatus);
    }
}