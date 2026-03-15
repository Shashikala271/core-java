class BigDaddyCasinoRunner {

    public static void main(String[] casinoinfo) {

        BigDaddy bigDaddy = new BigDaddy();

        bigDaddy.casinoId = 1;
        bigDaddy.casinoName = "Big Daddy Casino";
        bigDaddy.location = "Mandovi River";
        bigDaddy.city = "Goa";
        bigDaddy.state = "Goa";
        bigDaddy.country = "India";
        bigDaddy.totalFloors = 3;
        bigDaddy.totalGames = 50;
        bigDaddy.totalTables = 100;
        bigDaddy.totalEmployees = 200;
        bigDaddy.openingTime = "6 PM";
        bigDaddy.closingTime = "6 AM";
        bigDaddy.hasRestaurant = true;
        bigDaddy.hasBar = true;
        bigDaddy.hasLiveMusic = true;
        bigDaddy.hasVIPRoom = true;
        bigDaddy.ownerName = "Delta Corp";
        bigDaddy.establishedYear = 2015;
        bigDaddy.contactNumber = "9876543210";
        bigDaddy.annualRevenue = 50000000;

        


        Casino casino = new Casino();
        bigDaddy.casino=casino;
        casino.gameId = 101;
        casino.gameName = "Poker";
        casino.gameType = "Card Game";
        casino.dealerName = "John";
        casino.tableNumber = 10;
        casino.maxPlayers = 6;
        casino.minBet = 500;
        casino.maxBet = 50000;
        casino.isVIPTable = false;
        casino.isAvailable = true;
        casino.gameCategory = "Strategy";
        casino.casinoName = "Big Daddy Casino";
        casino.location = "Goa";
        casino.operatingTime = "24 Hours";
        casino.popularityRank = 1;
        casino.prizeType = "Cash";
        casino.jackpotAmount = 1000000;
        casino.hasOnlineVersion = true;
        casino.rulesVersion = "Standard";
        casino.gameStatus = "Active";

        bigDaddy.getBigDaddyDetails();
    }
}