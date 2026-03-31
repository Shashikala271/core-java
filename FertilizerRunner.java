class FertilizerRunner {

    public static void main(String[] ferti) {

        System.out.println("Started with Encapsulation.............");

        Fertilizer f1 = new Fertilizer();
        f1.setFertilizerId(1);
        f1.setFertilizerName("Urea");
        f1.setType("Nitrogen");
        f1.setBrand("IFFCO");
        f1.setPrice(300);
        f1.setQuantity(50);
        f1.setOrganic(false);

        System.out.println("Id: " + f1.getFertilizerId());
        System.out.println("Name: " + f1.getFertilizerName());
        System.out.println("Type: " + f1.getType());
        System.out.println("Brand: " + f1.getBrand());
        System.out.println("Price: " + f1.getPrice());
        System.out.println("Quantity: " + f1.getQuantity());
        System.out.println("Organic: " + f1.isOrganic());
        System.out.println("--------------------------------");

        Fertilizer f2 = new Fertilizer();
        f2.setFertilizerId(2);
        f2.setFertilizerName("DAP");
        f2.setType("Phosphate");
        f2.setBrand("Coromandel");
        f2.setPrice(1200);
        f2.setQuantity(50);
        f2.setOrganic(false);

        System.out.println("Id: " + f2.getFertilizerId());
        System.out.println("Name: " + f2.getFertilizerName());
        System.out.println("Type: " + f2.getType());
        System.out.println("Brand: " + f2.getBrand());
        System.out.println("Price: " + f2.getPrice());
        System.out.println("Quantity: " + f2.getQuantity());
        System.out.println("Organic: " + f2.isOrganic());
        System.out.println("--------------------------------");

        Fertilizer f3 = new Fertilizer();
        f3.setFertilizerId(3);
        f3.setFertilizerName("Potash");
        f3.setType("Potassium");
        f3.setBrand("Tata");
        f3.setPrice(900);
        f3.setQuantity(40);
        f3.setOrganic(false);

        System.out.println("Id: " + f3.getFertilizerId());
        System.out.println("Name: " + f3.getFertilizerName());
        System.out.println("Type: " + f3.getType());
        System.out.println("Brand: " + f3.getBrand());
        System.out.println("Price: " + f3.getPrice());
        System.out.println("Quantity: " + f3.getQuantity());
        System.out.println("Organic: " + f3.isOrganic());
        System.out.println("--------------------------------");

        Fertilizer f4 = new Fertilizer();
        f4.setFertilizerId(4);
        f4.setFertilizerName("Compost");
        f4.setType("Organic");
        f4.setBrand("Local");
        f4.setPrice(500);
        f4.setQuantity(30);
        f4.setOrganic(true);

        System.out.println("Id: " + f4.getFertilizerId());
        System.out.println("Name: " + f4.getFertilizerName());
        System.out.println("Type: " + f4.getType());
        System.out.println("Brand: " + f4.getBrand());
        System.out.println("Price: " + f4.getPrice());
        System.out.println("Quantity: " + f4.getQuantity());
        System.out.println("Organic: " + f4.isOrganic());
        System.out.println("--------------------------------");

        Fertilizer f5 = new Fertilizer();
        f5.setFertilizerId(5);
        f5.setFertilizerName("Vermicompost");
        f5.setType("Organic");
        f5.setBrand("GreenGrow");
        f5.setPrice(700);
        f5.setQuantity(25);
        f5.setOrganic(true);

        System.out.println("Id: " + f5.getFertilizerId());
        System.out.println("Name: " + f5.getFertilizerName());
        System.out.println("Type: " + f5.getType());
        System.out.println("Brand: " + f5.getBrand());
        System.out.println("Price: " + f5.getPrice());
        System.out.println("Quantity: " + f5.getQuantity());
        System.out.println("Organic: " + f5.isOrganic());
        System.out.println("--------------------------------");

Fertilizer f6 = new Fertilizer();
f6.setFertilizerId(6);
f6.setFertilizerName("AmmoniumSulphate");
f6.setType("Nitrogen");
f6.setBrand("IFFCO");
f6.setPrice(400);
f6.setQuantity(45);
f6.setOrganic(false);

System.out.println("Id: " + f6.getFertilizerId());
System.out.println("Name: " + f6.getFertilizerName());
System.out.println("Type: " + f6.getType());
System.out.println("Brand: " + f6.getBrand());
System.out.println("Price: " + f6.getPrice());
System.out.println("Quantity: " + f6.getQuantity());
System.out.println("Organic: " + f6.isOrganic());
System.out.println("--------------------------------");

Fertilizer f7 = new Fertilizer();
f7.setFertilizerId(7);
f7.setFertilizerName("NPK");
f7.setType("Mixed");
f7.setBrand("Tata");
f7.setPrice(1100);
f7.setQuantity(50);
f7.setOrganic(false);

System.out.println("Id: " + f7.getFertilizerId());
System.out.println("Name: " + f7.getFertilizerName());
System.out.println("Type: " + f7.getType());
System.out.println("Brand: " + f7.getBrand());
System.out.println("Price: " + f7.getPrice());
System.out.println("Quantity: " + f7.getQuantity());
System.out.println("Organic: " + f7.isOrganic());
System.out.println("--------------------------------");

Fertilizer f8 = new Fertilizer();
f8.setFertilizerId(8);
f8.setFertilizerName("BoneMeal");
f8.setType("Phosphate");
f8.setBrand("OrganicFarm");
f8.setPrice(600);
f8.setQuantity(20);
f8.setOrganic(true);

System.out.println("Id: " + f8.getFertilizerId());
System.out.println("Name: " + f8.getFertilizerName());
System.out.println("Type: " + f8.getType());
System.out.println("Brand: " + f8.getBrand());
System.out.println("Price: " + f8.getPrice());
System.out.println("Quantity: " + f8.getQuantity());
System.out.println("Organic: " + f8.isOrganic());
System.out.println("--------------------------------");

Fertilizer f9 = new Fertilizer();
f9.setFertilizerId(9);
f9.setFertilizerName("NeemCake");
f9.setType("Organic");
f9.setBrand("GreenGrow");
f9.setPrice(650);
f9.setQuantity(30);
f9.setOrganic(true);

System.out.println("Id: " + f9.getFertilizerId());
System.out.println("Name: " + f9.getFertilizerName());
System.out.println("Type: " + f9.getType());
System.out.println("Brand: " + f9.getBrand());
System.out.println("Price: " + f9.getPrice());
System.out.println("Quantity: " + f9.getQuantity());
System.out.println("Organic: " + f9.isOrganic());
System.out.println("--------------------------------");

Fertilizer f10 = new Fertilizer();
f10.setFertilizerId(10);
f10.setFertilizerName("SuperPhosphate");
f10.setType("Phosphate");
f10.setBrand("Coromandel");
f10.setPrice(950);
f10.setQuantity(40);
f10.setOrganic(false);

System.out.println("Id: " + f10.getFertilizerId());
System.out.println("Name: " + f10.getFertilizerName());
System.out.println("Type: " + f10.getType());
System.out.println("Brand: " + f10.getBrand());
System.out.println("Price: " + f10.getPrice());
System.out.println("Quantity: " + f10.getQuantity());
System.out.println("Organic: " + f10.isOrganic());
System.out.println("--------------------------------");

Fertilizer f11 = new Fertilizer();
f11.setFertilizerId(11);
f11.setFertilizerName("UreaPlus");
f11.setType("Nitrogen");
f11.setBrand("IFFCO");
f11.setPrice(350);
f11.setQuantity(50);
f11.setOrganic(false);

System.out.println("Id: " + f11.getFertilizerId());
System.out.println("Name: " + f11.getFertilizerName());
System.out.println("Type: " + f11.getType());
System.out.println("Brand: " + f11.getBrand());
System.out.println("Price: " + f11.getPrice());
System.out.println("Quantity: " + f11.getQuantity());
System.out.println("Organic: " + f11.isOrganic());
System.out.println("--------------------------------");

Fertilizer f12 = new Fertilizer();
f12.setFertilizerId(12);
f12.setFertilizerName("LiquidFertilizer");
f12.setType("Mixed");
f12.setBrand("AgroTech");
f12.setPrice(800);
f12.setQuantity(15);
f12.setOrganic(true);

System.out.println("Id: " + f12.getFertilizerId());
System.out.println("Name: " + f12.getFertilizerName());
System.out.println("Type: " + f12.getType());
System.out.println("Brand: " + f12.getBrand());
System.out.println("Price: " + f12.getPrice());
System.out.println("Quantity: " + f12.getQuantity());
System.out.println("Organic: " + f12.isOrganic());
System.out.println("--------------------------------");

Fertilizer f13 = new Fertilizer();
f13.setFertilizerId(13);
f13.setFertilizerName("SeaweedExtract");
f13.setType("Organic");
f13.setBrand("BioGrow");
f13.setPrice(1200);
f13.setQuantity(10);
f13.setOrganic(true);

System.out.println("Id: " + f13.getFertilizerId());
System.out.println("Name: " + f13.getFertilizerName());
System.out.println("Type: " + f13.getType());
System.out.println("Brand: " + f13.getBrand());
System.out.println("Price: " + f13.getPrice());
System.out.println("Quantity: " + f13.getQuantity());
System.out.println("Organic: " + f13.isOrganic());
System.out.println("--------------------------------");

Fertilizer f14 = new Fertilizer();
f14.setFertilizerId(14);
f14.setFertilizerName("FishEmulsion");
f14.setType("Organic");
f14.setBrand("NatureFarm");
f14.setPrice(900);
f14.setQuantity(12);
f14.setOrganic(true);

System.out.println("Id: " + f14.getFertilizerId());
System.out.println("Name: " + f14.getFertilizerName());
System.out.println("Type: " + f14.getType());
System.out.println("Brand: " + f14.getBrand());
System.out.println("Price: " + f14.getPrice());
System.out.println("Quantity: " + f14.getQuantity());
System.out.println("Organic: " + f14.isOrganic());
System.out.println("--------------------------------");

Fertilizer f15 = new Fertilizer();
f15.setFertilizerId(15);
f15.setFertilizerName("ZincSulphate");
f15.setType("Micronutrient");
f15.setBrand("AgroTech");
f15.setPrice(700);
f15.setQuantity(25);
f15.setOrganic(false);

System.out.println("Id: " + f15.getFertilizerId());
System.out.println("Name: " + f15.getFertilizerName());
System.out.println("Type: " + f15.getType());
System.out.println("Brand: " + f15.getBrand());
System.out.println("Price: " + f15.getPrice());
System.out.println("Quantity: " + f15.getQuantity());
System.out.println("Organic: " + f15.isOrganic());
System.out.println("--------------------------------");

Fertilizer f16 = new Fertilizer();
f16.setFertilizerId(16);
f16.setFertilizerName("MagnesiumSulphate");
f16.setType("Micronutrient");
f16.setBrand("Coromandel");
f16.setPrice(750);
f16.setQuantity(20);
f16.setOrganic(false);

System.out.println("Id: " + f16.getFertilizerId());
System.out.println("Name: " + f16.getFertilizerName());
System.out.println("Type: " + f16.getType());
System.out.println("Brand: " + f16.getBrand());
System.out.println("Price: " + f16.getPrice());
System.out.println("Quantity: " + f16.getQuantity());
System.out.println("Organic: " + f16.isOrganic());
System.out.println("--------------------------------");

Fertilizer f17 = new Fertilizer();
f17.setFertilizerId(17);
f17.setFertilizerName("CalciumNitrate");
f17.setType("Nitrogen");
f17.setBrand("Tata");
f17.setPrice(850);
f17.setQuantity(30);
f17.setOrganic(false);

System.out.println("Id: " + f17.getFertilizerId());
System.out.println("Name: " + f17.getFertilizerName());
System.out.println("Type: " + f17.getType());
System.out.println("Brand: " + f17.getBrand());
System.out.println("Price: " + f17.getPrice());
System.out.println("Quantity: " + f17.getQuantity());
System.out.println("Organic: " + f17.isOrganic());
System.out.println("--------------------------------");

Fertilizer f18 = new Fertilizer();
f18.setFertilizerId(18);
f18.setFertilizerName("BioFertilizer");
f18.setType("Organic");
f18.setBrand("GreenGrow");
f18.setPrice(600);
f18.setQuantity(18);
f18.setOrganic(true);

System.out.println("Id: " + f18.getFertilizerId());
System.out.println("Name: " + f18.getFertilizerName());
System.out.println("Type: " + f18.getType());
System.out.println("Brand: " + f18.getBrand());
System.out.println("Price: " + f18.getPrice());
System.out.println("Quantity: " + f18.getQuantity());
System.out.println("Organic: " + f18.isOrganic());
System.out.println("--------------------------------");

Fertilizer f19 = new Fertilizer();
f19.setFertilizerId(19);
f19.setFertilizerName("PotassiumNitrate");
f19.setType("Potassium");
f19.setBrand("IFFCO");
f19.setPrice(1000);
f19.setQuantity(35);
f19.setOrganic(false);

System.out.println("Id: " + f19.getFertilizerId());
System.out.println("Name: " + f19.getFertilizerName());
System.out.println("Type: " + f19.getType());
System.out.println("Brand: " + f19.getBrand());
System.out.println("Price: " + f19.getPrice());
System.out.println("Quantity: " + f19.getQuantity());
System.out.println("Organic: " + f19.isOrganic());
System.out.println("--------------------------------");

Fertilizer f20 = new Fertilizer();
f20.setFertilizerId(20);
f20.setFertilizerName("DAPPlus");
f20.setType("Phosphate");
f20.setBrand("Coromandel");
f20.setPrice(1250);
f20.setQuantity(50);
f20.setOrganic(false);

System.out.println("Id: " + f20.getFertilizerId());
System.out.println("Name: " + f20.getFertilizerName());
System.out.println("Type: " + f20.getType());
System.out.println("Brand: " + f20.getBrand());
System.out.println("Price: " + f20.getPrice());
System.out.println("Quantity: " + f20.getQuantity());
System.out.println("Organic: " + f20.isOrganic());
System.out.println("--------------------------------");


    }
}