class VVPuramFoodStreetRunner {

    public static void main(String[] food) {

        VVPuram area = new VVPuram();

        area.areaId = 1;
        area.areaName = "VV Puram";
        area.city = "Bangalore";
        area.state = "Karnataka";
        area.country = "India";
        area.famousFor = "Food Street";
        area.totalStalls = 40;
        area.totalVisitorsPerDay = 5000;
        area.nearestMetro = "Lalbagh Metro";
        area.nearestBusStop = "VV Puram Bus Stop";
        area.nightFoodStreet = true;
        area.vegetarianFoods = true;
        area.sweetShops = true;
        area.streetPerformances = false;
        area.peakSeason = "Winter";
        area.openingTime = "5 PM";
        area.closingTime = "11 PM";
        area.establishedYear = 1980;
        area.localAuthority = "BBMP";
        area.areaStatus = "Active";

        


        FoodStreet street = new FoodStreet();
         area.street=street;
        street.streetId = 101;
        street.streetName = "VV Puram Food Street";
        street.location = "Bangalore";
        street.totalFoodStalls = 40;
        street.famousDish = "Masala Dosa";
        street.popularSnack = "Gobi Manchurian";
        street.dessertSpecial = "Jalebi";
        street.beverageSpecial = "Badam Milk";
        street.vegetarianOnly = true;
        street.spicyFoods = true;
        street.sweetsAvailable = true;
        street.nightOpen = true;
        street.busiestDay = "Sunday";
        street.peakTime = "8 PM";
        street.averagePrice = 100;
        street.seatingCapacity = 150;
        street.cleanlinessRating = "Good";
        street.streetManager = "Ravi";
        street.popularityRank = 1;
        street.streetStatus = "Open";

        area.getVVPuramDetails();
    }
}