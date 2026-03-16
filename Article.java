class Article {

    int articleId;
    String articleTitle;
    String authorName;
    String category;
    String publishDate;
    String language;
    int wordCount;
    int pageNumber;
    boolean isBreakingNews;
    boolean isEditorial;
    boolean hasImages;
    String editorName;
    String location;
    String newsAgency;
    int views;
    int shares;
    String headline;
    String summary;
    String tags;
    String articleStatus;

    public Article(int articleId,String articleTitle,String authorName,
    String category,String publishDate,String language,
    int wordCount,int pageNumber,boolean isBreakingNews,
    boolean isEditorial,boolean hasImages,String editorName,
    String location,String newsAgency,int views,int shares,
    String headline,String summary,String tags,String articleStatus){

        this.articleId=articleId;
        this.articleTitle=articleTitle;
        this.authorName=authorName;
        this.category=category;
        this.publishDate=publishDate;
        this.language=language;
        this.wordCount=wordCount;
        this.pageNumber=pageNumber;
        this.isBreakingNews=isBreakingNews;
        this.isEditorial=isEditorial;
        this.hasImages=hasImages;
        this.editorName=editorName;
        this.location=location;
        this.newsAgency=newsAgency;
        this.views=views;
        this.shares=shares;
        this.headline=headline;
        this.summary=summary;
        this.tags=tags;
        this.articleStatus=articleStatus;
    }

    public void getArticleDetails(){

        System.out.println("------ Article Details ------");
        System.out.println("articleId : "+this.articleId);
        System.out.println("articleTitle : "+this.articleTitle);
        System.out.println("authorName : "+this.authorName);
        System.out.println("category : "+this.category);
        System.out.println("publishDate : "+this.publishDate);
        System.out.println("language : "+this.language);
        System.out.println("wordCount : "+this.wordCount);
        System.out.println("pageNumber : "+this.pageNumber);
        System.out.println("isBreakingNews : "+this.isBreakingNews);
        System.out.println("isEditorial : "+this.isEditorial);
        System.out.println("hasImages : "+this.hasImages);
        System.out.println("editorName : "+this.editorName);
        System.out.println("location : "+this.location);
        System.out.println("newsAgency : "+this.newsAgency);
        System.out.println("views : "+this.views);
        System.out.println("shares : "+this.shares);
        System.out.println("headline : "+this.headline);
        System.out.println("summary : "+this.summary);
        System.out.println("tags : "+this.tags);
        System.out.println("articleStatus : "+this.articleStatus);
    }
}