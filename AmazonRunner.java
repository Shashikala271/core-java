class AmazonRunner {
    public static void main(String[] args) {

        Amazon amz = new Amazon();

        AmazonAccount acc = new AmazonAccount();
        acc.setId(401);
        acc.setUsername("shop_user");
        acc.setEmail("amz@gmail.com");
        acc.setAddress("Bangalore");
        acc.setPrimeMember(true);

        boolean result = amz.createAccount(acc);
        System.out.println(result);

        amz.getDetails();
    }
}

