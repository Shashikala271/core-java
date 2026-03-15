class IplPlayerRunner {

    public static void main(String[] playerinfo) {

        Ipl ipl = new Ipl();

        ipl.teamId = 1;
        ipl.teamName = "Royal Challengers Bangalore";
        ipl.city = "Bangalore";
        ipl.homeGround = "M Chinnaswamy Stadium";
        ipl.ownerName = "United Spirits";
        ipl.captainName = "Faf du Plessis";
        ipl.coachName = "Andy Flower";
        ipl.totalPlayers = 25;
        ipl.championshipsWon = 0;
        ipl.matchesPlayed = 250;
        ipl.matchesWon = 120;
        ipl.matchesLost = 130;
        ipl.teamColor = "Red and Gold";
        ipl.sponsorName = "Qatar Airways";
        ipl.establishedYear = 2008;
        ipl.hasInternationalPlayers = true;
        ipl.hasTrophy = false;
        ipl.teamManager = "Mike Hesson";
        ipl.teamValue = 900000000;
        ipl.leagueName = "Indian Premier League";

        


        Player player = new Player();
        ipl.player=player;
        player.playerId = 18;
        player.playerName = "Virat Kohli";
        player.jerseyNumber = 18;
        player.role = "Batsman";
        player.battingStyle = "Right-hand bat";
        player.bowlingStyle = "Right-arm medium";
        player.nationality = "India";
        player.age = 35;
        player.matchesPlayed = 250;
        player.runsScored = 8000;
        player.wicketsTaken = 4;
        player.battingAverage = 38.5;
        player.bowlingAverage = 45.2;
        player.highestScore = 113;
        player.totalCatches = 100;
        player.isCaptain = false;
        player.isWicketKeeper = false;
        player.teamName = "RCB";
        player.auctionPrice = 170000000;
        player.debutYear = "2008";

       ipl.getIplDetails();
    }
}