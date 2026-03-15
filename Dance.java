class Dance {

    int danceId;
    String danceName;
    String danceType;
    String originCountry;
    String musicType;
    int numberOfPerformers;
    String costumeType;
    String difficultyLevel;
    String famousPerformer;
    int duration;
    String rhythmStyle;
    boolean isClassical;
    boolean isFolk;
    boolean isPopular;
    String stageType;
    String trainingRequired;
    int popularityRank;
    String festivalPerformed;
    String mainInstrument;
    String choreographerName;
	Form form;

    public void getDanceDetails(){

        System.out.println("-------");
        System.out.println("The Dance details : ");
        System.out.println("The danceName : "+this.danceName);
        System.out.println("The danceType : "+this.danceType);
        System.out.println("The originCountry : "+this.originCountry);
        System.out.println("The musicType : "+this.musicType);
        System.out.println("The numberOfPerformers : "+this.numberOfPerformers);
        System.out.println("The costumeType : "+this.costumeType);
        System.out.println("The difficultyLevel : "+this.difficultyLevel);
        System.out.println("The famousPerformer : "+this.famousPerformer);
        System.out.println("The duration : "+this.duration);
        System.out.println("The rhythmStyle : "+this.rhythmStyle);
        System.out.println("The isClassical : "+this.isClassical);
        System.out.println("The isFolk : "+this.isFolk);
        System.out.println("The isPopular : "+this.isPopular);
        System.out.println("The stageType : "+this.stageType);
        System.out.println("The trainingRequired : "+this.trainingRequired);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The festivalPerformed : "+this.festivalPerformed);
        System.out.println("The mainInstrument : "+this.mainInstrument);
        System.out.println("The choreographerName : "+this.choreographerName);
		
		form.getFormDetails();
    }
}