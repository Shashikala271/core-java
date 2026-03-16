class Shop {

    int shopId;
    String shopName;
    String shopType;
    String ownerName;
    int floorNumber;
    int shopNumber;
    String shopArea;
    int totalEmployees;
    String openingTime;
    String closingTime;
    double dailySales;
    boolean hasOnlineService;
    boolean acceptsCardPayment;
    String contactNumber;
    String brandName;
    int establishedYear;
    String productCategory;
    boolean isOpen;
    double monthlyRent;
    String managerName;

    public Shop(int shopId,String shopName,String shopType,String ownerName,
    int floorNumber,int shopNumber,String shopArea,int totalEmployees,
    String openingTime,String closingTime,double dailySales,
    boolean hasOnlineService,boolean acceptsCardPayment,String contactNumber,
    String brandName,int establishedYear,String productCategory,
    boolean isOpen,double monthlyRent,String managerName){

        this.shopId=shopId;
        this.shopName=shopName;
        this.shopType=shopType;
        this.ownerName=ownerName;
        this.floorNumber=floorNumber;
        this.shopNumber=shopNumber;
        this.shopArea=shopArea;
        this.totalEmployees=totalEmployees;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.dailySales=dailySales;
        this.hasOnlineService=hasOnlineService;
        this.acceptsCardPayment=acceptsCardPayment;
        this.contactNumber=contactNumber;
        this.brandName=brandName;
        this.establishedYear=establishedYear;
        this.productCategory=productCategory;
        this.isOpen=isOpen;
        this.monthlyRent=monthlyRent;
        this.managerName=managerName;
    }

    public void getShopDetails(){

        System.out.println("-------");
        System.out.println("Shop Details");
        System.out.println("shopId : "+this.shopId);
        System.out.println("shopName : "+this.shopName);
        System.out.println("shopType : "+this.shopType);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("floorNumber : "+this.floorNumber);
        System.out.println("shopNumber : "+this.shopNumber);
        System.out.println("shopArea : "+this.shopArea);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("dailySales : "+this.dailySales);
        System.out.println("hasOnlineService : "+this.hasOnlineService);
        System.out.println("acceptsCardPayment : "+this.acceptsCardPayment);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("brandName : "+this.brandName);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("productCategory : "+this.productCategory);
        System.out.println("isOpen : "+this.isOpen);
        System.out.println("monthlyRent : "+this.monthlyRent);
        System.out.println("managerName : "+this.managerName);
    }
}