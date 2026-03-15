class Ipl {

    int teamId;
    String teamName;
    String city;
    String homeGround;
    String ownerName;
    String captainName;
    String coachName;
    int totalPlayers;
    int championshipsWon;
    int matchesPlayed;
    int matchesWon;
    int matchesLost;
    String teamColor;
    String sponsorName;
    int establishedYear;
    boolean hasInternationalPlayers;
    boolean hasTrophy;
    String teamManager;
    double teamValue;
    String leagueName;
	Player player;

    public void getIplDetails(){

        System.out.println("-------");
        System.out.println("The IPL Team details : ");
        System.out.println("The teamName : "+this.teamName);
        System.out.println("The city : "+this.city);
        System.out.println("The homeGround : "+this.homeGround);
        System.out.println("The ownerName : "+this.ownerName);
        System.out.println("The captainName : "+this.captainName);
        System.out.println("The coachName : "+this.coachName);
        System.out.println("The totalPlayers : "+this.totalPlayers);
        System.out.println("The championshipsWon : "+this.championshipsWon);
        System.out.println("The matchesPlayed : "+this.matchesPlayed);
        System.out.println("The matchesWon : "+this.matchesWon);
        System.out.println("The matchesLost : "+this.matchesLost);
        System.out.println("The teamColor : "+this.teamColor);
        System.out.println("The sponsorName : "+this.sponsorName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The hasInternationalPlayers : "+this.hasInternationalPlayers);
        System.out.println("The hasTrophy : "+this.hasTrophy);
        System.out.println("The teamManager : "+this.teamManager);
        System.out.println("The teamValue : "+this.teamValue);
        System.out.println("The leagueName : "+this.leagueName);
		player.getPlayerDetails();
		
    }
}