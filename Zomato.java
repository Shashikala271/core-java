class Zomato{
public static double search(String foodName){
double price =0.0;
if(foodName=="Burger"){
price=99.99;
return price;
}else if(foodName=="Dosa"){
price=80.00;
return price;
}else if(foodName=="pizza"){
price=100.00;
//return price;
}else if(foodName=="palav"){
	
price=60.00;
return price;
}else if(foodName=="idli"){
price=100.00;
return price;
}else if(foodName=="upma"){
price=50.00;
return price;
}else if(foodName=="Sandwitch"){
price=150.00;
return price;
}else if(foodName=="gobi"){
price=120.00;
return price;
}else if(foodName=="Paddu"){
price=150.00;
return price;
}
else{
System.out.println("No food matched!!!");
}

return price;
}
// method overloading = same concept different way , parameter and datatype must be different
public static double search(String foodName,int quantity){
	double price=0.0;
	
if(foodName=="Burger"){
price=99.99*quantity;
return price;
}else if(foodName=="Dosa"){
price=80.00*quantity;
return price;
}else if(foodName=="pizza"){
price=100.00*quantity;
return price;
}else if(foodName=="palav"){
price=60.00*quantity;
return price;
}else if(foodName=="idli"){
price=100.00*quantity;
return price;
}else if(foodName=="upma"){
price=50.00*quantity;
return price;
}else if(foodName=="Sandwitch"){
price=150.00*quantity;
return price;
}else if(foodName=="gobi"){
price=120.00*quantity;
return price;
}else if(foodName=="Paddu"){
price=150.00*quantity;
return price;
}
else{
System.out.println("No food matched!!!");
}

return price;
}
}//insurnane name
// return double