class Cricket {

    String teamName;
    String captain;
    int players;
    String stadium;
    int overs;
    int wickets;
    int runs;
    String coach;
    String country;
    int ranking;
    boolean worldCupWinner;
    String sponsor;
    String jerseyColor;
    int matchesPlayed;
    int matchesWon;
    int matchesLost;
    int matchesDraw;
    String bestPlayer;
    int totalTrophies;
    String boardName;

    // Default Constructor
    Cricket() {
        System.out.println("Default Cricket Constructor invoked...");
    }

    // Parameterized Constructor
    Cricket(String teamName,String captain,int players,String stadium,int overs,int wickets,int runs,String coach,
            String country,int ranking,boolean worldCupWinner,String sponsor,String jerseyColor,
            int matchesPlayed,int matchesWon,int matchesLost,int matchesDraw,String bestPlayer,
            int totalTrophies,String boardName) {

        System.out.println("Parameterized Cricket Constructor invoked...");

        this.teamName = teamName;
        this.captain = captain;
        this.players = players;
        this.stadium = stadium;
        this.overs = overs;
        this.wickets = wickets;
        this.runs = runs;
        this.coach = coach;
        this.country = country;
        this.ranking = ranking;
        this.worldCupWinner = worldCupWinner;
        this.sponsor = sponsor;
        this.jerseyColor = jerseyColor;
        this.matchesPlayed = matchesPlayed;
        this.matchesWon = matchesWon;
        this.matchesLost = matchesLost;
        this.matchesDraw = matchesDraw;
        this.bestPlayer = bestPlayer;
        this.totalTrophies = totalTrophies;
        this.boardName = boardName;
    }
}