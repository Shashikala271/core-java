class InstagramRunner {
public static void main(String[] args) {
Instagram insta = new Instagram();

        InstagramAccount acc = new InstagramAccount();
        acc.setId(1);
        acc.setUsername("nikil");
        acc.setEmail("nikil@gmail.com");
        boolean result = insta.createAccount(acc);
        System.out.println("Account created: " + result);

        insta.getDetails();
    }
}