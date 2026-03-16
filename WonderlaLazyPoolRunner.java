class WonderlaLazyPoolRunner {

    public static void main(String[] game) {

        LazyPool pool = new LazyPool(
        101,"Lazy River","Fresh Water",
        300.5,4.5,500,
        true,true,true,
        "Water Park Section",
        "10:30 AM","5:30 PM",
        "Weekly",
        "25°C",
        8,
        "Circular",
        "Concrete",
        2015,
        200000,
        "Active");

        Wonderla park = new Wonderla(
        1,"Wonderla Amusement Park",
        "Mysore Road",
        "Bangalore",
        "Karnataka",
        "India",
        60,10,8000,
        400,
        "10:30 AM","6:00 PM",
        true,true,true,true,
        "Wonderla Holidays Ltd",
        2005,
        "08012345678",
        150000000,
        pool);

        park.getWonderlaDetails();
    }
}