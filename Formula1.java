class Formula1 {

    int carNumber;
    String driverName;
    String teamName;
    String country;
    int championshipsWon;
    int racesParticipated;
    int racesWon;
    int polePositions;
    int fastestLaps;
    int totalPoints;
    double topSpeed;
    String engineManufacturer;
    String tyreSupplier;
    String carModel;
    int seasonYear;
    String teamPrincipal;
    boolean isChampion;
    int podiumFinishes;
    double lapRecordTime;
    String homeGrandPrix;
	Franchise franchise;
	
	public void getFormulaDetails(){
		
		System.out.println("----------------");
		System.out.println("The Formula1 details: ");
		System.out.println("The carNumber: "+this.carNumber);
		System.out.println("The driverName : "+this.driverName);
		System.out.println("The teamName: "+this.teamName);
		System.out.println("The country : "+this.country);
		System.out.println("The championshipsWon: "+this.championshipsWon);
		System.out.println("The racesParticipated : "+this.racesParticipated);
		System.out.println("The racesWon : "+this.racesWon);
		System.out.println("The polePositions : "+this.polePositions);
		System.out.println("The fastestLaps: "+this.fastestLaps);
		System.out.println("The totalPoints : "+this.totalPoints);
		System.out.println("The topSpeed : "+this.topSpeed);
		System.out.println("The engineManufacturer : "+this.engineManufacturer);
		System.out.println("The tyreSupplier : "+this.tyreSupplier);
		System.out.println("The carModel: "+this.carModel);
		System.out.println("The seasonYear : "+this.seasonYear);
		System.out.println("The teamPrincipal: "+this.teamPrincipal);
		System.out.println("isChampion : "+this.isChampion);
		System.out.println("podiumFinishes : "+this.podiumFinishes);
		System.out.println("lapRecordTime : "+this.lapRecordTime);
		System.out.println("homeGrandPrix : "+this.homeGrandPrix);
		
		franchise.getFranchiseDetails();
		
	}

}