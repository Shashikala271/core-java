class Profile {

    int profileId;
    String userName;
    String fullName;
    String email;
    String phoneNumber;
    String location;
    String profession;
    String companyName;
    int experienceYears;
    String education;
    String skills;
    String profileSummary;
    int connections;
    int followers;
    boolean openToWork;
    boolean premiumUser;
    String profileVisibility;
    String joinedDate;
    String profileLanguage;
    String profileStatus;

    public void getProfileDetails(){

        System.out.println("-------");
        System.out.println("The Profile details : ");
        System.out.println("The userName : "+this.userName);
        System.out.println("The fullName : "+this.fullName);
        System.out.println("The email : "+this.email);
        System.out.println("The phoneNumber : "+this.phoneNumber);
        System.out.println("The location : "+this.location);
        System.out.println("The profession : "+this.profession);
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The experienceYears : "+this.experienceYears);
        System.out.println("The education : "+this.education);
        System.out.println("The skills : "+this.skills);
        System.out.println("The profileSummary : "+this.profileSummary);
        System.out.println("The connections : "+this.connections);
        System.out.println("The followers : "+this.followers);
        System.out.println("The openToWork : "+this.openToWork);
        System.out.println("The premiumUser : "+this.premiumUser);
        System.out.println("The profileVisibility : "+this.profileVisibility);
        System.out.println("The joinedDate : "+this.joinedDate);
        System.out.println("The profileLanguage : "+this.profileLanguage);
        System.out.println("The profileStatus : "+this.profileStatus);
    }
}