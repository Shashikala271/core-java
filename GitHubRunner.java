class GitHubRunner {
    public static void main(String[] hub) {

        GitHub gh = new GitHub();

        GitHubAccount acc = new GitHubAccount();
        acc.setId(501);
        acc.setUsername("coder123");
        acc.setEmail("gh@gmail.com");
        acc.setRepositories(25);
        acc.setFollowers(100);

        boolean result = gh.createAccount(acc);
        System.out.println(result);

        gh.getDetails();
    }
}