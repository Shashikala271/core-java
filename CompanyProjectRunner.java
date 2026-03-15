class CompanyProjectRunner {

    public static void main(String[] companyinfo) {

        Company company = new Company();

        company.companyId = 1;
        company.companyName = "Tech Solutions";
        company.companyType = "Software";
        company.founderName = "Ravi Kumar";
        company.establishedYear = 2010;
        company.headquarters = "Bangalore";
        company.country = "India";
        company.totalEmployees = 500;
        company.totalDepartments = 8;
        company.annualRevenue = 50000000;
        company.ceoName = "Anil Sharma";
        company.industryType = "IT Services";
        company.contactNumber = "9876543210";
        company.email = "info@techsolutions.com";
        company.isPublicCompany = false;
        company.hasGlobalOffices = true;
        company.mainProduct = "Software Development";
        company.website = "www.techsolutions.com";
        company.totalProjects = 120;
        company.companyStatus = "Active";

        


        Project project = new Project();
        company.project=project;
        project.projectId = 101;
        project.projectName = "AI Chatbot";
        project.projectType = "AI";
        project.clientName = "ABC Corp";
        project.projectManager = "Suresh";
        project.teamSize = 10;
        project.projectBudget = 1000000;
        project.startDate = "01-01-2026";
        project.endDate = "30-06-2026";
        project.projectStatus = "Ongoing";
        project.technologyUsed = "Machine Learning";
        project.programmingLanguage = "Python";
        project.isCompleted = false;
        project.isOngoing = true;
        project.isClientProject = true;
        project.department = "AI Department";
        project.projectDurationMonths = 6;
        project.projectLocation = "Bangalore";
        project.priorityLevel = "High";
        project.projectDescription = "AI-based customer support chatbot";

        company.getCompanyDetails();
    }
}