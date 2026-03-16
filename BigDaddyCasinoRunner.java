class BigDaddyCasinoRunner {

    public static void main(String[] casinoinfo) {

        Casino casino = new Casino(
            101,"Poker","Card Game","John",
            10,6,500,50000,
            false,true,"Strategy",
            "Big Daddy Casino","Goa","24 Hours",
            1,"Cash",1000000.0,
            true,"Standard","Active"
        );

        BigDaddy bigDaddy = new BigDaddy(
            1,"Big Daddy Casino","Mandovi River",
            "Goa","Goa","India",
            5,200,50,20,
            "10:00 AM","5:00 AM",
            true,true,true,true,
            "John Fernandes",2015,
            "9876543210",
            5000000.0,
            casino
        );

        bigDaddy.getBigDaddyDetails();
    }
}