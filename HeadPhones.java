class HeadPhones{
static boolean ispaired;
static boolean connectionStatus(){
if(ispaired==true){
ispaired=false;
System.out.println("The Headphones are turned onn!!");
}else{
System.out.println("The Headphones are turned off!! ");

}
return ispaired;
}
}