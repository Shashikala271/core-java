class Policy {

    int policyId;
    String policyName;
    String policyType;
    String department;
    String launchDate;
    String targetGroup;
    double budget;
    int durationYears;
    boolean nationwide;
    boolean stateLevel;
    boolean subsidyAvailable;
    String ministerName;
    String objective;
    String implementationAgency;
    int beneficiaries;
    int rating;
    String policyCategory;
    String policyImpact;
    String country;
    String policyStatus;

    public Policy(int policyId,String policyName,String policyType,
    String department,String launchDate,String targetGroup,
    double budget,int durationYears,boolean nationwide,
    boolean stateLevel,boolean subsidyAvailable,String ministerName,
    String objective,String implementationAgency,int beneficiaries,
    int rating,String policyCategory,String policyImpact,
    String country,String policyStatus){

        this.policyId=policyId;
        this.policyName=policyName;
        this.policyType=policyType;
        this.department=department;
        this.launchDate=launchDate;
        this.targetGroup=targetGroup;
        this.budget=budget;
        this.durationYears=durationYears;
        this.nationwide=nationwide;
        this.stateLevel=stateLevel;
        this.subsidyAvailable=subsidyAvailable;
        this.ministerName=ministerName;
        this.objective=objective;
        this.implementationAgency=implementationAgency;
        this.beneficiaries=beneficiaries;
        this.rating=rating;
        this.policyCategory=policyCategory;
        this.policyImpact=policyImpact;
        this.country=country;
        this.policyStatus=policyStatus;
    }

    public void getPolicyDetails(){

        System.out.println("------ Policy Details ------");
        System.out.println("policyId : "+this.policyId);
        System.out.println("policyName : "+this.policyName);
        System.out.println("policyType : "+this.policyType);
        System.out.println("department : "+this.department);
        System.out.println("launchDate : "+this.launchDate);
        System.out.println("targetGroup : "+this.targetGroup);
        System.out.println("budget : "+this.budget);
        System.out.println("durationYears : "+this.durationYears);
        System.out.println("nationwide : "+this.nationwide);
        System.out.println("stateLevel : "+this.stateLevel);
        System.out.println("subsidyAvailable : "+this.subsidyAvailable);
        System.out.println("ministerName : "+this.ministerName);
        System.out.println("objective : "+this.objective);
        System.out.println("implementationAgency : "+this.implementationAgency);
        System.out.println("beneficiaries : "+this.beneficiaries);
        System.out.println("rating : "+this.rating);
        System.out.println("policyCategory : "+this.policyCategory);
        System.out.println("policyImpact : "+this.policyImpact);
        System.out.println("country : "+this.country);
        System.out.println("policyStatus : "+this.policyStatus);
    }
}