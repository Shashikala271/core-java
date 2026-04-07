class TwitterRunner {
    public static void main(String[] twit) {

        Twitter tw = new Twitter();

        TwitterAccount acc = new TwitterAccount();
        acc.setId(601);
        acc.setHandle("@user");
        acc.setEmail("tw@gmail.com");
        acc.setFollowers(2000);
        acc.setVerified(true);

        boolean result = tw.createAccount(acc);
        System.out.println(result);

        tw.getDetails();
    }
}



