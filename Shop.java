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
	
	
	public void getShopDetails(){
	 
	 System.out.println("-------");
	 System.out.println("The Shop details : ");
	 System.out.println("The shopName : "+this.shopName);
	 System.out.println("The shopType : "+this.shopType);
	 System.out.println("The ownerName : "+this.ownerName);
	 System.out.println("The floorNumber : "+this.floorNumber);
	 System.out.println("The shopNumber : "+this.shopNumber);
	 System.out.println("The shopArea :"+this.shopArea);
	 System.out.println("The totalEmployees: "+this.totalEmployees);
	 System.out.println("The openingTime: "+this.openingTime);
	 System.out.println("The closingTime : "+this.closingTime);
	 System.out.println("The dailySales : "+this.dailySales);
	 System.out.println("The shop hasOnlineService : "+this.hasOnlineService);
	 System.out.println("The has acceptsCardPayment : "+this.acceptsCardPayment);
	 System.out.println("The shop contactNumber : "+this.contactNumber);
	 System.out.println("The brandName : "+this.brandName);
	 System.out.println("The shop establishedYear : "+this.establishedYear);
	 System.out.println("The productCategory: "+this.productCategory);
	 System.out.println("The shop isOpen : "+this.isOpen);
	 System.out.println("The shop monthlyRent : "+this.monthlyRent);
	 System.out.println("The shop managerName : "+this.managerName);
	}

}