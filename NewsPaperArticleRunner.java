class NewsPaperArticleRunner {

    public static void main(String[] articleinfo) {

        NewsPaper paper = new NewsPaper();

        paper.paperId = 1;
        paper.paperName = "The Hindu";
        paper.editorName = "Suresh Nambath";
        paper.publisherName = "Kasturi and Sons";
        paper.establishedYear = 1878;
        paper.headquarters = "Chennai";
        paper.language = "English";
        paper.dailyCirculation = 1500000;
        paper.country = "India";
        paper.printingCity = "Bangalore";
        paper.hasOnlineEdition = true;
        paper.hasSundayEdition = true;
        paper.hasMobileApp = true;
        paper.website = "www.thehindu.com";
        paper.contactEmail = "support@thehindu.com";
        paper.pricePerCopy = 8.0;
        paper.totalPages = 24;
        paper.publicationTime = "Morning";
        paper.totalEmployees = 2000;
        paper.paperStatus = "Active";

        


        Article article = new Article();
        paper.article=article;
        article.articleId = 101;
        article.articleTitle = "New Technology Trends";
        article.authorName = "Ravi Kumar";
        article.category = "Technology";
        article.publicationDate = "15-03-2026";
        article.pageNumber = 5;
        article.wordCount = 800;
        article.language = "English";
        article.location = "India";
        article.newspaperName = "The Hindu";
        article.isFeatured = true;
        article.isEditorial = false;
        article.hasImages = true;
        article.mainTopic = "Artificial Intelligence";
        article.summary = "AI transforming industries";
        article.reporterName = "Anita Sharma";
        article.section = "Tech News";
        article.readingTime = 5;
        article.popularityRank = 2;
        article.articleStatus = "Published";

        paper.getNewsPaperDetails();
    }
}