class CCDRunner {

    public static void main(String[] cafe) {

        Coffee coffee = new Coffee(
        101,
        "Cappuccino",
        "Hot Coffee",
        "Medium",
        180,
        "Arabica",
        "Medium Roast",
        true,
        true,
        false,
        "Brazil",
        "Chocolate",
        80,
        "Hot",
        "Paper Cup",
        120,
        "Espresso Machine",
        "Foam",
        "CCD",
        "Available"
        );

        CCD ccd = new CCD(
        1,
        "Cafe Coffee Day",
        "V. G. Siddhartha",
        "Bangalore",
        "India",
        1996,
        1700,
        5000,
        100000000.0,
        "Malavika Hegde",
        true,
        true,
        true,
        true,
        "www.cafecoffeeday.com",
        "support@ccd.com",
        "9876543210",
        4,
        2000,
        "Active",
        coffee
        );

        ccd.getCCDDetails();
    }
}