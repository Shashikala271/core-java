class Meesho {

    MeeshoAccount account;

    public boolean createAccount(MeeshoAccount account) {

        boolean isCreated = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isPhoneValid = false;

        if (account.getId() > 0) {
            isIdValid = true;
        }

        if (account.getName() != null && !account.getName().isEmpty()) {
            isNameValid = true;
        }

        if (account.getPhone() != null && !account.getPhone().isEmpty()) {
            isPhoneValid = true;
        }

        if (isIdValid && isNameValid && isPhoneValid) {
            this.account = account;
            isCreated = true;
        }

        return isCreated;
    }

    public void getDetails() {
        if (account != null) {
            System.out.println("Id: " + account.getId());
            System.out.println("Name: " + account.getName());
            System.out.println("Phone: " + account.getPhone());
        } else {
            System.out.println("No account created");
        }
    }
}