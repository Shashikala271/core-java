class BookMyShow {

    BookMyShowAccount account;

    public boolean createAccount(BookMyShowAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }

        if (account.getName() != null && !account.getName().isEmpty()) {
            isNameValid = true;
        }

        if (account.getEmail() != null && !account.getEmail().isEmpty()) {
            isEmailValid = true;
        }

        if (isIdValid && isNameValid && isEmailValid) {
            this.account = account;
            isCreated = true;
        }

        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Name: " + account.getName());
            System.out.println("Email: " + account.getEmail());
        } else {
            System.out.println("No account created");
        }
    }
}