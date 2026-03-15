class MuseumDiamondRunner {

    public static void main(String[] diainfo) {

        Museum museum = new Museum();

        museum.museumId = 1;
        museum.museumName = "National Museum";
        museum.location = "Janpath";
        museum.city = "New Delhi";
        museum.country = "India";
        museum.establishedYear = 1949;
        museum.founderName = "Government of India";
        museum.totalGalleries = 30;
        museum.totalArtifacts = 20000;
        museum.dailyVisitors = 1500;
        museum.openingTime = "10 AM";
        museum.closingTime = "6 PM";
        museum.hasGuideService = true;
        museum.hasTicketSystem = true;
        museum.hasSecurity = true;
        museum.famousExhibit = "Ancient Sculptures";
        museum.museumType = "History";
        museum.ticketPrice = 50;
        museum.contactNumber = "9876543210";
        museum.curatorName = "Dr Sharma";

      


        Diamond diamond = new Diamond();
        museum.diamond=diamond;
        diamond.diamondId = 101;
        diamond.diamondName = "Kohinoor";
        diamond.color = "Colorless";
        diamond.weightCarat = 105.6;
        diamond.clarity = "Very High";
        diamond.cutType = "Oval";
        diamond.shape = "Oval";
        diamond.originCountry = "India";
        diamond.mineLocation = "Golconda";
        diamond.discoveryYear = 1300;
        diamond.price = 100000000;
        diamond.isNatural = true;
        diamond.isPolished = true;
        diamond.isRare = true;
        diamond.ownerName = "British Crown";
        diamond.displayLocation = "Tower of London";
        diamond.certification = "Royal Collection";
        diamond.hardnessLevel = "10 Mohs";
        diamond.famousDiamond = "Kohinoor";
        diamond.category = "Precious";

          museum.getMuseumDetails();
    }
}