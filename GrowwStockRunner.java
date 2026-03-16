class GrowwStockRunner {

    public static void main(String[] rise) {

        Stock stock = new Stock(
        101,"Reliance Stock",
        "Reliance Industries",
        "Energy",
        2500,
        2450,
        2480,
        2520,
        2440,
        1700000000000L,
        2000000,
        true,true,false,
        "NSE",
        "RELIANCE",
        1977,
        "Mumbai",
        "Mukesh Ambani",
        "Active");

        Groww groww = new Groww(
        1,"Groww",
        "Lalit Keshre",
        "Bangalore",
        "India",
        2016,
        40000000,
        800,
        500000000,
        "Lalit Keshre",
        true,true,true,true,
        "www.groww.in",
        "support@groww.in",
        50000000,
        "Android/iOS",
        5,
        "Active",
        stock);

        groww.getGrowwDetails();
    }
}