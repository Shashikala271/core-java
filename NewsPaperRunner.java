class NewsPaperRunner {

    public static void main(String[] news) {

        Article article = new Article(
        101,
        "AI Transforming Agriculture",
        "Ravi Kumar",
        "Technology",
        "10-Mar-2026",
        "English",
        1200,
        5,
        true,
        false,
        true,
        "Anita Sharma",
        "Bangalore",
        "Reuters",
        50000,
        2000,
        "AI Revolution",
        "How AI helps farmers increase crop yield",
        "AI, Agriculture, Technology",
        "Published"
        );

        NewsPaper newspaper = new NewsPaper(
        1,
        "The Times of India",
        "Bennett Coleman",
        "Mumbai",
        "India",
        1838,
        3000000,
        5000,
        2000000000.0,
        "Jaideep Bose",
        true,
        true,
        true,
        true,
        "www.timesofindia.com",
        "contact@toi.com",
        40,
        "English",
        5000000,
        "Active",
        article
        );

        newspaper.getNewsPaperDetails();
    }
}