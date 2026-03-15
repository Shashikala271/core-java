class Company {

    int companyId;
    String companyName;
    String companyType;
    String founderName;
    int establishedYear;
    String headquarters;
    String country;
    int totalEmployees;
    int totalDepartments;
    double annualRevenue;
    String ceoName;
    String industryType;
    String contactNumber;
    String email;
    boolean isPublicCompany;
    boolean hasGlobalOffices;
    String mainProduct;
    String website;
    int totalProjects;
    String companyStatus;
	Project project;

    public void getCompanyDetails(){

        System.out.println("-------");
        System.out.println("The Company details : ");
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The companyType : "+this.companyType);
        System.out.println("The founderName : "+this.founderName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The country : "+this.country);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The totalDepartments : "+this.totalDepartments);
        System.out.println("The annualRevenue : "+this.annualRevenue);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The industryType : "+this.industryType);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The email : "+this.email);
        System.out.println("The isPublicCompany : "+this.isPublicCompany);
        System.out.println("The hasGlobalOffices : "+this.hasGlobalOffices);
        System.out.println("The mainProduct : "+this.mainProduct);
        System.out.println("The website : "+this.website);
        System.out.println("The totalProjects : "+this.totalProjects);
        System.out.println("The companyStatus : "+this.companyStatus);
		project.getProjectDetails();
    }
}