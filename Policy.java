class Policy {

    int policyId;
    String policyName;
    String policyType;
    String department;
    String introducedBy;
    int introducedYear;
    String targetSector;
    String beneficiaryGroup;
    double budgetAllocated;
    int durationYears;
    boolean nationwidePolicy;
    boolean statePolicy;
    boolean subsidyProvided;
    boolean loanFacility;
    String eligibilityCriteria;
    String applicationMode;
    String approvalAuthority;
    int popularityRank;
    String policyDescription;
    String policyStatus;

    public void getPolicyDetails(){

        System.out.println("-------");
        System.out.println("The Policy details : ");
        System.out.println("The policyName : "+this.policyName);
        System.out.println("The policyType : "+this.policyType);
        System.out.println("The department : "+this.department);
        System.out.println("The introducedBy : "+this.introducedBy);
        System.out.println("The introducedYear : "+this.introducedYear);
        System.out.println("The targetSector : "+this.targetSector);
        System.out.println("The beneficiaryGroup : "+this.beneficiaryGroup);
        System.out.println("The budgetAllocated : "+this.budgetAllocated);
        System.out.println("The durationYears : "+this.durationYears);
        System.out.println("The nationwidePolicy : "+this.nationwidePolicy);
        System.out.println("The statePolicy : "+this.statePolicy);
        System.out.println("The subsidyProvided : "+this.subsidyProvided);
        System.out.println("The loanFacility : "+this.loanFacility);
        System.out.println("The eligibilityCriteria : "+this.eligibilityCriteria);
        System.out.println("The applicationMode : "+this.applicationMode);
        System.out.println("The approvalAuthority : "+this.approvalAuthority);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The policyDescription : "+this.policyDescription);
        System.out.println("The policyStatus : "+this.policyStatus);
    }
}