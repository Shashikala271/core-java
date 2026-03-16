class Company {

    int companyId;
    String companyName;
    String founderName;
    String industryType;
    String headquarters;
    String country;
    int totalEmployees;
    int establishedYear;
    double annualRevenue;
    String ceoName;
    boolean hasGlobalBranches;
    boolean hasResearchDepartment;
    boolean providesInternships;
    boolean listedInStockMarket;
    String website;
    String contactEmail;
    int totalDepartments;
    int ongoingProjects;
    int completedProjects;
    String companyStatus;

    Project project;

    public Company(int companyId,String companyName,String founderName,
    String industryType,String headquarters,String country,
    int totalEmployees,int establishedYear,double annualRevenue,
    String ceoName,boolean hasGlobalBranches,
    boolean hasResearchDepartment,boolean providesInternships,
    boolean listedInStockMarket,String website,String contactEmail,
    int totalDepartments,int ongoingProjects,int completedProjects,
    String companyStatus,Project project){

        this.companyId=companyId;
        this.companyName=companyName;
        this.founderName=founderName;
        this.industryType=industryType;
        this.headquarters=headquarters;
        this.country=country;
        this.totalEmployees=totalEmployees;
        this.establishedYear=establishedYear;
        this.annualRevenue=annualRevenue;
        this.ceoName=ceoName;
        this.hasGlobalBranches=hasGlobalBranches;
        this.hasResearchDepartment=hasResearchDepartment;
        this.providesInternships=providesInternships;
        this.listedInStockMarket=listedInStockMarket;
        this.website=website;
        this.contactEmail=contactEmail;
        this.totalDepartments=totalDepartments;
        this.ongoingProjects=ongoingProjects;
        this.completedProjects=completedProjects;
        this.companyStatus=companyStatus;
        this.project=project;
    }

    public void getCompanyDetails(){

        System.out.println("------");
        System.out.println("Company Details");
        System.out.println("companyId : "+this.companyId);
        System.out.println("companyName : "+this.companyName);
        System.out.println("founderName : "+this.founderName);
        System.out.println("industryType : "+this.industryType);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("ceoName : "+this.ceoName);
        System.out.println("hasGlobalBranches : "+this.hasGlobalBranches);
        System.out.println("hasResearchDepartment : "+this.hasResearchDepartment);
        System.out.println("providesInternships : "+this.providesInternships);
        System.out.println("listedInStockMarket : "+this.listedInStockMarket);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("totalDepartments : "+this.totalDepartments);
        System.out.println("ongoingProjects : "+this.ongoingProjects);
        System.out.println("completedProjects : "+this.completedProjects);
        System.out.println("companyStatus : "+this.companyStatus);

        project.getProjectDetails();
    }
}