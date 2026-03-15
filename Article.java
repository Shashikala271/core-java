class Article {

    int articleId;
    String articleTitle;
    String authorName;
    String category;
    String publicationDate;
    int pageNumber;
    int wordCount;
    String language;
    String location;
    String newspaperName;
    boolean isFeatured;
    boolean isEditorial;
    boolean hasImages;
    String mainTopic;
    String summary;
    String reporterName;
    String section;
    int readingTime;
    int popularityRank;
    String articleStatus;

    public void getArticleDetails(){

        System.out.println("-------");
        System.out.println("The Article details : ");
        System.out.println("The articleTitle : "+this.articleTitle);
        System.out.println("The authorName : "+this.authorName);
        System.out.println("The category : "+this.category);
        System.out.println("The publicationDate : "+this.publicationDate);
        System.out.println("The pageNumber : "+this.pageNumber);
        System.out.println("The wordCount : "+this.wordCount);
        System.out.println("The language : "+this.language);
        System.out.println("The location : "+this.location);
        System.out.println("The newspaperName : "+this.newspaperName);
        System.out.println("The isFeatured : "+this.isFeatured);
        System.out.println("The isEditorial : "+this.isEditorial);
        System.out.println("The hasImages : "+this.hasImages);
        System.out.println("The mainTopic : "+this.mainTopic);
        System.out.println("The summary : "+this.summary);
        System.out.println("The reporterName : "+this.reporterName);
        System.out.println("The section : "+this.section);
        System.out.println("The readingTime : "+this.readingTime);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The articleStatus : "+this.articleStatus);
    }
}