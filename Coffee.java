class Coffee {

    int coffeeId;
    String coffeeName;
    String coffeeType;
    String size;
    double price;
    String beanType;
    String roastLevel;
    boolean milkIncluded;
    boolean sugarIncluded;
    boolean iced;
    String originCountry;
    String flavorNotes;
    int caffeineLevel;
    String servedTemperature;
    String cupType;
    int calories;
    String preparationMethod;
    String topping;
    String brand;
    String coffeeStatus;

    public Coffee(int coffeeId,String coffeeName,String coffeeType,
    String size,double price,String beanType,String roastLevel,
    boolean milkIncluded,boolean sugarIncluded,boolean iced,
    String originCountry,String flavorNotes,int caffeineLevel,
    String servedTemperature,String cupType,int calories,
    String preparationMethod,String topping,String brand,
    String coffeeStatus){

        this.coffeeId=coffeeId;
        this.coffeeName=coffeeName;
        this.coffeeType=coffeeType;
        this.size=size;
        this.price=price;
        this.beanType=beanType;
        this.roastLevel=roastLevel;
        this.milkIncluded=milkIncluded;
        this.sugarIncluded=sugarIncluded;
        this.iced=iced;
        this.originCountry=originCountry;
        this.flavorNotes=flavorNotes;
        this.caffeineLevel=caffeineLevel;
        this.servedTemperature=servedTemperature;
        this.cupType=cupType;
        this.calories=calories;
        this.preparationMethod=preparationMethod;
        this.topping=topping;
        this.brand=brand;
        this.coffeeStatus=coffeeStatus;
    }

    public void getCoffeeDetails(){

        System.out.println("------ Coffee Details ------");
        System.out.println("coffeeId : "+this.coffeeId);
        System.out.println("coffeeName : "+this.coffeeName);
        System.out.println("coffeeType : "+this.coffeeType);
        System.out.println("size : "+this.size);
        System.out.println("price : "+this.price);
        System.out.println("beanType : "+this.beanType);
        System.out.println("roastLevel : "+this.roastLevel);
        System.out.println("milkIncluded : "+this.milkIncluded);
        System.out.println("sugarIncluded : "+this.sugarIncluded);
        System.out.println("iced : "+this.iced);
        System.out.println("originCountry : "+this.originCountry);
        System.out.println("flavorNotes : "+this.flavorNotes);
        System.out.println("caffeineLevel : "+this.caffeineLevel);
        System.out.println("servedTemperature : "+this.servedTemperature);
        System.out.println("cupType : "+this.cupType);
        System.out.println("calories : "+this.calories);
        System.out.println("preparationMethod : "+this.preparationMethod);
        System.out.println("topping : "+this.topping);
        System.out.println("brand : "+this.brand);
        System.out.println("coffeeStatus : "+this.coffeeStatus);
    }
}