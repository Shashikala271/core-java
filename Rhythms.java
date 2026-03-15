class Rhythms {

    int rhythmId;
    String rhythmName;
    String rhythmType;
    String originCountry;
    String tempo;
    String timeSignature;
    String musicGenre;
    String mainInstrument;
    String composerName;
    String rhythmPattern;
    int beatsPerMinute;
    boolean isTraditional;
    boolean isModern;
    boolean isPopular;
    String festivalUsed;
    String performanceType;
    String culturalRegion;
    int popularityRank;
    String rhythmMood;
    String rhythmCategory;

    public void getRhythmsDetails(){

        System.out.println("-------");
        System.out.println("The Rhythm details : ");
        System.out.println("The rhythmName : "+this.rhythmName);
        System.out.println("The rhythmType : "+this.rhythmType);
        System.out.println("The originCountry : "+this.originCountry);
        System.out.println("The tempo : "+this.tempo);
        System.out.println("The timeSignature : "+this.timeSignature);
        System.out.println("The musicGenre : "+this.musicGenre);
        System.out.println("The mainInstrument : "+this.mainInstrument);
        System.out.println("The composerName : "+this.composerName);
        System.out.println("The rhythmPattern : "+this.rhythmPattern);
        System.out.println("The beatsPerMinute : "+this.beatsPerMinute);
        System.out.println("The isTraditional : "+this.isTraditional);
        System.out.println("The isModern : "+this.isModern);
        System.out.println("The isPopular : "+this.isPopular);
        System.out.println("The festivalUsed : "+this.festivalUsed);
        System.out.println("The performanceType : "+this.performanceType);
        System.out.println("The culturalRegion : "+this.culturalRegion);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The rhythmMood : "+this.rhythmMood);
        System.out.println("The rhythmCategory : "+this.rhythmCategory);
    }
}