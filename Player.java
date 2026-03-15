class Player {

    int playerId;
    String playerName;
    int jerseyNumber;
    String role;
    String battingStyle;
    String bowlingStyle;
    String nationality;
    int age;
    int matchesPlayed;
    int runsScored;
    int wicketsTaken;
    double battingAverage;
    double bowlingAverage;
    int highestScore;
    int totalCatches;
    boolean isCaptain;
    boolean isWicketKeeper;
    String teamName;
    double auctionPrice;
    String debutYear;

    public void getPlayerDetails(){

        System.out.println("-------");
        System.out.println("The Player details : ");
        System.out.println("The playerName : "+this.playerName);
        System.out.println("The jerseyNumber : "+this.jerseyNumber);
        System.out.println("The role : "+this.role);
        System.out.println("The battingStyle : "+this.battingStyle);
        System.out.println("The bowlingStyle : "+this.bowlingStyle);
        System.out.println("The nationality : "+this.nationality);
        System.out.println("The age : "+this.age);
        System.out.println("The matchesPlayed : "+this.matchesPlayed);
        System.out.println("The runsScored : "+this.runsScored);
        System.out.println("The wicketsTaken : "+this.wicketsTaken);
        System.out.println("The battingAverage : "+this.battingAverage);
        System.out.println("The bowlingAverage : "+this.bowlingAverage);
        System.out.println("The highestScore : "+this.highestScore);
        System.out.println("The totalCatches : "+this.totalCatches);
        System.out.println("The isCaptain : "+this.isCaptain);
        System.out.println("The isWicketKeeper : "+this.isWicketKeeper);
        System.out.println("The teamName : "+this.teamName);
        System.out.println("The auctionPrice : "+this.auctionPrice);
        System.out.println("The debutYear : "+this.debutYear);
    }
}