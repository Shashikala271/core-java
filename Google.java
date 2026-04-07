class Google {

    GoogleAccount account;

    public boolean createAccount(GoogleAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isEmailValid = false;
        boolean isRecoveryValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }
        if (account.getEmail() != null && !account.getEmail().isEmpty()) {
            isEmailValid = true;
        }
        if (account.getRecoveryEmail() != null && !account.getRecoveryEmail().isEmpty()) {
            isRecoveryValid = true;
        }
        if (isIdValid && isEmailValid && isRecoveryValid) {
            this.account = account;
            isCreated = true;
        }
        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Email: " + account.getEmail());
            System.out.println("Recovery Email: " + account.getRecoveryEmail());
        } else {
            System.out.println("No account created");
        }
    }
}