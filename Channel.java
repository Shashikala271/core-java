class Channel {

    int channelId;
    String channelName;
    String channelType;
    String language;
    String country;
    int launchYear;
    String ownerCompany;
    String headquarters;
    boolean isHdChannel;
    boolean isFreeChannel;
    boolean isPaidChannel;
    int channelNumber;
    String broadcastArea;
    String famousProgram;
    String programType;
    String contactEmail;
    String website;
    int totalShows;
    String channelTagline;
    String channelStatus;

    public void getChannelDetails(){

        System.out.println("-------");
        System.out.println("The Channel details : ");
        System.out.println("The channelName : "+this.channelName);
        System.out.println("The channelType : "+this.channelType);
        System.out.println("The language : "+this.language);
        System.out.println("The country : "+this.country);
        System.out.println("The launchYear : "+this.launchYear);
        System.out.println("The ownerCompany : "+this.ownerCompany);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The isHdChannel : "+this.isHdChannel);
        System.out.println("The isFreeChannel : "+this.isFreeChannel);
        System.out.println("The isPaidChannel : "+this.isPaidChannel);
        System.out.println("The channelNumber : "+this.channelNumber);
        System.out.println("The broadcastArea : "+this.broadcastArea);
        System.out.println("The famousProgram : "+this.famousProgram);
        System.out.println("The programType : "+this.programType);
        System.out.println("The contactEmail : "+this.contactEmail);
        System.out.println("The website : "+this.website);
        System.out.println("The totalShows : "+this.totalShows);
        System.out.println("The channelTagline : "+this.channelTagline);
        System.out.println("The channelStatus : "+this.channelStatus);
    }
}