class Formula1 {

    int leagueId;
    String leagueName;
    String governingBody;
    String headquarters;
    String country;
    int establishedYear;
    int totalTeams;
    int totalDrivers;
    int totalRaces;
    String currentChampion;
    boolean turboEngines;
    boolean hybridTechnology;
    boolean safetyCars;
    boolean pitStops;
    String officialWebsite;
    String broadcastPartner;
    int globalViewers;
    int rating;
    String raceCategory;
    String leagueStatus;

    Franchise franchise;

    public Formula1(int leagueId,String leagueName,String governingBody,
    String headquarters,String country,int establishedYear,
    int totalTeams,int totalDrivers,int totalRaces,
    String currentChampion,boolean turboEngines,
    boolean hybridTechnology,boolean safetyCars,
    boolean pitStops,String officialWebsite,
    String broadcastPartner,int globalViewers,
    int rating,String raceCategory,String leagueStatus,
    Franchise franchise){

        this.leagueId=leagueId;
        this.leagueName=leagueName;
        this.governingBody=governingBody;
        this.headquarters=headquarters;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalTeams=totalTeams;
        this.totalDrivers=totalDrivers;
        this.totalRaces=totalRaces;
        this.currentChampion=currentChampion;
        this.turboEngines=turboEngines;
        this.hybridTechnology=hybridTechnology;
        this.safetyCars=safetyCars;
        this.pitStops=pitStops;
        this.officialWebsite=officialWebsite;
        this.broadcastPartner=broadcastPartner;
        this.globalViewers=globalViewers;
        this.rating=rating;
        this.raceCategory=raceCategory;
        this.leagueStatus=leagueStatus;
        this.franchise=franchise;
    }

    public void getFormulaDetails(){

        System.out.println("------ Formula1 Details ------");
        System.out.println("leagueId : "+this.leagueId);
        System.out.println("leagueName : "+this.leagueName);
        System.out.println("governingBody : "+this.governingBody);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalTeams : "+this.totalTeams);
        System.out.println("totalDrivers : "+this.totalDrivers);
        System.out.println("totalRaces : "+this.totalRaces);
        System.out.println("currentChampion : "+this.currentChampion);
        System.out.println("turboEngines : "+this.turboEngines);
        System.out.println("hybridTechnology : "+this.hybridTechnology);
        System.out.println("safetyCars : "+this.safetyCars);
        System.out.println("pitStops : "+this.pitStops);
        System.out.println("officialWebsite : "+this.officialWebsite);
        System.out.println("broadcastPartner : "+this.broadcastPartner);
        System.out.println("globalViewers : "+this.globalViewers);
        System.out.println("rating : "+this.rating);
        System.out.println("raceCategory : "+this.raceCategory);
        System.out.println("leagueStatus : "+this.leagueStatus);

        franchise.getFranchiseDetails();
    }
}