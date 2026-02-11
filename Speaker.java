class Speaker{

static boolean isConnected;




static boolean onOrOff(){

if(isConnected==false){ //relational operators are useed for comparsion
   isConnected=true;
   System.out.println("The Speaker is turned on!!!");
}else if(isConnected==true){
    isConnected=false;
	System.out.println("The Speaker is turned offff!!!");

}
return isConnected;
}

}