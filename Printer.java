class Printer{
	
	    static String brand = "HP";
        static String type = "Laser";
        static String printType = "color";
        static int printSpeed = 18;
        static String connectionType = "wireless";
        static float price = 18500f;
        static String connectivity = "WiFi";
        static String paperSize = "A4";
        static int rating = 4;
        static int warranty = 1;
		
public static void main(String[] print){
        /*String brand = "HP";
        String type = "Laser";
        String printType = "color";
        int printSpeed = 18;
        String connectionType = "wireless";
        float price = 18500f;
        String connectivity = "WiFi";
        String paperSize = "A4";
        int rating = 4;
        int warranty = 1;*/
		System.out.println("Printer brand name :"+brand);
		System.out.println(" Type : " +type);
		System.out.println("print type is :"+printType);
		System.out.println("Print speed : "+printSpeed);
		System.out.println("Printer Connection type : "+connectionType);
		System.out.println("Cost of the printer :"+ price);
		System.out.println("Connectivity is through :"+ connectivity);
		System.out.println("Paper size used in the printer is :"+paperSize);
		System.out.println("Rating is :"+rating);
		System.out.println("Warranty is : "+ warranty);
		
}
}