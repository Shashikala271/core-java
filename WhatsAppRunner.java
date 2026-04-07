class WhatsAppRunner {
    public static void main(String[] whatsapp) {
        WhatsApp wa = new WhatsApp();

        WhatsAppAccount acc = new WhatsAppAccount();
        acc.setId(801);
        acc.setName("User");
        acc.setPhone("9876543210");
        acc.setStatus("Available");
        acc.setBusiness(true);  
        boolean result = wa.createAccount(acc);
        System.out.println(result);

        wa.getDetails();
    }
}



