class TvChannelRunner {

    public static void main(String[] entertain) {

        Channel channel = new Channel(
        101,"Star Sports",
        "English",
        "Sports",
        "Disney Star",
        1991,
        120,
        300,
        8.5,
        "Mumbai",
        true,true,true,
        "Satellite",
        "IPL Live",
        "www.starsports.com",
        "support@starsports.com",
        25,
        "Hotstar",
        "Active");

        Tv tv = new Tv(
        1,"Samsung",
        "Crystal UHD",
        55,
        "4K",
        "LED",
        65000,
        2,
        "Tizen",
        true,true,true,true,
        3,
        2,
        "Dolby Audio",
        "Black",
        "South Korea",
        "5 Star",
        "Available",
        channel);

        tv.getTvDetails();
    }
}