class Government {

    int governmentId;
    String governmentName;
    String headOfState;
    String capital;
    String country;
    int establishedYear;
    int totalMinistries;
    int totalEmployees;
    double annualBudget;
    String primeMinister;
    boolean democracy;
    boolean federalSystem;
    boolean welfarePrograms;
    boolean digitalServices;
    String officialWebsite;
    String contactEmail;
    int population;
    int rating;
    String governanceType;
    String governmentStatus;

    Policy policy;

    public Government(int governmentId,String governmentName,
    String headOfState,String capital,String country,
    int establishedYear,int totalMinistries,int totalEmployees,
    double annualBudget,String primeMinister,boolean democracy,
    boolean federalSystem,boolean welfarePrograms,
    boolean digitalServices,String officialWebsite,
    String contactEmail,int population,int rating,
    String governanceType,String governmentStatus,
    Policy policy){

        this.governmentId=governmentId;
        this.governmentName=governmentName;
        this.headOfState=headOfState;
        this.capital=capital;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalMinistries=totalMinistries;
        this.totalEmployees=totalEmployees;
        this.annualBudget=annualBudget;
        this.primeMinister=primeMinister;
        this.democracy=democracy;
        this.federalSystem=federalSystem;
        this.welfarePrograms=welfarePrograms;
        this.digitalServices=digitalServices;
        this.officialWebsite=officialWebsite;
        this.contactEmail=contactEmail;
        this.population=population;
        this.rating=rating;
        this.governanceType=governanceType;
        this.governmentStatus=governmentStatus;
        this.policy=policy;
    }

    public void getGovernmentDetails(){

        System.out.println("------ Government Details ------");
        System.out.println("governmentId : "+this.governmentId);
        System.out.println("governmentName : "+this.governmentName);
        System.out.println("headOfState : "+this.headOfState);
        System.out.println("capital : "+this.capital);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalMinistries : "+this.totalMinistries);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("annualBudget : "+this.annualBudget);
        System.out.println("primeMinister : "+this.primeMinister);
        System.out.println("democracy : "+this.democracy);
        System.out.println("federalSystem : "+this.federalSystem);
        System.out.println("welfarePrograms : "+this.welfarePrograms);
        System.out.println("digitalServices : "+this.digitalServices);
        System.out.println("officialWebsite : "+this.officialWebsite);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("population : "+this.population);
        System.out.println("rating : "+this.rating);
        System.out.println("governanceType : "+this.governanceType);
        System.out.println("governmentStatus : "+this.governmentStatus);

        policy.getPolicyDetails();
    }
}