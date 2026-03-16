class LensKartRunner {

    public static void main(String[] len) {

        Frame frame = new Frame(
        101,"Air Flex","Full Rim",
        "Titanium","Black",
        2999,52,"Rectangle",
        true,true,"LensKart",
        2,"All Lenses",
        true,"India",
        2023,"Unisex",
        "Daily Wear",
        5,"Available"
        );

        LensKart lensKart = new LensKart(
        1,"LensKart",
        "Peyush Bansal",
        "Gurgaon",
        "India",
        2010,
        2000,
        true,true,true,
        "Eyewear",
        5000,
        "www.lenskart.com",
        3,
        true,
        "LensKart App",
        5,
        "Katrina Kaif",
        "24x7 Support",
        "Active",
        frame
        );

        lensKart.getLensKartDetails();
    }
}