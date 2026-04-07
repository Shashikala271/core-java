class YouTube {

    YouTubeAccount account;

    public boolean createAccount(YouTubeAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isChannelValid = false;
        boolean isEmailValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }
        if (account.getChannelName() != null && !account.getChannelName().isEmpty()) {
            isChannelValid = true;
        }
        if (account.getEmail() != null && !account.getEmail().isEmpty()) {
            isEmailValid = true;
        }
        if (isIdValid && isChannelValid && isEmailValid) {
            this.account = account;
            isCreated = true;
        }
        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Channel: " + account.getChannelName());
            System.out.println("Email: " + account.getEmail());
        } else {
            System.out.println("No account created");
        }
    }
}