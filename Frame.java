class Frame {

    int frameId;
    String frameName;
    String frameType;
    String frameMaterial;
    String frameColor;
    String brandName;
    double framePrice;
    double frameWeight;
    String frameShape;
    String frameSize;
    boolean isFlexible;
    boolean isLightWeight;
    boolean isWaterResistant;
    String lensCompatibility;
    String manufacturer;
    String countryOfOrigin;
    int warrantyYears;
    boolean isAvailable;
    int stockQuantity;
    String frameCategory;

    public void getFrameDetails(){

        System.out.println("-------");
        System.out.println("The Frame details : ");
        System.out.println("The frameName : "+this.frameName);
        System.out.println("The frameType : "+this.frameType);
        System.out.println("The frameMaterial : "+this.frameMaterial);
        System.out.println("The frameColor : "+this.frameColor);
        System.out.println("The brandName : "+this.brandName);
        System.out.println("The framePrice : "+this.framePrice);
        System.out.println("The frameWeight : "+this.frameWeight);
        System.out.println("The frameShape : "+this.frameShape);
        System.out.println("The frameSize : "+this.frameSize);
        System.out.println("The isFlexible : "+this.isFlexible);
        System.out.println("The isLightWeight : "+this.isLightWeight);
        System.out.println("The isWaterResistant : "+this.isWaterResistant);
        System.out.println("The lensCompatibility : "+this.lensCompatibility);
        System.out.println("The manufacturer : "+this.manufacturer);
        System.out.println("The countryOfOrigin : "+this.countryOfOrigin);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The isAvailable : "+this.isAvailable);
        System.out.println("The stockQuantity : "+this.stockQuantity);
        System.out.println("The frameCategory : "+this.frameCategory);
    }
}