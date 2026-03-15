class Casino {

    int gameId;
    String gameName;
    String gameType;
    String dealerName;
    int tableNumber;
    int maxPlayers;
    int minBet;
    int maxBet;
    boolean isVIPTable;
    boolean isAvailable;
    String gameCategory;
    String casinoName;
    String location;
    String operatingTime;
    int popularityRank;
    String prizeType;
    double jackpotAmount;
    boolean hasOnlineVersion;
    String rulesVersion;
    String gameStatus;

    public void getCasinoDetails(){

        System.out.println("-------");
        System.out.println("The Casino Game details : ");
        System.out.println("The gameName : "+this.gameName);
        System.out.println("The gameType : "+this.gameType);
        System.out.println("The dealerName : "+this.dealerName);
        System.out.println("The tableNumber : "+this.tableNumber);
        System.out.println("The maxPlayers : "+this.maxPlayers);
        System.out.println("The minBet : "+this.minBet);
        System.out.println("The maxBet : "+this.maxBet);
        System.out.println("The isVIPTable : "+this.isVIPTable);
        System.out.println("The isAvailable : "+this.isAvailable);
        System.out.println("The gameCategory : "+this.gameCategory);
        System.out.println("The casinoName : "+this.casinoName);
        System.out.println("The location : "+this.location);
        System.out.println("The operatingTime : "+this.operatingTime);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The prizeType : "+this.prizeType);
        System.out.println("The jackpotAmount : "+this.jackpotAmount);
        System.out.println("The hasOnlineVersion : "+this.hasOnlineVersion);
        System.out.println("The rulesVersion : "+this.rulesVersion);
        System.out.println("The gameStatus : "+this.gameStatus);
    }
}