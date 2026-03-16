class MallShopRunner {

    public static void main(String[] buy) {

        Shop shop = new Shop(
        101,"Zudio","Clothing","Ramesh",
        2,21,"2000 sq ft",15,
        "10:00 AM","10:00 PM",
        50000,true,true,
        "9876543210","Zudio",
        2015,"Fashion",
        true,40000,
        "Mahesh");

        Mall mall = new Mall(
        1,"Orion Mall",
        "Rajajinagar",
        "Bangalore",
        "Karnataka",
        "India",
        5,200,
        1000,300,
        "10:00 AM","11:00 PM",
        true,true,true,true,
        "Brigade Group",
        2012,
        "9988776655",
        50000000,
        shop);

        mall.getMallDetails();
    }
}