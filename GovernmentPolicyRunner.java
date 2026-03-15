class GovernmentPolicyRunner {

    public static void main(String[] govtpoli) {

        Government govt = new Government();

        govt.governmentId = 1;
        govt.governmentName = "Indian Government";
        govt.country = "India";
        govt.primeMinister = "Narendra Modi";
        govt.president = "Droupadi Murmu";
        govt.establishedYear = 1947;
        govt.capitalCity = "New Delhi";
        govt.totalMinistries = 50;
        govt.totalEmployees = 3500000;
        govt.rulingParty = "BJP";
        govt.democraticSystem = true;
        govt.federalSystem = true;
        govt.parliamentSystem = true;
        govt.electionConducted = true;
        govt.officialLanguage = "Hindi & English";
        govt.nationalCurrency = "Indian Rupee";
        govt.population = 1400000000;
        govt.annualBudget = 45000000000000.0;
        govt.headquarters = "Parliament House";
        govt.governmentStatus = "Active";

       


        Policy policy = new Policy();
        govt.policy=policy;
        policy.policyId = 101;
        policy.policyName = "Digital India";
        policy.policyType = "Technology Development";
        policy.department = "Ministry of Electronics";
        policy.introducedBy = "Government of India";
        policy.introducedYear = 2015;
        policy.targetSector = "IT Sector";
        policy.beneficiaryGroup = "Citizens";
        policy.budgetAllocated = 1000000000;
        policy.durationYears = 10;
        policy.nationwidePolicy = true;
        policy.statePolicy = false;
        policy.subsidyProvided = true;
        policy.loanFacility = false;
        policy.eligibilityCriteria = "Indian Citizen";
        policy.applicationMode = "Online";
        policy.approvalAuthority = "Central Government";
        policy.popularityRank = 1;
        policy.policyDescription = "Digital infrastructure development";
        policy.policyStatus = "Active";

         govt.getGovernmentDetails();
    }
}