class SpotifyRunner {
    public static void main(String[] login) {

        Spotify sp = new Spotify();

        SpotifyAccount acc = new SpotifyAccount();
        acc.setId(1401);
        acc.setUsername("music_user");
        acc.setEmail("sp@gmail.com");
        acc.setSubscriptionType("Premium");
        acc.setPlaylists(25);

        System.out.println(sp.createAccount(acc));
        sp.getDetails();
    }
}



