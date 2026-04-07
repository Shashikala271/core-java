class RedditRunner {
    public static void main(String[] args) {

        Reddit reddit = new Reddit();

        RedditAccount acc = new RedditAccount();
        acc.setId(201);
        acc.setUsername("tech_guy");
        acc.setEmail("techguy@gmail.com");

        boolean result = reddit.createAccount(acc);
        System.out.println("Account created: " + result);

        reddit.getDetails();
    }
}