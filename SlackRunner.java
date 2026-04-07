class SlackRunner {
    public static void main(String[] loginonfo) {

        Slack obj = new Slack();

        SlackAccount acc = new SlackAccount();
        acc.setId(106);
        acc.setUsername("team_user");
        acc.setEmail("slack@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



