class Government {

    int governmentId;
    String governmentName;
    String country;
    String primeMinister;
    String president;
    int establishedYear;
    String capitalCity;
    int totalMinistries;
    int totalEmployees;
    String rulingParty;
    boolean democraticSystem;
    boolean federalSystem;
    boolean parliamentSystem;
    boolean electionConducted;
    String officialLanguage;
    String nationalCurrency;
    int population;
    double annualBudget;
    String headquarters;
    String governmentStatus;
	Policy policy;

    public void getGovernmentDetails(){

        System.out.println("-------");
        System.out.println("The Government details : ");
        System.out.println("The governmentName : "+this.governmentName);
        System.out.println("The country : "+this.country);
        System.out.println("The primeMinister : "+this.primeMinister);
        System.out.println("The president : "+this.president);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The capitalCity : "+this.capitalCity);
        System.out.println("The totalMinistries : "+this.totalMinistries);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The rulingParty : "+this.rulingParty);
        System.out.println("The democraticSystem : "+this.democraticSystem);
        System.out.println("The federalSystem : "+this.federalSystem);
        System.out.println("The parliamentSystem : "+this.parliamentSystem);
        System.out.println("The electionConducted : "+this.electionConducted);
        System.out.println("The officialLanguage : "+this.officialLanguage);
        System.out.println("The nationalCurrency : "+this.nationalCurrency);
        System.out.println("The population : "+this.population);
        System.out.println("The annualBudget : "+this.annualBudget);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The governmentStatus : "+this.governmentStatus);
		policy.getPolicyDetails();
    }
}