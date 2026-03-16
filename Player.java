class Player {

    int playerId;
    String playerName;
    String teamName;
    String role;
    String country;
    int age;
    int matchesPlayed;
    int runs;
    int wickets;
    double strikeRate;
    double battingAverage;
    boolean isCaptain;
    boolean isWicketKeeper;
    String battingStyle;
    String bowlingStyle;
    int jerseyNumber;
    String debutYear;
    String highestScore;
    int catches;
    String status;

    public Player(int playerId,String playerName,String teamName,String role,
    String country,int age,int matchesPlayed,int runs,int wickets,
    double strikeRate,double battingAverage,boolean isCaptain,
    boolean isWicketKeeper,String battingStyle,String bowlingStyle,
    int jerseyNumber,String debutYear,String highestScore,
    int catches,String status){

        this.playerId=playerId;
        this.playerName=playerName;
        this.teamName=teamName;
        this.role=role;
        this.country=country;
        this.age=age;
        this.matchesPlayed=matchesPlayed;
        this.runs=runs;
        this.wickets=wickets;
        this.strikeRate=strikeRate;
        this.battingAverage=battingAverage;
        this.isCaptain=isCaptain;
        this.isWicketKeeper=isWicketKeeper;
        this.battingStyle=battingStyle;
        this.bowlingStyle=bowlingStyle;
        this.jerseyNumber=jerseyNumber;
        this.debutYear=debutYear;
        this.highestScore=highestScore;
        this.catches=catches;
        this.status=status;
    }

    public void getPlayerDetails(){

        System.out.println("------");
        System.out.println("Player Details");
        System.out.println("playerId : "+this.playerId);
        System.out.println("playerName : "+this.playerName);
        System.out.println("teamName : "+this.teamName);
        System.out.println("role : "+this.role);
        System.out.println("country : "+this.country);
        System.out.println("age : "+this.age);
        System.out.println("matchesPlayed : "+this.matchesPlayed);
        System.out.println("runs : "+this.runs);
        System.out.println("wickets : "+this.wickets);
        System.out.println("strikeRate : "+this.strikeRate);
        System.out.println("battingAverage : "+this.battingAverage);
        System.out.println("isCaptain : "+this.isCaptain);
        System.out.println("isWicketKeeper : "+this.isWicketKeeper);
        System.out.println("battingStyle : "+this.battingStyle);
        System.out.println("bowlingStyle : "+this.bowlingStyle);
        System.out.println("jerseyNumber : "+this.jerseyNumber);
        System.out.println("debutYear : "+this.debutYear);
        System.out.println("highestScore : "+this.highestScore);
        System.out.println("catches : "+this.catches);
        System.out.println("status : "+this.status);
    }
}