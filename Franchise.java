class Franchise {

    int franchiseId;
    String franchiseName;
    String ownerName;
    String sportType;
    String city;
    String country;
    int establishedYear;
    int championshipsWon;
    int totalPlayers;
    String homeStadium;
    int stadiumCapacity;
    double franchiseValue;
    String sponsorName;
    String coachName;
    String captainName;
    int matchesPlayed;
    int matchesWon;
    int matchesLost;
    String leagueName;
    boolean isActive;



public void getFranchiseDetails(){
	
	System.out.println("The Franchise details : ");
	System.out.println("The  franchiseId: "+this.franchiseId);
	System.out.println("The franchiseName : "+this.franchiseName);
	System.out.println("The franchiseValue : "+this.franchiseValue);
	System.out.println("The sportType : "+this.sportType);
	System.out.println("The city :"+this.city);
	System.out.println("The country :"+this.country);
	System.out.println("The establishedYear : "+this.establishedYear);
	System.out.println("The championshipsWon : "+this.championshipsWon);
	System.out.println("The totalPlayers : "+this.totalPlayers);
	System.out.println("The homeStadium : "+this.homeStadium);
	System.out.println("The stadiumCapacity : "+this.stadiumCapacity);
	System.out.println("The ownerName : "+this.ownerName);
	System.out.println("The sponsorName: "+this.sponsorName);
	System.out.println("The coachName : "+this.coachName);
	System.out.println("The captainName : "+this.captainName);
	System.out.println("The matchesPlayed : "+this.matchesPlayed);
	System.out.println("The matchesWon : "+this.matchesWon);
	System.out.println("The matchesLost : "+this.matchesLost);
	System.out.println("The leagueName : "+this.leagueName);
	System.out.println("isActive : "+this.isActive);
	
	
	
}
}