class CompanyProjectRunner {

    public static void main(String[] app) {

        Project project = new Project(
        101,"AI Crop Monitoring",
        "Artificial Intelligence",
        "AgroTech Ltd",
        "Ravi Kumar",
        "Python, TensorFlow",
        10,
        12,
        500000,
        "Jan 2025",
        "Dec 2025",
        true,true,true,
        "Agile",
        "Bangalore",
        "github.com/project",
        80,
        20,
        "In Progress");

        Company company = new Company(
        1,"TechNova Solutions",
        "Anil Sharma",
        "Software Development",
        "Bangalore",
        "India",
        500,
        2010,
        20000000,
        "Priya Nair",
        true,true,true,false,
        "www.technova.com",
        "contact@technova.com",
        8,
        5,
        20,
        "Active",
        project);

        company.getCompanyDetails();
    }
}