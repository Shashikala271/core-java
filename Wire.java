class Wire{

    String brand;
    String type;
    String material;
    String color;
    String insulationType;
    String usage;
    String countryOfOrigin;

    int length;
    int thickness;
    int voltageRating;
    int currentCapacity;
    int warrantyYears;

    double price;
    double weight;
    double resistance;

    boolean isFlexible;
    boolean isWaterproof;
    boolean isFireResistant;
    boolean isInsulated;
    boolean isEcoFriendly;


public Wire(){

this( "Finolex",        
    "Copper",         
    "Metal",          
    "Black",          
    "PVC",            
    "Home Wiring",    
    "India",          
    100,              
    2,                
    220,              
    10,               
    2,                
    500.75,           
    1.5,              
    0.02,             
    true,             
    true,             
    true,             
    true,             
    true   );
System.out.println("Default constructor invoked....");
}
public Wire(String brand, String type, String material, String color, String insulationType,
         String usage, String countryOfOrigin, int length, int thickness, int voltageRating,
         int currentCapacity, int warrantyYears, double price, double weight, double resistance,
         boolean isFlexible, boolean isWaterproof, boolean isFireResistant,
         boolean isInsulated, boolean isEcoFriendly){
		 
System.out.println("Parameterized constructor invoked...");
		 
this.brand=brand;
this.type=type;
this.material=material;
this.color=color;
this.insulationType=insulationType;
this.usage=usage;
this.countryOfOrigin=countryOfOrigin;
this.length=length;
this.thickness=thickness;
this.voltageRating=voltageRating;
this.currentCapacity=currentCapacity;
this.warrantyYears=warrantyYears;
this.price=price;
this.weight=weight;
this.resistance=resistance;
this.isFlexible=isFlexible;
this.isWaterproof=isWaterproof;
this.isFireResistant=isFireResistant;
this.isInsulated=isInsulated;
this.isEcoFriendly=isEcoFriendly;
}
public void getWireDetails(){
System.out.println("The Wire details: ");
System.out.println("The brand name is : "+this.brand);
System.out.println("The wire type : "+this.type);
System.out.println("The wire material : "+this.material);
System.out.println("The wire color: "+this.color);
System.out.println("The insulationType : "+this.insulationType);
System.out.println("The usage : "+this.usage);
System.out.println("The countryOfOrigin : "+this.countryOfOrigin);
System.out.println("The length of wire : "+this.length);
System.out.println("The thickness : "+this.thickness);
System.out.println("The voltageRating : "+this.voltageRating);
System.out.println("The currentCapacity : "+this.currentCapacity);
System.out.println("The warrantyYears : "+this.warrantyYears);
System.out.println("The price : "+this.price);
System.out.println("The weight : "+this.weight);
System.out.println("The wire resistance: "+this.resistance);
System.out.println("The wire isFlexible : "+this.isFlexible);
System.out.println("The wire isWaterproof : "+this.isWaterproof);
System.out.println("The wire isFireResistant : "+this.isFireResistant);
System.out.println("The wire isInsulated : "+this.isInsulated);
System.out.println("The wire isEcoFriendly : "+this.isEcoFriendly);
	
	
}


}