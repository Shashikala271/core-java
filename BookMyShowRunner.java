class BookMyShowRunner {
    public static void main(String[] show) {

        BookMyShow bms = new BookMyShow();

        BookMyShowAccount acc = new BookMyShowAccount();
        acc.setId(2501);
        acc.setName("MovieFan");
        acc.setEmail("bms@gmail.com");
        acc.setTicketsBooked(30);
        acc.setPreferredLanguage("English");

        System.out.println(bms.createAccount(acc));
        bms.getDetails();
    }
}


