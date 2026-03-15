class PcHardwareRunner {

    public static void main(String[] args) {

        Pc pc = new Pc();

        pc.pcId = 1;
        pc.pcName = "Gaming PC";
        pc.processor = "Intel i7";
        pc.ramSize = 16;
        pc.storageSize = 512;
        pc.storageType = "SSD";
        pc.graphicsCard = "NVIDIA RTX 3060";
        pc.motherboard = "ASUS B550";
        pc.operatingSystem = "Windows 11";
        pc.price = 85000;
        pc.brand = "Dell";
        pc.model = "G5";
        pc.warrantyYears = 2;
        pc.isGamingPc = true;
        pc.isPortable = false;
        pc.color = "Black";
        pc.weight = 8.5;
        pc.releaseYear = "2024";
        pc.isAvailable = true;
        pc.manufacturer = "Dell";

        


        Hardware hardware = new Hardware();
        pc.hardware=hardware;
        hardware.hardwareId = 101;
        hardware.hardwareName = "Keyboard";
        hardware.hardwareType = "Input Device";
        hardware.manufacturer = "Logitech";
        hardware.modelNumber = "K120";
        hardware.compatibility = "Windows/Mac";
        hardware.warrantyYears = 1;
        hardware.price = 1200;
        hardware.weight = 0.5;
        hardware.color = "Black";
        hardware.isWireless = false;
        hardware.isPortable = true;
        hardware.connectionType = "USB";
        hardware.powerConsumption = "Low";
        hardware.releaseDate = "2023";
        hardware.countryOfOrigin = "USA";
        hardware.isAvailable = true;
        hardware.stockQuantity = 50;
        hardware.supplierName = "TechSupply";
        hardware.hardwareCategory = "Peripheral";

        pc.getPcDetails();
    }
}