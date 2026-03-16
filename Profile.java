class Profile {

    int profileId;
    String userName;
    String headline;
    String currentCompany;
    String jobTitle;
    int experienceYears;
    String education;
    String skills;
    String location;
    int connections;
    boolean openToWork;
    boolean premiumUser;
    boolean hasResume;
    String email;
    String phone;
    String website;
    int endorsements;
    int recommendations;
    String industry;
    String profileStatus;

    public Profile(int profileId,String userName,String headline,
    String currentCompany,String jobTitle,int experienceYears,
    String education,String skills,String location,int connections,
    boolean openToWork,boolean premiumUser,boolean hasResume,
    String email,String phone,String website,int endorsements,
    int recommendations,String industry,String profileStatus){

        this.profileId=profileId;
        this.userName=userName;
        this.headline=headline;
        this.currentCompany=currentCompany;
        this.jobTitle=jobTitle;
        this.experienceYears=experienceYears;
        this.education=education;
        this.skills=skills;
        this.location=location;
        this.connections=connections;
        this.openToWork=openToWork;
        this.premiumUser=premiumUser;
        this.hasResume=hasResume;
        this.email=email;
        this.phone=phone;
        this.website=website;
        this.endorsements=endorsements;
        this.recommendations=recommendations;
        this.industry=industry;
        this.profileStatus=profileStatus;
    }

    public void getProfileDetails(){

        System.out.println("------ Profile Details ------");
        System.out.println("profileId : "+this.profileId);
        System.out.println("userName : "+this.userName);
        System.out.println("headline : "+this.headline);
        System.out.println("currentCompany : "+this.currentCompany);
        System.out.println("jobTitle : "+this.jobTitle);
        System.out.println("experienceYears : "+this.experienceYears);
        System.out.println("education : "+this.education);
        System.out.println("skills : "+this.skills);
        System.out.println("location : "+this.location);
        System.out.println("connections : "+this.connections);
        System.out.println("openToWork : "+this.openToWork);
        System.out.println("premiumUser : "+this.premiumUser);
        System.out.println("hasResume : "+this.hasResume);
        System.out.println("email : "+this.email);
        System.out.println("phone : "+this.phone);
        System.out.println("website : "+this.website);
        System.out.println("endorsements : "+this.endorsements);
        System.out.println("recommendations : "+this.recommendations);
        System.out.println("industry : "+this.industry);
        System.out.println("profileStatus : "+this.profileStatus);
    }
}