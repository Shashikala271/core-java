class Formula1Runner{
public static void main(String[] formulainfo){
	
Formula1 formula=new Formula1();
formula.carNumber=234;
formula.driverName="Ram";
formula.teamName="Rockers";
    formula. country="India";
    formula. championshipsWon=3;
    formula. racesParticipated=5;
    formula. racesWon=3;
    formula. polePositions=5;
    formula. fastestLaps=4;
    formula. totalPoints=10;
    formula. topSpeed=90.00;
    formula. engineManufacturer="Company";
    formula. tyreSupplier="Tata";
    formula. carModel="Modern";
    formula. seasonYear=10;
    formula. teamPrincipal="Sharma";
    formula. isChampion=true;
    formula. podiumFinishes=8;
    formula. lapRecordTime=90.00;
    formula. homeGrandPrix="decor";
	
Franchise franchise = new Franchise();
formula.franchise=franchise;
franchise.franchiseId=65141;
franchise.franchiseName="form";
franchise.ownerName="ram";
franchise.sportType="OutDoor";
franchise.city="Goa";
franchise.country="India";
franchise. establishedYear=2020;
franchise.championshipsWon=4;
franchise.totalPlayers=10;
franchise. homeStadium="Chennai";
franchise.stadiumCapacity=2000;
franchise.franchiseValue=20.20;
franchise. sponsorName="Raj";
franchise.coachName="ramesh";
franchise. captainName="Rahul";
franchise. matchesPlayed=7;
franchise. matchesWon=6;
franchise. matchesLost=1;
franchise.leagueName="Rock";
franchise.isActive=true;
	
	//formula.franchise=franchise;
	
	formula.getFormulaDetails();
}

}