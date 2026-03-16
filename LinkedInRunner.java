class LinkedInRunner {

    public static void main(String[] media) {

        Profile profile = new Profile(
        101,"Shashikala SR",
        "Software Developer",
        "Tech Company",
        "Java Developer",
        2,
        "B.E Information Science",
        "Java, Python, SQL",
        "Bangalore",
        500,
        true,false,true,
        "shashi@gmail.com",
        "9876543210",
        "www.portfolio.com",
        50,
        10,
        "IT",
        "Active");

        LinkedIn linkedIn = new LinkedIn(
        1,"LinkedIn",
        "Reid Hoffman",
        "California",
        "USA",
        2003,
        900000000,
        18000,
        15000000000.0,
        "Ryan Roslansky",
        true,true,true,true,
        "www.linkedin.com",
        "support@linkedin.com",
        1000000000,
        "Android/iOS",
        5,
        "Active",
        profile);

        linkedIn.getLinkedInDetails();
    }
}