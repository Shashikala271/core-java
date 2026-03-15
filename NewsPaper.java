class NewsPaper {

    int paperId;
    String paperName;
    String editorName;
    String publisherName;
    int establishedYear;
    String headquarters;
    String language;
    int dailyCirculation;
    String country;
    String printingCity;
    boolean hasOnlineEdition;
    boolean hasSundayEdition;
    boolean hasMobileApp;
    String website;
    String contactEmail;
    double pricePerCopy;
    int totalPages;
    String publicationTime;
    int totalEmployees;
    String paperStatus;
	Article article;

    public void getNewsPaperDetails(){

        System.out.println("-------");
        System.out.println("The NewsPaper details : ");
        System.out.println("The paperName : "+this.paperName);
        System.out.println("The editorName : "+this.editorName);
        System.out.println("The publisherName : "+this.publisherName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The language : "+this.language);
        System.out.println("The dailyCirculation : "+this.dailyCirculation);
        System.out.println("The country : "+this.country);
        System.out.println("The printingCity : "+this.printingCity);
        System.out.println("The hasOnlineEdition : "+this.hasOnlineEdition);
        System.out.println("The hasSundayEdition : "+this.hasSundayEdition);
        System.out.println("The hasMobileApp : "+this.hasMobileApp);
        System.out.println("The website : "+this.website);
        System.out.println("The contactEmail : "+this.contactEmail);
        System.out.println("The pricePerCopy : "+this.pricePerCopy);
        System.out.println("The totalPages : "+this.totalPages);
        System.out.println("The publicationTime : "+this.publicationTime);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The paperStatus : "+this.paperStatus);
		Article.getArticleDetails();
    }
}