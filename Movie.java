class Movie {

    int movieId;
    String movieName;
    String director;
    String hero;
    String heroine;
    String genre;
    int releaseYear;
    int durationMinutes;
    double budget;
    double boxOfficeCollection;
    String language;
    boolean is3D;
    boolean isPanIndia;
    boolean wonAwards;
    String musicDirector;
    String cinematographer;
    String editor;
    int imdbRating;
    String productionCountry;
    String movieStatus;

    public Movie(int movieId,String movieName,String director,String hero,
    String heroine,String genre,int releaseYear,int durationMinutes,
    double budget,double boxOfficeCollection,String language,
    boolean is3D,boolean isPanIndia,boolean wonAwards,
    String musicDirector,String cinematographer,String editor,
    int imdbRating,String productionCountry,String movieStatus){

        this.movieId=movieId;
        this.movieName=movieName;
        this.director=director;
        this.hero=hero;
        this.heroine=heroine;
        this.genre=genre;
        this.releaseYear=releaseYear;
        this.durationMinutes=durationMinutes;
        this.budget=budget;
        this.boxOfficeCollection=boxOfficeCollection;
        this.language=language;
        this.is3D=is3D;
        this.isPanIndia=isPanIndia;
        this.wonAwards=wonAwards;
        this.musicDirector=musicDirector;
        this.cinematographer=cinematographer;
        this.editor=editor;
        this.imdbRating=imdbRating;
        this.productionCountry=productionCountry;
        this.movieStatus=movieStatus;
    }

    public void getMovieDetails(){

        System.out.println("------");
        System.out.println("Movie Details");
        System.out.println("movieId : "+this.movieId);
        System.out.println("movieName : "+this.movieName);
        System.out.println("director : "+this.director);
        System.out.println("hero : "+this.hero);
        System.out.println("heroine : "+this.heroine);
        System.out.println("genre : "+this.genre);
        System.out.println("releaseYear : "+this.releaseYear);
        System.out.println("durationMinutes : "+this.durationMinutes);
        System.out.println("budget : "+this.budget);
        System.out.println("boxOfficeCollection : "+this.boxOfficeCollection);
        System.out.println("language : "+this.language);
        System.out.println("is3D : "+this.is3D);
        System.out.println("isPanIndia : "+this.isPanIndia);
        System.out.println("wonAwards : "+this.wonAwards);
        System.out.println("musicDirector : "+this.musicDirector);
        System.out.println("cinematographer : "+this.cinematographer);
        System.out.println("editor : "+this.editor);
        System.out.println("imdbRating : "+this.imdbRating);
        System.out.println("productionCountry : "+this.productionCountry);
        System.out.println("movieStatus : "+this.movieStatus);
    }
}