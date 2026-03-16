class NewsPaper {

    int newspaperId;
    String newspaperName;
    String publisherName;
    String headquarters;
    String country;
    int establishedYear;
    int circulation;
    int totalEmployees;
    double annualRevenue;
    String chiefEditor;
    boolean hasDigitalEdition;
    boolean publishesDaily;
    boolean hasMobileApp;
    boolean internationalEdition;
    String website;
    String contactEmail;
    int totalPages;
    String language;
    int readership;
    String newspaperStatus;

    Article article;

    public NewsPaper(int newspaperId,String newspaperName,
    String publisherName,String headquarters,String country,
    int establishedYear,int circulation,int totalEmployees,
    double annualRevenue,String chiefEditor,boolean hasDigitalEdition,
    boolean publishesDaily,boolean hasMobileApp,
    boolean internationalEdition,String website,String contactEmail,
    int totalPages,String language,int readership,
    String newspaperStatus,Article article){

        this.newspaperId=newspaperId;
        this.newspaperName=newspaperName;
        this.publisherName=publisherName;
        this.headquarters=headquarters;
        this.country=country;
        this.establishedYear=establishedYear;
        this.circulation=circulation;
        this.totalEmployees=totalEmployees;
        this.annualRevenue=annualRevenue;
        this.chiefEditor=chiefEditor;
        this.hasDigitalEdition=hasDigitalEdition;
        this.publishesDaily=publishesDaily;
        this.hasMobileApp=hasMobileApp;
        this.internationalEdition=internationalEdition;
        this.website=website;
        this.contactEmail=contactEmail;
        this.totalPages=totalPages;
        this.language=language;
        this.readership=readership;
        this.newspaperStatus=newspaperStatus;
        this.article=article;
    }

    public void getNewsPaperDetails(){

        System.out.println("------ Newspaper Details ------");
        System.out.println("newspaperId : "+this.newspaperId);
        System.out.println("newspaperName : "+this.newspaperName);
        System.out.println("publisherName : "+this.publisherName);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("circulation : "+this.circulation);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("chiefEditor : "+this.chiefEditor);
        System.out.println("hasDigitalEdition : "+this.hasDigitalEdition);
        System.out.println("publishesDaily : "+this.publishesDaily);
        System.out.println("hasMobileApp : "+this.hasMobileApp);
        System.out.println("internationalEdition : "+this.internationalEdition);
        System.out.println("website : "+this.website);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("totalPages : "+this.totalPages);
        System.out.println("language : "+this.language);
        System.out.println("readership : "+this.readership);
        System.out.println("newspaperStatus : "+this.newspaperStatus);

        article.getArticleDetails();
    }
}