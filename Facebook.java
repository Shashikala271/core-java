class Facebook {
    FacebookAccount account;

    public boolean createAccount(FacebookAccount account) {
        if (account.getId() > 0 &&
            account.getUsername() != null &&
            account.getEmail() != null) {

            this.account = account;
            return true;
        }
        return false;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println(account.getUsername());
        }
    }
}