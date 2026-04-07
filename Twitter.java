class Twitter {

    TwitterAccount account;

    public boolean createAccount(TwitterAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isHandleValid = false;
        boolean isEmailValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }
        if (account.getHandle() != null && !account.getHandle().isEmpty()) {
            isHandleValid = true;
        }
        if (account.getEmail() != null && !account.getEmail().isEmpty()) {
            isEmailValid = true;
        }
        if (isIdValid && isHandleValid && isEmailValid) {
            this.account = account;
            isCreated = true;
        }
        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Handle: " + account.getHandle());
            System.out.println("Email: " + account.getEmail());
        } else {
            System.out.println("No account created");
        }
    }
}