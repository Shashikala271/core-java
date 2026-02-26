class PsFiveGame {

    static String gameTitle;
    static String genre;
    static double price;
    static int releaseYear;
    static String developer;
    static String publisher;
    static boolean isMultiplayer;
    static int pegiRating;
    static double gameSize;
    static String gameMode;

    static boolean createGame(String title, String gen, double pr,
                              int year, String dev, String pub,
                              boolean multiplayer, int rating,
                              double size, String mode) {

        boolean isGameCreated = false;

        boolean isTitleValid = false;
        boolean isGenreValid = false;
        boolean isPriceValid = false;
        boolean isYearValid = false;
        boolean isDeveloperValid = false;
        boolean isPublisherValid = false;
        boolean isRatingValid = false;
        boolean isSizeValid = false;
        boolean isModeValid = false;

        if (title != null && !title.isEmpty()) {
            System.out.println("Game Title validated successfully...");
            gameTitle = title;
            isTitleValid = true;
        } else {
            System.out.println("Game Title is required...");
        }

        if (gen != null && !gen.isEmpty()) {
            System.out.println("Genre validated successfully...");
            genre = gen;
            isGenreValid = true;
        } else {
            System.out.println("Genre is required...");
        }

        if (pr > 0) {
            System.out.println("Price validated successfully...");
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price must be greater than 0...");
        }

        if (year > 2000) {
            System.out.println("Release Year validated successfully...");
            releaseYear = year;
            isYearValid = true;
        } else {
            System.out.println("Invalid Release Year...");
        }

        if (dev != null && !dev.isEmpty()) {
            System.out.println("Developer validated successfully...");
            developer = dev;
            isDeveloperValid = true;
        } else {
            System.out.println("Developer is required...");
        }

        if (pub != null && !pub.isEmpty()) {
            System.out.println("Publisher validated successfully...");
            publisher = pub;
            isPublisherValid = true;
        } else {
            System.out.println("Publisher is required...");
        }

        if (rating > 0 && rating <= 18) {
            System.out.println("PEGI Rating validated successfully...");
            pegiRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Invalid PEGI Rating...");
        }

        if (size > 0) {
            System.out.println("Game Size validated successfully...");
            gameSize = size;
            isSizeValid = true;
        } else {
            System.out.println("Game Size must be greater than 0...");
        }

        if (mode != null && !mode.isEmpty()) {
            System.out.println("Game Mode validated successfully...");
            gameMode = mode;
            isModeValid = true;
        } else {
            System.out.println("Game Mode is required...");
        }

        isMultiplayer = multiplayer; // boolean doesn't need validation

        if (isTitleValid && isGenreValid && isPriceValid &&
            isYearValid && isDeveloperValid && isPublisherValid &&
            isRatingValid && isSizeValid && isModeValid) {

            isGameCreated = true;
        }

        return isGameCreated;
    }

    static void getGameDetails() {

        System.out.println("The PS5 Game details are:");
        System.out.println("Game Title: " + gameTitle);
        System.out.println("Genre: " + genre);
        System.out.println("Price: " + price);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Developer: " + developer);
        System.out.println("Publisher: " + publisher);
        System.out.println("Is Multiplayer: " + isMultiplayer);
        System.out.println("PEGI Rating: " + pegiRating);
        System.out.println("Game Size (GB): " + gameSize);
        System.out.println("Game Mode: " + gameMode);
    }
}