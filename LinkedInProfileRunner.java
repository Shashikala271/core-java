class LinkedInProfileRunner {

    public static void main(String[] pro) {

        LinkedIn linkedin = new LinkedIn();

        linkedin.appId = 1;
        linkedin.appName = "LinkedIn";
        linkedin.companyName = "LinkedIn Corporation";
        linkedin.founderName = "Reid Hoffman";
        linkedin.establishedYear = 2003;
        linkedin.headquarters = "California";
        linkedin.country = "USA";
        linkedin.totalUsers = 950000000;
        linkedin.ceoName = "Ryan Roslansky";
        linkedin.mainPurpose = "Professional Networking";
        linkedin.jobSearchFeature = true;
        linkedin.messagingFeature = true;
        linkedin.learningCourses = true;
        linkedin.premiumSubscription = true;
        linkedin.mobilePlatform = "Android & iOS";
        linkedin.website = "www.linkedin.com";
        linkedin.contactEmail = "support@linkedin.com";
        linkedin.annualRevenue = 15000000000.0;
        linkedin.totalEmployees = 21000;
        linkedin.companyStatus = "Active";

        


        Profile profile = new Profile();
        linkedin.profile=profile;
        profile.profileId = 101;
        profile.userName = "shashi_sr";
        profile.fullName = "Shashikala SR";
        profile.email = "shashi@gmail.com";
        profile.phoneNumber = "9876543210";
        profile.location = "Bangalore";
        profile.profession = "Software Developer";
        profile.companyName = "Tech Solutions";
        profile.experienceYears = 2;
        profile.education = "B.E Information Science";
        profile.skills = "Java, HTML, CSS";
        profile.profileSummary = "Passionate Developer";
        profile.connections = 500;
        profile.followers = 200;
        profile.openToWork = true;
        profile.premiumUser = false;
        profile.profileVisibility = "Public";
        profile.joinedDate = "2023";
        profile.profileLanguage = "English";
        profile.profileStatus = "Active";

        linkedin.getLinkedInDetails();
    }
}