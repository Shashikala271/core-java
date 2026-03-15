class WonderlaLazyPoolRunner {

    public static void main(String[] poolinfo) {

        Wonderla wonderla = new Wonderla();

        wonderla.parkId = 1;
        wonderla.parkName = "Wonderla Amusement Park";
        wonderla.location = "Mysore Road";
        wonderla.city = "Bangalore";
        wonderla.state = "Karnataka";
        wonderla.country = "India";
        wonderla.totalRides = 60;
        wonderla.totalPools = 10;
        wonderla.dailyVisitors = 5000;
        wonderla.openingTime = "11 AM";
        wonderla.closingTime = "6 PM";
        wonderla.hasWaterRides = true;
        wonderla.hasDryRides = true;
        wonderla.hasFoodCourt = true;
        wonderla.hasLockerFacility = true;
        wonderla.parkManager = "Rakesh";
        wonderla.establishedYear = 2005;
        wonderla.contactNumber = "9876543210";
        wonderla.ticketPrice = 1500;
        wonderla.annualRevenue = 200000000;

        


        LazyPool pool = new LazyPool();
        wonderla.pool=pool;
        pool.poolId = 101;
        pool.poolName = "Lazy River Pool";
        pool.poolType = "Water Ride";
        pool.poolLength = 300;
        pool.poolWidth = 20;
        pool.poolDepth = 1.2;
        pool.maxCapacity = 200;
        pool.waterTemperature = "25°C";
        pool.hasWaveSystem = false;
        pool.hasLifeGuard = true;
        pool.hasMusicSystem = true;
        pool.poolLocation = "Water Zone";
        pool.openingTime = "11 AM";
        pool.closingTime = "5:30 PM";
        pool.maintenanceSchedule = "Weekly";
        pool.waterSource = "Filtered Water";
        pool.isHeated = false;
        pool.safetyLevel = "High";
        pool.popularityRank = 1;
        pool.poolStatus = "Open";

        wonderla.getWonderlaDetails();
    }
}