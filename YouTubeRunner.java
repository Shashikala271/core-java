class YouTubeRunner {
    public static void main(String[] you) {

        YouTube yt = new YouTube();

        YouTubeAccount acc = new YouTubeAccount();
        acc.setId(201);
        acc.setChannelName("TechWorld");
        acc.setEmail("yt@gmail.com");
        acc.setSubscribers(10000);
        acc.setCategory("Education");

        boolean result = yt.createAccount(acc);
        System.out.println("Account created: " + result);

        yt.getDetails();
    }
}