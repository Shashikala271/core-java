class Ipl {

    int leagueId;
    String leagueName;
    String organizer;
    String country;
    int totalTeams;
    int totalMatches;
    int seasonYear;
    String sponsor;
    String hostCity;
    String startDate;
    String endDate;
    boolean hasDRS;
    boolean hasThirdUmpire;
    boolean hasStrategicTimeout;
    boolean isInternational;
    String chairman;
    int foundedYear;
    String officialWebsite;
    double prizeMoney;
    String status;

    Player player;

    public Ipl(int leagueId,String leagueName,String organizer,String country,
    int totalTeams,int totalMatches,int seasonYear,String sponsor,
    String hostCity,String startDate,String endDate,boolean hasDRS,
    boolean hasThirdUmpire,boolean hasStrategicTimeout,boolean isInternational,
    String chairman,int foundedYear,String officialWebsite,
    double prizeMoney,String status,Player player){

        this.leagueId=leagueId;
        this.leagueName=leagueName;
        this.organizer=organizer;
        this.country=country;
        this.totalTeams=totalTeams;
        this.totalMatches=totalMatches;
        this.seasonYear=seasonYear;
        this.sponsor=sponsor;
        this.hostCity=hostCity;
        this.startDate=startDate;
        this.endDate=endDate;
        this.hasDRS=hasDRS;
        this.hasThirdUmpire=hasThirdUmpire;
        this.hasStrategicTimeout=hasStrategicTimeout;
        this.isInternational=isInternational;
        this.chairman=chairman;
        this.foundedYear=foundedYear;
        this.officialWebsite=officialWebsite;
        this.prizeMoney=prizeMoney;
        this.status=status;
        this.player=player;
    }

    public void getIplDetails(){

        System.out.println("------");
        System.out.println("IPL Details");
        System.out.println("leagueId : "+this.leagueId);
        System.out.println("leagueName : "+this.leagueName);
        System.out.println("organizer : "+this.organizer);
        System.out.println("country : "+this.country);
        System.out.println("totalTeams : "+this.totalTeams);
        System.out.println("totalMatches : "+this.totalMatches);
        System.out.println("seasonYear : "+this.seasonYear);
        System.out.println("sponsor : "+this.sponsor);
        System.out.println("hostCity : "+this.hostCity);
        System.out.println("startDate : "+this.startDate);
        System.out.println("endDate : "+this.endDate);
        System.out.println("hasDRS : "+this.hasDRS);
        System.out.println("hasThirdUmpire : "+this.hasThirdUmpire);
        System.out.println("hasStrategicTimeout : "+this.hasStrategicTimeout);
        System.out.println("isInternational : "+this.isInternational);
        System.out.println("chairman : "+this.chairman);
        System.out.println("foundedYear : "+this.foundedYear);
        System.out.println("officialWebsite : "+this.officialWebsite);
        System.out.println("prizeMoney : "+this.prizeMoney);
        System.out.println("status : "+this.status);

        player.getPlayerDetails();
    }
}