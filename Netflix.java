class Netflix {

    NetflixAccount account;

    public boolean createAccount(NetflixAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isEmailValid = false;
        boolean isPlanValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }
        if (account.getEmail() != null && !account.getEmail().isEmpty()) {
            isEmailValid = true;
        }
        if (account.getPlan() != null && !account.getPlan().isEmpty()) {
            isPlanValid = true;
        }
        if (isIdValid && isEmailValid && isPlanValid) {
            this.account = account;
            isCreated = true;
        }
        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Email: " + account.getEmail());
            System.out.println("Plan: " + account.getPlan());
        } else {
            System.out.println("No account created");
        }
    }
}