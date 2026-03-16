class ProductionHouseRunner {

    public static void main(String[] cinema) {

        Movie movie = new Movie(
        101,"KGF",
        "Prashanth Neel",
        "Yash",
        "Srinidhi Shetty",
        "Action",
        2018,
        155,
        80000000,
        250000000,
        "Kannada",
        false,
        true,
        true,
        "Ravi Basrur",
        "Bhuvan Gowda",
        "Srikanth",
        8,
        "India",
        "Released");

        ProductionHouse productionHouse = new ProductionHouse(
        1,"Hombale Films",
        "Vijay Kiragandur",
        "Bangalore",
        "India",
        2012,
        150,
        10,
        500000000,
        "Vijay Kiragandur",
        true,true,true,true,
        "www.hombalefilms.com",
        "contact@hombale.com",
        3,
        "AA Films",
        15,
        "Active",
        movie);

        productionHouse.getProductionHouseDetails();
    }
}