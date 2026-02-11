class Fan{
static boolean hasConnection;

static boolean turnedOnOrOff(){

if(hasConnection==false){
hasConnection=true;
System.out.println("The Fan is turned on!!");


}else{
hasConnection=false;
System.out.println("The FAn is turned OFF!!");

}
return hasConnection;

}




}