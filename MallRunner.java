class MallRunner{

public static void main(String[] mallinfo){


Mall mall = new Mall();

        mall.mallId = 101;
        mall.mallName = "Orion Mall";
        mall.location = "Rajajinagar";
        mall.city = "Bangalore";
        mall.state = "Karnataka";
        mall.totalFloors = 5;
        mall.totalShops = 120;
        mall.parkingCapacity = 500;
        mall.totalArea = 200000;
        mall.openingTime = "10 AM";
        mall.closingTime = "10 PM";
        mall.hasFoodCourt = true;
        mall.hasCinema = true;
        mall.hasGamingZone = true;
        mall.hasParking = true;
        mall.ownerName = "Brigade Group";
        mall.establishedYear = 2012;
        mall.securityAgency = "SecurePlus";
        mall.contactNumber = "9876543210";
        mall.maintenanceCost = 150000;


        Shop shop = new Shop();
        mall.shop=shop;
        shop.shopId = 1;
        shop.shopName = "Nike Store";
        shop.shopType = "Sports";
        shop.ownerName = "Ramesh";
        shop.floorNumber = 2;
        shop.shopNumber = 210;
        shop.shopArea = "1200";
        shop.totalEmployees = 8;
        shop.openingTime = "10 AM";
        shop.closingTime = "10 PM";
        shop.dailySales = 50000;
        shop.hasOnlineService = true;
        shop.acceptsCardPayment = true;
        shop.contactNumber = "9123456780";
        shop.brandName = "Nike";
        shop.establishedYear = 2018;
        shop.productCategory = "Shoes";
        shop.isOpen = true;
        shop.monthlyRent = 80000;
        shop.managerName = "Suresh";
		
		mall.getMallDetails();

}

}