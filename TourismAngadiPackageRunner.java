class TourismAngadiPackageRunner {

    public static void main(String[] pack) {

        TourismAngadi agency = new TourismAngadi();

        agency.agencyId = 1;
        agency.agencyName = "Tourism Angadi";
        agency.ownerName = "Ramesh";
        agency.location = "Bangalore";
        agency.contactNumber = "9876543210";
        agency.email = "info@tourismangadi.com";
        agency.website = "www.tourismangadi.com";
        agency.establishedYear = 2015;
        agency.totalEmployees = 50;
        agency.specialization = "Holiday Packages";
        agency.domesticTours = true;
        agency.internationalTours = true;
        agency.onlineBooking = true;
        agency.hotelBooking = true;
        agency.flightBooking = true;
        agency.openingTime = "9 AM";
        agency.closingTime = "8 PM";
        agency.annualRevenue = 5000000;
        agency.licenseNumber = "TA12345";
        agency.agencyStatus = "Active";

        

        Package tourPackage = new Package();
        agency.tourPackage=tourPackage;
        tourPackage.packageId = 101;
        tourPackage.packageName = "Goa Holiday";
        tourPackage.destination = "Goa";
        tourPackage.durationDays = 4;
        tourPackage.durationNights = 3;
        tourPackage.price = 15000;
        tourPackage.transportType = "Flight";
        tourPackage.hotelType = "3 Star";
        tourPackage.foodIncluded = true;
        tourPackage.guideAvailable = true;
        tourPackage.insuranceIncluded = false;
        tourPackage.departureCity = "Bangalore";
        tourPackage.arrivalCity = "Goa";
        tourPackage.travelSeason = "Winter";
        tourPackage.maxPeople = 20;
        tourPackage.minPeople = 2;
        tourPackage.packageCategory = "Family";
        tourPackage.packageDescription = "Beach holiday package";
        tourPackage.popularityRank = 1;
        tourPackage.packageStatus = "Available";

       agency.getTourismAngadiDetails();

    }
}