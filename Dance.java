class Dance {

    int danceId;
    String danceName;
    String country;
    String category;
    int totalForms;
    boolean groupDance;
    boolean soloDance;
    boolean competitionType;
    String danceStyle;
    String costumeColor;
    int popularityRank;
    String trainingInstitute;
    int practiceHours;
    boolean internationalPerformance;
    String danceFestival;
    String musicGenre;
    int dancersCount;
    String choreographyType;
    String danceLevel;
    String danceStatus;

    Form form;

    public Dance(int danceId,String danceName,String country,String category,
    int totalForms,boolean groupDance,boolean soloDance,boolean competitionType,
    String danceStyle,String costumeColor,int popularityRank,String trainingInstitute,
    int practiceHours,boolean internationalPerformance,String danceFestival,
    String musicGenre,int dancersCount,String choreographyType,String danceLevel,
    String danceStatus,Form form){

        this.danceId=danceId;
        this.danceName=danceName;
        this.country=country;
        this.category=category;
        this.totalForms=totalForms;
        this.groupDance=groupDance;
        this.soloDance=soloDance;
        this.competitionType=competitionType;
        this.danceStyle=danceStyle;
        this.costumeColor=costumeColor;
        this.popularityRank=popularityRank;
        this.trainingInstitute=trainingInstitute;
        this.practiceHours=practiceHours;
        this.internationalPerformance=internationalPerformance;
        this.danceFestival=danceFestival;
        this.musicGenre=musicGenre;
        this.dancersCount=dancersCount;
        this.choreographyType=choreographyType;
        this.danceLevel=danceLevel;
        this.danceStatus=danceStatus;
        this.form=form;
    }

    public void getDanceDetails(){

        System.out.println("danceId : "+this.danceId);
        System.out.println("danceName : "+this.danceName);
        System.out.println("country : "+this.country);
        System.out.println("category : "+this.category);
        System.out.println("totalForms : "+this.totalForms);
        System.out.println("groupDance : "+this.groupDance);
        System.out.println("soloDance : "+this.soloDance);
        System.out.println("competitionType : "+this.competitionType);
        System.out.println("danceStyle : "+this.danceStyle);
        System.out.println("costumeColor : "+this.costumeColor);
        System.out.println("popularityRank : "+this.popularityRank);
        System.out.println("trainingInstitute : "+this.trainingInstitute);
        System.out.println("practiceHours : "+this.practiceHours);
        System.out.println("internationalPerformance : "+this.internationalPerformance);
        System.out.println("danceFestival : "+this.danceFestival);
        System.out.println("musicGenre : "+this.musicGenre);
        System.out.println("dancersCount : "+this.dancersCount);
        System.out.println("choreographyType : "+this.choreographyType);
        System.out.println("danceLevel : "+this.danceLevel);
        System.out.println("danceStatus : "+this.danceStatus);

        form.getFormDetails();
    }
}