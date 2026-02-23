class BlinkIt{
public static double search(String foodName){
double price =0.0;
if(foodName=="Veg Momos"){
price=149.00;
return price;
}else if(foodName=="Chicken Momos"){
price=129.00;
return price;
}else if(foodName=="Corn Momos"){
price=399.00;
return price;
}else if(foodName=="Sweet Corn Momos"){
price=328.00;
return price;
}else if(foodName=="Veg Spring Rolls"){
price=349.00;
return price;
}else if(foodName=="Chicken Spring Rolls"){
price=350.00;
return price;
}else if(foodName=="Frozen Veg Samosa"){ 
price=351.00;
return price;
}else if(foodName=="Mini Samosa"){
price=370.00;
return price;
}else if(foodName=="Aloo Tikki Patty"){
price=299.00;
return price;
}
else if(foodName=="Veg Cutlet"){
price=310.00;
return price;
}
else if(foodName=="Chicken Cutlet"){
price=278.00;
return price;
}
else if(foodName=="Veg Nuggets"){
price=268.00;
return price;
}
else if(foodName=="Frozen Chicken Nuggets"){
price=246.00;
return price;
}
else if(foodName=="FrozenFrench Fries"){
price=331.00;
return price;
}
else if(foodName=="Smiley Potato Fries"){
price=659.00;
return price;
}
else if(foodName=="Hash Browns"){
price=389.00;
return price;
}
else if(foodName=="Cheese Corn Balls"){
price=331.00;
return price;
}
else if(foodName=="Jalapeno Cheese Poppers"){
price=341.00;
return price;
}
else if(foodName=="Mozzarella Cheese Sticks"){
price=450.00;
return price;
}
else if(foodName=="Veg Seekh Kebab"){
price=425.00;
return price;
}
else if(foodName=="Chicken Seekh Kebab"){
price=321.00;
return price;
}
else if(foodName=="Tandoori Chicken Wings"){
price=351.00;
return price;
}
else if(foodName=="Fish Fingers"){
price=361.00;
return price;
}
else if(foodName=="Prawn Tempura"){
price=411.00;
return price;
}
else if(foodName=="Veg Dim Sums"){
price=380.00;
return price;
}
else if(foodName=="Chicken Dim Sums"){
price=499.00;
return price;
}
else if(foodName=="Falafel Balls"){
price=401.00;
return price;
}
else if(foodName=="Veg Patty Puff"){
price=301.00;
return price;
}
else if(foodName=="Chicken Patty Puff"){
price=408.00;
return price;
}
else if(foodName=="Frozen Parotta"){
price=501.00;
return price;
}
else if(foodName=="Fresh Chicken Curry Cut"){
price=409.00;
return price;
}
else if(foodName=="Chicken Boneless Breast"){
price=429.00;
return price;
}
else if(foodName=="Chicken Drumsticks"){
price=520.00;
return price;
}
else if(foodName=="Chicken Liver"){
price=550.00;
return price;
}
else if(foodName=="Mutton Curry Cut"){
price=458.00;
return price;
}
else if(foodName=="Mutton Mince"){
price=497.00;
return price;
}
else if(foodName=="Fresh Prawns"){
price=421.00;
return price;
}
else if(foodName=="Rohu Fish Pieces"){
price=491.00;
return price;
}
else if(foodName=="Seer Fish Slices"){
price=389.00;
return price;
}
else if(foodName=="Basa Fish Fillet"){
price=371.00;
return price;
}
else if(foodName=="Fresh Eggs"){
price=607.00;
return price;
}
else if(foodName=="Brown Eggs"){
price=489.00;
return price;
}
else if(foodName=="Boiled Eggs"){
price=505.00;
return price;
}
else if(foodName=="Paneer Block"){
price=452.00;
return price;
}
else if(foodName=="Malai Paneer"){
price=337.00;
return price;
}
else if(foodName=="Tofu Cubes"){
price=341.00;
return price;
}
else if(foodName=="Cheese Slices"){
price=620.00;
return price;
}
else if(foodName=="Cheese Cubes"){
price=362.00;
return price;
}
else if(foodName=="Mozzarella Cheese"){
price=491.00;
return price;
}
else if(foodName=="Cheddar Cheese"){
price=368.00;
return price;
}
else if(foodName=="Greek Yogurt"){
price=610.00;
return price;
}
else if(foodName=="Plain Curd"){
price=630.00;
return price;
}
else if(foodName=="Butter Block"){
price=376.00;
return price;
}
else if(foodName=="Fresh Cream"){
price=438.00;
return price;
}
else if(foodName=="Whipping Cream"){
price=744.00;
return price;
}
else
{
System.out.println("No food matched!!!");
}

return price;
}
public static double search(String foodName,int quantity){
double price =0.0;
if(foodName=="Veg Momos"){
price=149.00 * quantity;
return price;
}else if(foodName=="Chicken Momos"){
price=129.00 * quantity;
return price;
}else if(foodName==" "){
price=399.00 * quantity;
return price;
}else if(foodName=="Sweet Corn Momos"){
price=328.00 * quantity;
return price;
}else if(foodName=="Veg Spring Rolls"){
price=349.00 * quantity;
return price;
}else if(foodName=="Chicken Spring Rolls"){
price=350.00 * quantity;
return price;
}else if(foodName=="Frozen Veg Samosa"){ 
price=351.00 * quantity;
return price;
}else if(foodName=="Mini Samosa"){
price=370.00 * quantity;
return price;
}else if(foodName=="Aloo Tikki Patty"){
price=299.00 * quantity;
return price;
}
else if(foodName=="Veg Cutlet"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Chicken Cutlet"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Veg Nuggets"){
price=268.00 * quantity;
return price;
}
else if(foodName=="Frozen Chicken Nuggets"){
price=246.00 * quantity;
return price;
}
else if(foodName=="FrozenFrench Fries"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Smiley Potato Fries"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Hash Browns"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Cheese Corn Balls"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Jalapeno Cheese Poppers"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Mozzarella Cheese Sticks"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Veg Seekh Kebab"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Chicken Seekh Kebab"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Tandoori Chicken Wings"){
price=351.00 * quantity;
return price;
}
else if(foodName=="Fish Fingers"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Prawn Tempura"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Veg Dim Sums"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Chicken Dim Sums"){
price=499.00 * quantity;
return price;
}
else if(foodName=="Falafel Balls"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Veg Patty Puff"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Chicken Patty Puff"){
price=408.00 * quantity;
return price;
}
else if(foodName=="Frozen Parotta"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Fresh Chicken Curry Cut"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Chicken Boneless Breast"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Chicken Drumsticks"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Chicken Liver"){
price=550.00 * quantity;
return price;
}
else if(foodName=="Mutton Curry Cut"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Mutton Mince"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Fresh Prawns"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Rohu Fish Pieces"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Seer Fish Slices"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Basa Fish Fillet"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Fresh Eggs"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Brown Eggs"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Boiled Eggs"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Paneer Block"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Malai Paneer"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Tofu Cubes"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Cheese Slices"){
price=620.00 * quantity;
return price;
}
else if(foodName=="Cheese Cubes"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Mozzarella Cheese"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Cheddar Cheese"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Greek Yogurt"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Plain Curd"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Butter Block"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Fresh Cream"){
price=438.00 * quantity;
return price;
}
else if(foodName=="Whipping Cream"){
price=744.00 * quantity;
return price;
}
else
{
System.out.println("No food matched!!!");
}

return price;

}
}