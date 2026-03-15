class CCDCoffeeRunner {

    public static void main(String[] coff) {

        CCD cafe = new CCD();

        cafe.cafeId = 1;
        cafe.cafeName = "Cafe Coffee Day";
        cafe.founderName = "V.G. Siddhartha";
        cafe.establishedYear = 1996;
        cafe.headquarters = "Bangalore";
        cafe.country = "India";
        cafe.totalOutlets = 1500;
        cafe.totalEmployees = 20000;
        cafe.ceoName = "Malavika Hegde";
        cafe.mainProduct = "Coffee";
        cafe.dineInAvailable = true;
        cafe.takeawayAvailable = true;
        cafe.wifiAvailable = true;
        cafe.onlineOrder = true;
        cafe.openingTime = "8 AM";
        cafe.closingTime = "11 PM";
        cafe.annualRevenue = 100000000;
        cafe.popularDrink = "Cappuccino";
        cafe.contactNumber = "1800-123-456";
        cafe.cafeStatus = "Active";

        


        Coffee coffee = new Coffee();
         cafe.coffee=coffee;
        coffee.coffeeId = 101;
        coffee.coffeeName = "Cappuccino";
        coffee.coffeeType = "Espresso Based";
        coffee.beanType = "Arabica";
        coffee.originCountry = "Brazil";
        coffee.roastingLevel = "Medium";
        coffee.flavor = "Rich and Creamy";
        coffee.servingStyle = "Hot";
        coffee.hotCoffee = true;
        coffee.coldCoffee = false;
        coffee.milkAdded = true;
        coffee.sugarAdded = true;
        coffee.price = 180;
        coffee.caffeineLevel = 80;
        coffee.calories = 120;
        coffee.cupSize = "Medium";
        coffee.brandName = "CCD";
        coffee.popularityRank = 1;
        coffee.preparationMethod = "Espresso Machine";
        coffee.coffeeStatus = "Available";

        cafe.getCCDDetails();
    }
}