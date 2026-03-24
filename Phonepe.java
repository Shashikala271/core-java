class Phonepe{

String  insuranceNames[]=new String[27];
int index;


public boolean addInsuranceName(String insuranceName){

boolean isInsuranceNameAdded=false;
if(insuranceName!=null&&!insuranceName.isEmpty()){
insuranceNames[index]=insuranceName;
index++;
isInsuranceNameAdded=true;
}else{
System.out.println("Provide valid insuranceName!!");
}
return isInsuranceNameAdded;
}


public void getInsuranceNameDetails(){
	
	for(String insuranceName:insuranceNames){
		System.out.println("Insurance names are : "+insuranceName);
		
	}
}
}