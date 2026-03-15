class LensKartFrameRunner {

    public static void main(String[] frameinfo) {

        LensKart lensKart = new LensKart();

        lensKart.storeId = 1;
        lensKart.storeName = "LensKart Store";
        lensKart.location = "MG Road";
        lensKart.city = "Bangalore";
        lensKart.state = "Karnataka";
        lensKart.country = "India";
        lensKart.totalEmployees = 20;
        lensKart.totalFramesAvailable = 500;
        lensKart.totalCustomersPerDay = 150;
        lensKart.openingTime = "10 AM";
        lensKart.closingTime = "10 PM";
        lensKart.hasEyeTestService = true;
        lensKart.hasOnlineOrders = true;
        lensKart.hasHomeDelivery = true;
        lensKart.hasReturnPolicy = true;
        lensKart.storeManager = "Rahul";
        lensKart.establishedYear = 2018;
        lensKart.contactNumber = "9876543210";
        lensKart.dailyRevenue = 120000;
        lensKart.storeType = "Retail";

        


        Frame frame = new Frame();
        lensKart.frame=frame;
        frame.frameId = 101;
        frame.frameName = "Air Flex";
        frame.frameType = "Full Rim";
        frame.frameMaterial = "Titanium";
        frame.frameColor = "Black";
        frame.brandName = "LensKart";
        frame.framePrice = 3500;
        frame.frameWeight = 0.2;
        frame.frameShape = "Rectangle";
        frame.frameSize = "Medium";
        frame.isFlexible = true;
        frame.isLightWeight = true;
        frame.isWaterResistant = false;
        frame.lensCompatibility = "Power Lens";
        frame.manufacturer = "LensKart Pvt Ltd";
        frame.countryOfOrigin = "India";
        frame.warrantyYears = 1;
        frame.isAvailable = true;
        frame.stockQuantity = 80;
        frame.frameCategory = "Eyeglasses";

        lensKart.getLensKartDetails();
    }
}