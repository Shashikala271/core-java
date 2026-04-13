class Fan{


int fanId;
Capacitor capacitor= new Capacitor();



Fan(){

System.out.println("Reference instance way intialiaztion invoked!!!!");
}


Fan(int fanId,Capacitor capacitor){
	System.out.println("Constructor instance Initailization...................");
	this.capacitor=capacitor;
	this.fanId=fanId;
	
}



public boolean createCapacitor(int fanId, Capacitor capacitor){
	
	this.capacitor=capacitor;
	
	
	boolean isCapacitorCreated=false;
	boolean isCapacitorIdValid=false;
	boolean isCapacitorNameValid=false;
	boolean isCapacitorUsesValid=false;
	
	if(capacitor.capacitorId>0){
		
	isCapacitorIdValid=true;
	}
	if(capacitor.capacitorName!=null&&!capacitor.capacitorName.isEmpty()){
		isCapacitorNameValid=true;
	}
	if(capacitor.uses!=null&&!capacitor.uses.isEmpty()){
		
		isCapacitorUsesValid=true;
	}
	
	
	isCapacitorCreated=true;
	
	return isCapacitorCreated;
	
}
public void getDetails(){

System.out.println("Details of fan : ");

System.out.println("Capacitor id : "+this.capacitor.capacitorId);
System.out.println("Capacitor name : "+this.capacitor.capacitorName);
System.out.println("Capacitor use : "+this.capacitor.uses);

}
}