class PaytmRunner {
    public static void main(String[] pay) {

        Paytm pt = new Paytm();

        PaytmAccount acc = new PaytmAccount();
        acc.setId(2301);
        acc.setName("User");
        acc.setPhone("9876543210");
        acc.setBalance(5000);
        acc.setKycCompleted(true);

        System.out.println(pt.createAccount(acc));
        pt.getDetails();
    }
}

