class Franchise {

    int franchiseId;
    String franchiseName;
    String ownerName;
    String country;
    String headquarters;
    int establishedYear;
    int championshipsWon;
    int totalDrivers;
    int totalCars;
    String teamPrincipal;
    boolean hybridEngine;
    boolean turboEngine;
    boolean pitCrewAvailable;
    String engineSupplier;
    double teamValue;
    int totalSponsors;
    String mainSponsor;
    int totalWins;
    String carModel;
    String franchiseStatus;

    public Franchise(int franchiseId,String franchiseName,String ownerName,
    String country,String headquarters,int establishedYear,
    int championshipsWon,int totalDrivers,int totalCars,
    String teamPrincipal,boolean hybridEngine,boolean turboEngine,
    boolean pitCrewAvailable,String engineSupplier,double teamValue,
    int totalSponsors,String mainSponsor,int totalWins,
    String carModel,String franchiseStatus){

        this.franchiseId=franchiseId;
        this.franchiseName=franchiseName;
        this.ownerName=ownerName;
        this.country=country;
        this.headquarters=headquarters;
        this.establishedYear=establishedYear;
        this.championshipsWon=championshipsWon;
        this.totalDrivers=totalDrivers;
        this.totalCars=totalCars;
        this.teamPrincipal=teamPrincipal;
        this.hybridEngine=hybridEngine;
        this.turboEngine=turboEngine;
        this.pitCrewAvailable=pitCrewAvailable;
        this.engineSupplier=engineSupplier;
        this.teamValue=teamValue;
        this.totalSponsors=totalSponsors;
        this.mainSponsor=mainSponsor;
        this.totalWins=totalWins;
        this.carModel=carModel;
        this.franchiseStatus=franchiseStatus;
    }

    public void getFranchiseDetails(){

        System.out.println("------ Franchise Details ------");
        System.out.println("franchiseId : "+this.franchiseId);
        System.out.println("franchiseName : "+this.franchiseName);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("country : "+this.country);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("championshipsWon : "+this.championshipsWon);
        System.out.println("totalDrivers : "+this.totalDrivers);
        System.out.println("totalCars : "+this.totalCars);
        System.out.println("teamPrincipal : "+this.teamPrincipal);
        System.out.println("hybridEngine : "+this.hybridEngine);
        System.out.println("turboEngine : "+this.turboEngine);
        System.out.println("pitCrewAvailable : "+this.pitCrewAvailable);
        System.out.println("engineSupplier : "+this.engineSupplier);
        System.out.println("teamValue : "+this.teamValue);
        System.out.println("totalSponsors : "+this.totalSponsors);
        System.out.println("mainSponsor : "+this.mainSponsor);
        System.out.println("totalWins : "+this.totalWins);
        System.out.println("carModel : "+this.carModel);
        System.out.println("franchiseStatus : "+this.franchiseStatus);
    }
}