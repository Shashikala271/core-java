class Frame {

    int frameId;
    String frameName;
    String frameType;
    String material;
    String color;
    double price;
    int size;
    String shape;
    boolean flexible;
    boolean lightweight;
    String brand;
    int warrantyYears;
    String lensCompatibility;
    boolean blueLightFilter;
    String countryOfOrigin;
    int manufacturingYear;
    String genderType;
    String usageType;
    int rating;
    String frameStatus;

    public Frame(int frameId,String frameName,String frameType,String material,
    String color,double price,int size,String shape,boolean flexible,
    boolean lightweight,String brand,int warrantyYears,String lensCompatibility,
    boolean blueLightFilter,String countryOfOrigin,int manufacturingYear,
    String genderType,String usageType,int rating,String frameStatus){

        this.frameId=frameId;
        this.frameName=frameName;
        this.frameType=frameType;
        this.material=material;
        this.color=color;
        this.price=price;
        this.size=size;
        this.shape=shape;
        this.flexible=flexible;
        this.lightweight=lightweight;
        this.brand=brand;
        this.warrantyYears=warrantyYears;
        this.lensCompatibility=lensCompatibility;
        this.blueLightFilter=blueLightFilter;
        this.countryOfOrigin=countryOfOrigin;
        this.manufacturingYear=manufacturingYear;
        this.genderType=genderType;
        this.usageType=usageType;
        this.rating=rating;
        this.frameStatus=frameStatus;
    }

    public void getFrameDetails(){

        System.out.println("frameId : "+this.frameId);
        System.out.println("frameName : "+this.frameName);
        System.out.println("frameType : "+this.frameType);
        System.out.println("material : "+this.material);
        System.out.println("color : "+this.color);
        System.out.println("price : "+this.price);
        System.out.println("size : "+this.size);
        System.out.println("shape : "+this.shape);
        System.out.println("flexible : "+this.flexible);
        System.out.println("lightweight : "+this.lightweight);
        System.out.println("brand : "+this.brand);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("lensCompatibility : "+this.lensCompatibility);
        System.out.println("blueLightFilter : "+this.blueLightFilter);
        System.out.println("countryOfOrigin : "+this.countryOfOrigin);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("genderType : "+this.genderType);
        System.out.println("usageType : "+this.usageType);
        System.out.println("rating : "+this.rating);
        System.out.println("frameStatus : "+this.frameStatus);
    }
}