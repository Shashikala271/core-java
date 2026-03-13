class Pocket{
    String type;
    int size;
    String color;
	
	Pocket(){
	System.out.println("Default Pocket constructor invoked..");
	
	}
	
	Pocket(String type, int size, String color) {
        System.out.println("Parameterized Pocket Constructor invoked...");
        this.type = type;
        this.size = size;
        this.color = color;
    }
}