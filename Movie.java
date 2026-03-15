class Movie {

    int movieId;
    String movieName;
    String directorName;
    String producerName;
    String leadActor;
    String leadActress;
    String genre;
    String language;
    int releaseYear;
    int durationMinutes;
    double budget;
    double boxOfficeCollection;
    String musicDirector;
    String cinematographer;
    boolean isHit;
    boolean isDubbed;
    boolean isOTTReleased;
    String productionHouse;
    int rating;
    String movieStatus;

    public void getMovieDetails(){

        System.out.println("-------");
        System.out.println("The Movie details : ");
        System.out.println("The movieName : "+this.movieName);
        System.out.println("The directorName : "+this.directorName);
        System.out.println("The producerName : "+this.producerName);
        System.out.println("The leadActor : "+this.leadActor);
        System.out.println("The leadActress : "+this.leadActress);
        System.out.println("The genre : "+this.genre);
        System.out.println("The language : "+this.language);
        System.out.println("The releaseYear : "+this.releaseYear);
        System.out.println("The durationMinutes : "+this.durationMinutes);
        System.out.println("The budget : "+this.budget);
        System.out.println("The boxOfficeCollection : "+this.boxOfficeCollection);
        System.out.println("The musicDirector : "+this.musicDirector);
        System.out.println("The cinematographer : "+this.cinematographer);
        System.out.println("The isHit : "+this.isHit);
        System.out.println("The isDubbed : "+this.isDubbed);
        System.out.println("The isOTTReleased : "+this.isOTTReleased);
        System.out.println("The productionHouse : "+this.productionHouse);
        System.out.println("The rating : "+this.rating);
        System.out.println("The movieStatus : "+this.movieStatus);
    }
}