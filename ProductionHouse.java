class ProductionHouse {

    int productionId;
    String productionName;
    String founderName;
    String headquarters;
    String country;
    int establishedYear;
    int totalEmployees;
    int totalMoviesProduced;
    double annualRevenue;
    String ceoName;
    boolean producesWebSeries;
    boolean producesTVShows;
    boolean producesAdvertisements;
    boolean hasInternationalProjects;
    String website;
    String contactEmail;
    int numberOfStudios;
    String distributionPartner;
    int awardsWon;
    String productionStatus;

    Movie movie;

    public ProductionHouse(int productionId,String productionName,
    String founderName,String headquarters,String country,
    int establishedYear,int totalEmployees,int totalMoviesProduced,
    double annualRevenue,String ceoName,boolean producesWebSeries,
    boolean producesTVShows,boolean producesAdvertisements,
    boolean hasInternationalProjects,String website,String contactEmail,
    int numberOfStudios,String distributionPartner,int awardsWon,
    String productionStatus,Movie movie){

        this.productionId=productionId;
        this.productionName=productionName;
        this.founderName=founderName;
        this.headquarters=headquarters;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalEmployees=totalEmployees;
        this.totalMoviesProduced=totalMoviesProduced;
        this.annualRevenue=annualRevenue;
        this.ceoName=ceoName;
        this.producesWebSeries=producesWebSeries;
        this.producesTVShows=producesTVShows;
        this.producesAdvertisements=producesAdvertisements;
        this.hasInternationalProjects=hasInternationalProjects;
        this.website=website;
        this.contactEmail=contactEmail;
        this.numberOfStudios=numberOfStudios;
        this.distributionPartner=distributionPartner;
        this.awardsWon=awardsWon;
        this.productionStatus=productionStatus;
        this.movie=movie;
    }

    public void getProductionHouseDetails(){

        System.out.println("------");
        System.out.println("Production House Details");
        System.out.println("productionId : "+this.productionId);
        System.out.println("productionName : "+this.productionName);
        System.out.println("founderName : "+this.founderName);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("totalMoviesProduced : "+this.totalMoviesProduced);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("ceoName : "+this.ceoName);
        System.out.println("producesWebSeries : "+this.producesWebSeries);
        System.out.println("producesTVShows : "+this.producesTVShows);
        System.out.println("producesAdvertisements : "+this.producesAdvertisements);
        System.out.println("hasInternationalProjects : "+this.hasInternationalProjects);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("numberOfStudios : "+this.numberOfStudios);
        System.out.println("distributionPartner : "+this.distributionPartner);
        System.out.println("awardsWon : "+this.awardsWon);
        System.out.println("productionStatus : "+this.productionStatus);

        movie.getMovieDetails();
    }
}