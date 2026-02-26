class Movie {

    static String movieName;
    static String language;
    static String genre;
    static int releaseYear;
    static double rating;
    static double budget;
    static String director;

    static boolean createMovie(String name, String lang, String gen,
                               int year, double rate,
                               double budg, String dir) {

        boolean isMovieCreated = false;

        boolean isNameValid = false;
        boolean isLanguageValid = false;
        boolean isGenreValid = false;
        boolean isYearValid = false;
        boolean isRatingValid = false;
        boolean isBudgetValid = false;
        boolean isDirectorValid = false;

        if (name != null && !name.isEmpty()) {
            System.out.println("Movie Name validated successfully...");
            movieName = name;
            isNameValid = true;
        } else {
            System.out.println("Movie Name is required...");
        }

        if (lang != null && !lang.isEmpty()) {
            System.out.println("Language validated successfully...");
            language = lang;
            isLanguageValid = true;
        } else {
            System.out.println("Language is required...");
        }

        if (gen != null && !gen.isEmpty()) {
            System.out.println("Genre validated successfully...");
            genre = gen;
            isGenreValid = true;
        } else {
            System.out.println("Genre is required...");
        }

        if (year > 1900) {
            System.out.println("Release Year validated successfully...");
            releaseYear = year;
            isYearValid = true;
        } else {
            System.out.println("Invalid Release Year...");
        }

        if (rate >= 0 && rate <= 10) {
            System.out.println("Rating validated successfully...");
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating must be between 0 and 10...");
        }

        if (budg > 0) {
            System.out.println("Budget validated successfully...");
            budget = budg;
            isBudgetValid = true;
        } else {
            System.out.println("Budget must be greater than 0...");
        }

        if (dir != null && !dir.isEmpty()) {
            System.out.println("Director validated successfully...");
            director = dir;
            isDirectorValid = true;
        } else {
            System.out.println("Director is required...");
        }

        if (isNameValid && isLanguageValid && isGenreValid &&
            isYearValid && isRatingValid &&
            isBudgetValid && isDirectorValid) {

            isMovieCreated = true;
        }

        return isMovieCreated;
    }

    static void getMovieDetails() {

        System.out.println("Movie Details:");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Language: " + language);
        System.out.println("Genre: " + genre);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Rating: " + rating);
        System.out.println("Budget: " + budget + " Crores");
        System.out.println("Director: " + director);
    }
}