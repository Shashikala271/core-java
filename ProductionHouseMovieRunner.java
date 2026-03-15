class ProductionHouseMovieRunner {

    public static void main(String[] mov) {

        ProductionHouse house = new ProductionHouse();

        house.productionHouseId = 1;
        house.productionHouseName = "Hombale Films";
        house.founderName = "Vijay Kiragandur";
        house.establishedYear = 2012;
        house.headquarters = "Bangalore";
        house.country = "India";
        house.totalEmployees = 200;
        house.totalMoviesProduced = 15;
        house.ceoName = "Vijay Kiragandur";
        house.famousMovie = "KGF";
        house.industryType = "Film Production";
        house.annualRevenue = 500000000;
        house.contactNumber = "9876543210";
        house.email = "info@hombalefilms.com";
        house.hasGlobalDistribution = true;
        house.hasOTTPartnership = true;
        house.website = "www.hombalefilms.com";
        house.totalAwards = 25;
        house.mainStudioLocation = "Bangalore";
        house.companyStatus = "Active";

       


        Movie movie = new Movie();
        house.movie=movie;
        movie.movieId = 101;
        movie.movieName = "KGF Chapter 1";
        movie.directorName = "Prashanth Neel";
        movie.producerName = "Vijay Kiragandur";
        movie.leadActor = "Yash";
        movie.leadActress = "Srinidhi Shetty";
        movie.genre = "Action";
        movie.language = "Kannada";
        movie.releaseYear = 2018;
        movie.durationMinutes = 155;
        movie.budget = 80000000;
        movie.boxOfficeCollection = 250000000;
        movie.musicDirector = "Ravi Basrur";
        movie.cinematographer = "Bhuvan Gowda";
        movie.isHit = true;
        movie.isDubbed = true;
        movie.isOTTReleased = true;
        movie.productionHouse = "Hombale Films";
        movie.rating = 9;
        movie.movieStatus = "Blockbuster";

        house.getProductionHouseDetails();
    }
}