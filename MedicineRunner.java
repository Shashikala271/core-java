class MedicineRunner {

    public static void main(String[] med) {

        System.out.println("Started with Encapsulation.............");

        Medicine m1 = new Medicine();
        m1.setMedicineId(1);
        m1.setMedicineName("Paracetamol");
        m1.setManufacturer("CompanyA");
        m1.setPrice(50);
        m1.setExpiryDate("01-01-2027");
        m1.setQuantity(10);
        m1.setAvailable(true);

        System.out.println("Id: " + m1.getMedicineId());
        System.out.println("Name: " + m1.getMedicineName());
        System.out.println("Manufacturer: " + m1.getManufacturer());
        System.out.println("Price: " + m1.getPrice());
        System.out.println("Expiry: " + m1.getExpiryDate());
        System.out.println("Quantity: " + m1.getQuantity());
        System.out.println("Available: " + m1.isAvailable());
        System.out.println("--------------------------------");

        Medicine m2 = new Medicine();
        m2.setMedicineId(2);
        m2.setMedicineName("Ibuprofen");
        m2.setManufacturer("CompanyB");
        m2.setPrice(80);
        m2.setExpiryDate("02-02-2027");
        m2.setQuantity(20);
        m2.setAvailable(false);

        System.out.println("Id: " + m2.getMedicineId());
        System.out.println("Name: " + m2.getMedicineName());
        System.out.println("Manufacturer: " + m2.getManufacturer());
        System.out.println("Price: " + m2.getPrice());
        System.out.println("Expiry: " + m2.getExpiryDate());
        System.out.println("Quantity: " + m2.getQuantity());
        System.out.println("Available: " + m2.isAvailable());
        System.out.println("--------------------------------");

        Medicine m3 = new Medicine();
        m3.setMedicineId(3);
        m3.setMedicineName("Amoxicillin");
        m3.setManufacturer("CompanyC");
        m3.setPrice(120);
        m3.setExpiryDate("03-03-2027");
        m3.setQuantity(15);
        m3.setAvailable(true);

        System.out.println("Id: " + m3.getMedicineId());
        System.out.println("Name: " + m3.getMedicineName());
        System.out.println("Manufacturer: " + m3.getManufacturer());
        System.out.println("Price: " + m3.getPrice());
        System.out.println("Expiry: " + m3.getExpiryDate());
        System.out.println("Quantity: " + m3.getQuantity());
        System.out.println("Available: " + m3.isAvailable());
        System.out.println("--------------------------------");

        Medicine m4 = new Medicine();
        m4.setMedicineId(4);
        m4.setMedicineName("Cough Syrup");
        m4.setManufacturer("CompanyD");
        m4.setPrice(90);
        m4.setExpiryDate("04-04-2027");
        m4.setQuantity(25);
        m4.setAvailable(false);

        System.out.println("Id: " + m4.getMedicineId());
        System.out.println("Name: " + m4.getMedicineName());
        System.out.println("Manufacturer: " + m4.getManufacturer());
        System.out.println("Price: " + m4.getPrice());
        System.out.println("Expiry: " + m4.getExpiryDate());
        System.out.println("Quantity: " + m4.getQuantity());
        System.out.println("Available: " + m4.isAvailable());
        System.out.println("--------------------------------");

        Medicine m5 = new Medicine();
        m5.setMedicineId(5);
        m5.setMedicineName("Vitamin C");
        m5.setManufacturer("CompanyE");
        m5.setPrice(60);
        m5.setExpiryDate("05-05-2027");
        m5.setQuantity(30);
        m5.setAvailable(true);

        System.out.println("Id: " + m5.getMedicineId());
        System.out.println("Name: " + m5.getMedicineName());
        System.out.println("Manufacturer: " + m5.getManufacturer());
        System.out.println("Price: " + m5.getPrice());
        System.out.println("Expiry: " + m5.getExpiryDate());
        System.out.println("Quantity: " + m5.getQuantity());
        System.out.println("Available: " + m5.isAvailable());
        System.out.println("--------------------------------");
		
		Medicine m6 = new Medicine();
m6.setMedicineId(6);
m6.setMedicineName("Tablet6");
m6.setManufacturer("CompanyF");
m6.setPrice(70);
m6.setExpiryDate("06-06-2027");
m6.setQuantity(12);
m6.setAvailable(false);

System.out.println("Id: " + m6.getMedicineId());
System.out.println("Name: " + m6.getMedicineName());
System.out.println("Manufacturer: " + m6.getManufacturer());
System.out.println("Price: " + m6.getPrice());
System.out.println("Expiry: " + m6.getExpiryDate());
System.out.println("Quantity: " + m6.getQuantity());
System.out.println("Available: " + m6.isAvailable());
System.out.println("--------------------------------");

Medicine m7 = new Medicine();
m7.setMedicineId(7);
m7.setMedicineName("Tablet7");
m7.setManufacturer("CompanyG");
m7.setPrice(75);
m7.setExpiryDate("07-07-2027");
m7.setQuantity(14);
m7.setAvailable(true);

System.out.println("Id: " + m7.getMedicineId());
System.out.println("Name: " + m7.getMedicineName());
System.out.println("Manufacturer: " + m7.getManufacturer());
System.out.println("Price: " + m7.getPrice());
System.out.println("Expiry: " + m7.getExpiryDate());
System.out.println("Quantity: " + m7.getQuantity());
System.out.println("Available: " + m7.isAvailable());
System.out.println("--------------------------------");

Medicine m8 = new Medicine();
m8.setMedicineId(8);
m8.setMedicineName("Tablet8");
m8.setManufacturer("CompanyH");
m8.setPrice(85);
m8.setExpiryDate("08-08-2027");
m8.setQuantity(16);
m8.setAvailable(false);

System.out.println("Id: " + m8.getMedicineId());
System.out.println("Name: " + m8.getMedicineName());
System.out.println("Manufacturer: " + m8.getManufacturer());
System.out.println("Price: " + m8.getPrice());
System.out.println("Expiry: " + m8.getExpiryDate());
System.out.println("Quantity: " + m8.getQuantity());
System.out.println("Available: " + m8.isAvailable());
System.out.println("--------------------------------");

Medicine m9 = new Medicine();
m9.setMedicineId(9);
m9.setMedicineName("Tablet9");
m9.setManufacturer("CompanyI");
m9.setPrice(95);
m9.setExpiryDate("09-09-2027");
m9.setQuantity(18);
m9.setAvailable(true);

System.out.println("Id: " + m9.getMedicineId());
System.out.println("Name: " + m9.getMedicineName());
System.out.println("Manufacturer: " + m9.getManufacturer());
System.out.println("Price: " + m9.getPrice());
System.out.println("Expiry: " + m9.getExpiryDate());
System.out.println("Quantity: " + m9.getQuantity());
System.out.println("Available: " + m9.isAvailable());
System.out.println("--------------------------------");

Medicine m10 = new Medicine();
m10.setMedicineId(10);
m10.setMedicineName("Tablet10");
m10.setManufacturer("CompanyJ");
m10.setPrice(100);
m10.setExpiryDate("10-10-2027");
m10.setQuantity(20);
m10.setAvailable(false);

System.out.println("Id: " + m10.getMedicineId());
System.out.println("Name: " + m10.getMedicineName());
System.out.println("Manufacturer: " + m10.getManufacturer());
System.out.println("Price: " + m10.getPrice());
System.out.println("Expiry: " + m10.getExpiryDate());
System.out.println("Quantity: " + m10.getQuantity());
System.out.println("Available: " + m10.isAvailable());
System.out.println("--------------------------------");

Medicine m11 = new Medicine();
m11.setMedicineId(11);
m11.setMedicineName("Tablet11");
m11.setManufacturer("CompanyK");
m11.setPrice(110);
m11.setExpiryDate("11-11-2027");
m11.setQuantity(22);
m11.setAvailable(true);

System.out.println("Id: " + m11.getMedicineId());
System.out.println("Name: " + m11.getMedicineName());
System.out.println("Manufacturer: " + m11.getManufacturer());
System.out.println("Price: " + m11.getPrice());
System.out.println("Expiry: " + m11.getExpiryDate());
System.out.println("Quantity: " + m11.getQuantity());
System.out.println("Available: " + m11.isAvailable());
System.out.println("--------------------------------");

Medicine m12 = new Medicine();
m12.setMedicineId(12);
m12.setMedicineName("Tablet12");
m12.setManufacturer("CompanyL");
m12.setPrice(120);
m12.setExpiryDate("12-12-2027");
m12.setQuantity(24);
m12.setAvailable(false);

System.out.println("Id: " + m12.getMedicineId());
System.out.println("Name: " + m12.getMedicineName());
System.out.println("Manufacturer: " + m12.getManufacturer());
System.out.println("Price: " + m12.getPrice());
System.out.println("Expiry: " + m12.getExpiryDate());
System.out.println("Quantity: " + m12.getQuantity());
System.out.println("Available: " + m12.isAvailable());
System.out.println("--------------------------------");

Medicine m13 = new Medicine();
m13.setMedicineId(13);
m13.setMedicineName("Tablet13");
m13.setManufacturer("CompanyM");
m13.setPrice(130);
m13.setExpiryDate("13-01-2028");
m13.setQuantity(26);
m13.setAvailable(true);

System.out.println("Id: " + m13.getMedicineId());
System.out.println("Name: " + m13.getMedicineName());
System.out.println("Manufacturer: " + m13.getManufacturer());
System.out.println("Price: " + m13.getPrice());
System.out.println("Expiry: " + m13.getExpiryDate());
System.out.println("Quantity: " + m13.getQuantity());
System.out.println("Available: " + m13.isAvailable());
System.out.println("--------------------------------");

Medicine m14 = new Medicine();
m14.setMedicineId(14);
m14.setMedicineName("Tablet14");
m14.setManufacturer("CompanyN");
m14.setPrice(140);
m14.setExpiryDate("14-02-2028");
m14.setQuantity(28);
m14.setAvailable(false);

System.out.println("Id: " + m14.getMedicineId());
System.out.println("Name: " + m14.getMedicineName());
System.out.println("Manufacturer: " + m14.getManufacturer());
System.out.println("Price: " + m14.getPrice());
System.out.println("Expiry: " + m14.getExpiryDate());
System.out.println("Quantity: " + m14.getQuantity());
System.out.println("Available: " + m14.isAvailable());
System.out.println("--------------------------------");

Medicine m15 = new Medicine();
m15.setMedicineId(15);
m15.setMedicineName("Tablet15");
m15.setManufacturer("CompanyO");
m15.setPrice(150);
m15.setExpiryDate("15-03-2028");
m15.setQuantity(30);
m15.setAvailable(true);

System.out.println("Id: " + m15.getMedicineId());
System.out.println("Name: " + m15.getMedicineName());
System.out.println("Manufacturer: " + m15.getManufacturer());
System.out.println("Price: " + m15.getPrice());
System.out.println("Expiry: " + m15.getExpiryDate());
System.out.println("Quantity: " + m15.getQuantity());
System.out.println("Available: " + m15.isAvailable());
System.out.println("--------------------------------");

Medicine m16 = new Medicine();
m16.setMedicineId(16);
m16.setMedicineName("Tablet16");
m16.setManufacturer("CompanyP");
m16.setPrice(160);
m16.setExpiryDate("16-04-2028");
m16.setQuantity(32);
m16.setAvailable(false);

System.out.println("Id: " + m16.getMedicineId());
System.out.println("Name: " + m16.getMedicineName());
System.out.println("Manufacturer: " + m16.getManufacturer());
System.out.println("Price: " + m16.getPrice());
System.out.println("Expiry: " + m16.getExpiryDate());
System.out.println("Quantity: " + m16.getQuantity());
System.out.println("Available: " + m16.isAvailable());
System.out.println("--------------------------------");

Medicine m17 = new Medicine();
m17.setMedicineId(17);
m17.setMedicineName("Tablet17");
m17.setManufacturer("CompanyQ");
m17.setPrice(170);
m17.setExpiryDate("17-05-2028");
m17.setQuantity(34);
m17.setAvailable(true);

System.out.println("Id: " + m17.getMedicineId());
System.out.println("Name: " + m17.getMedicineName());
System.out.println("Manufacturer: " + m17.getManufacturer());
System.out.println("Price: " + m17.getPrice());
System.out.println("Expiry: " + m17.getExpiryDate());
System.out.println("Quantity: " + m17.getQuantity());
System.out.println("Available: " + m17.isAvailable());
System.out.println("--------------------------------");

Medicine m18 = new Medicine();
m18.setMedicineId(18);
m18.setMedicineName("Tablet18");
m18.setManufacturer("CompanyR");
m18.setPrice(180);
m18.setExpiryDate("18-06-2028");
m18.setQuantity(36);
m18.setAvailable(false);

System.out.println("Id: " + m18.getMedicineId());
System.out.println("Name: " + m18.getMedicineName());
System.out.println("Manufacturer: " + m18.getManufacturer());
System.out.println("Price: " + m18.getPrice());
System.out.println("Expiry: " + m18.getExpiryDate());
System.out.println("Quantity: " + m18.getQuantity());
System.out.println("Available: " + m18.isAvailable());
System.out.println("--------------------------------");

Medicine m19 = new Medicine();
m19.setMedicineId(19);
m19.setMedicineName("Tablet19");
m19.setManufacturer("CompanyS");
m19.setPrice(190);
m19.setExpiryDate("19-07-2028");
m19.setQuantity(38);
m19.setAvailable(true);

System.out.println("Id: " + m19.getMedicineId());
System.out.println("Name: " + m19.getMedicineName());
System.out.println("Manufacturer: " + m19.getManufacturer());
System.out.println("Price: " + m19.getPrice());
System.out.println("Expiry: " + m19.getExpiryDate());
System.out.println("Quantity: " + m19.getQuantity());
System.out.println("Available: " + m19.isAvailable());
System.out.println("--------------------------------");

Medicine m20 = new Medicine();
m20.setMedicineId(20);
m20.setMedicineName("Tablet20");
m20.setManufacturer("CompanyT");
m20.setPrice(200);
m20.setExpiryDate("20-08-2028");
m20.setQuantity(40);
m20.setAvailable(false);

System.out.println("Id: " + m20.getMedicineId());
System.out.println("Name: " + m20.getMedicineName());
System.out.println("Manufacturer: " + m20.getManufacturer());
System.out.println("Price: " + m20.getPrice());
System.out.println("Expiry: " + m20.getExpiryDate());
System.out.println("Quantity: " + m20.getQuantity());
System.out.println("Available: " + m20.isAvailable());
System.out.println("--------------------------------");

    }
}