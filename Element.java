class Element {

    int atomicNumber;
    String elementName;
    String symbol;
    String category;
    double atomicMass;
    int groupNumber;
    int periodNumber;
    String block;
    String stateAtRoomTemp;
    double meltingPoint;
    double boilingPoint;
    double density;
    String discoveredBy;
    int discoveryYear;
    boolean isMetal;
    boolean isNonMetal;
    boolean isRadioactive;
    String electronConfiguration;
    int valency;
    String status;

    public Element(int atomicNumber,String elementName,String symbol,String category,
    double atomicMass,int groupNumber,int periodNumber,String block,
    String stateAtRoomTemp,double meltingPoint,double boilingPoint,double density,
    String discoveredBy,int discoveryYear,boolean isMetal,boolean isNonMetal,
    boolean isRadioactive,String electronConfiguration,int valency,String status){

        this.atomicNumber=atomicNumber;
        this.elementName=elementName;
        this.symbol=symbol;
        this.category=category;
        this.atomicMass=atomicMass;
        this.groupNumber=groupNumber;
        this.periodNumber=periodNumber;
        this.block=block;
        this.stateAtRoomTemp=stateAtRoomTemp;
        this.meltingPoint=meltingPoint;
        this.boilingPoint=boilingPoint;
        this.density=density;
        this.discoveredBy=discoveredBy;
        this.discoveryYear=discoveryYear;
        this.isMetal=isMetal;
        this.isNonMetal=isNonMetal;
        this.isRadioactive=isRadioactive;
        this.electronConfiguration=electronConfiguration;
        this.valency=valency;
        this.status=status;
    }

    public void getElementDetails(){

        System.out.println("------");
        System.out.println("Element Details");
        System.out.println("atomicNumber : "+this.atomicNumber);
        System.out.println("elementName : "+this.elementName);
        System.out.println("symbol : "+this.symbol);
        System.out.println("category : "+this.category);
        System.out.println("atomicMass : "+this.atomicMass);
        System.out.println("groupNumber : "+this.groupNumber);
        System.out.println("periodNumber : "+this.periodNumber);
        System.out.println("block : "+this.block);
        System.out.println("stateAtRoomTemp : "+this.stateAtRoomTemp);
        System.out.println("meltingPoint : "+this.meltingPoint);
        System.out.println("boilingPoint : "+this.boilingPoint);
        System.out.println("density : "+this.density);
        System.out.println("discoveredBy : "+this.discoveredBy);
        System.out.println("discoveryYear : "+this.discoveryYear);
        System.out.println("isMetal : "+this.isMetal);
        System.out.println("isNonMetal : "+this.isNonMetal);
        System.out.println("isRadioactive : "+this.isRadioactive);
        System.out.println("electronConfiguration : "+this.electronConfiguration);
        System.out.println("valency : "+this.valency);
        System.out.println("status : "+this.status);
    }
}