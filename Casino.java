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

    public Casino(int gameId,String gameName,String gameType,String dealerName,int tableNumber,
    int maxPlayers,int minBet,int maxBet,boolean isVIPTable,boolean isAvailable,
    String gameCategory,String casinoName,String location,String operatingTime,
    int popularityRank,String prizeType,double jackpotAmount,boolean hasOnlineVersion,
    String rulesVersion,String gameStatus){

        this.gameId=gameId;
        this.gameName=gameName;
        this.gameType=gameType;
        this.dealerName=dealerName;
        this.tableNumber=tableNumber;
        this.maxPlayers=maxPlayers;
        this.minBet=minBet;
        this.maxBet=maxBet;
        this.isVIPTable=isVIPTable;
        this.isAvailable=isAvailable;
        this.gameCategory=gameCategory;
        this.casinoName=casinoName;
        this.location=location;
        this.operatingTime=operatingTime;
        this.popularityRank=popularityRank;
        this.prizeType=prizeType;
        this.jackpotAmount=jackpotAmount;
        this.hasOnlineVersion=hasOnlineVersion;
        this.rulesVersion=rulesVersion;
        this.gameStatus=gameStatus;
    }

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