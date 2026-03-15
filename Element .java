class Element {

    int elementId;
    String elementName;
    String symbol;
    int atomicNumber;
    double atomicWeight;
    String elementType;
    String stateAtRoomTemp;
    String discoveredBy;
    int discoveryYear;
    String groupName;
    int periodNumber;
    String blockType;
    boolean isMetal;
    boolean isNonMetal;
    boolean isMetalloid;
    String color;
    double meltingPoint;
    double boilingPoint;
    String commonUses;
    String electronConfiguration;

    public void getElementDetails(){

        System.out.println("-------");
        System.out.println("The Element details : ");
        System.out.println("The elementName : "+this.elementName);
        System.out.println("The symbol : "+this.symbol);
        System.out.println("The atomicNumber : "+this.atomicNumber);
        System.out.println("The atomicWeight : "+this.atomicWeight);
        System.out.println("The elementType : "+this.elementType);
        System.out.println("The stateAtRoomTemp : "+this.stateAtRoomTemp);
        System.out.println("The discoveredBy : "+this.discoveredBy);
        System.out.println("The discoveryYear : "+this.discoveryYear);
        System.out.println("The groupName : "+this.groupName);
        System.out.println("The periodNumber : "+this.periodNumber);
        System.out.println("The blockType : "+this.blockType);
        System.out.println("The isMetal : "+this.isMetal);
        System.out.println("The isNonMetal : "+this.isNonMetal);
        System.out.println("The isMetalloid : "+this.isMetalloid);
        System.out.println("The color : "+this.color);
        System.out.println("The meltingPoint : "+this.meltingPoint);
        System.out.println("The boilingPoint : "+this.boilingPoint);
        System.out.println("The commonUses : "+this.commonUses);
        System.out.println("The electronConfiguration : "+this.electronConfiguration);
    }
}