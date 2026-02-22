class FoodPanda{
public static double search(String foodName){
double price =0.0;
if(foodName=="Plain Dosa"){
price=149.00;
return price;
}else if(foodName=="Masala Dosa"){
price=129.00;
return price;
}else if(foodName=="Butter Masala Dosa"){
price=399.00;
return price;
}else if(foodName=="Ghee Roast Dosa"){
price=328.00;
return price;
}else if(foodName=="Mysore Masala Dosa"){
price=349.00;
return price;
}else if(foodName=="Set Dosa"){
price=350.00;
return price;
}else if(foodName=="Rava Dosa"){
price=351.00;
return price;
}else if(foodName=="Onion Rava Dosa"){
price=370.00;
return price;
}else if(foodName=="Neer Dosa"){
price=299.00;
return price;
}
else if(foodName=="PPaper Dosa"){
price=310.00;
return price;
}
else if(foodName=="Benne Dosa"){
price=278.00;
return price;
}
else if(foodName=="Open Butter Dosa"){
price=268.00;
return price;
}
else if(foodName=="Onion Dosa"){
price=246.00;
return price;
}
else if(foodName=="Tomato Dosa"){
price=331.00;
return price;
}
else if(foodName=="Podi Dosa"){
price=659.00;
return price;
}
else if(foodName=="Cheese Dosa"){
price=389.00;
return price;
}
else if(foodName=="Paneer Dosa"){
price=331.00;
return price;
}
else if(foodName=="Mushroom Dosa"){
price=341.00;
return price;
}
else if(foodName=="Spinach Dosa"){
price=450.00;
return price;
}
else if(foodName=="Beetroot Dosa"){
price=425.00;
return price;
}
else if(foodName=="Carrot Dosa"){
price=321.00;
return price;
}
else if(foodName=="Cabbage Dosa"){
price=351.00;
return price;
}
else if(foodName=="Capsicum Dosa"){
price=361.00;
return price;
}
else if(foodName=="Mixed Veg Dosa"){
price=411.00;
return price;
}
else if(foodName=="Spring Dosa"){
price=380.00;
return price;
}
else if(foodName=="Schezwan Dosa"){
price=499.00;
return price;
}
else if(foodName=="Chilli Cheese Dosa"){
price=401.00;
return price;
}
else if(foodName=="Palak Paneer Dosa"){
price=301.00;
return price;
}
else if(foodName=="Tandoori Paneer Dosa"){
price=408.00;
return price;
}
else if(foodName=="Egg Dosa"){
price=501.00;
return price;
}
else if(foodName=="Egg Masala Dosa"){
price=409.00;
return price;
}
else if(foodName=="Chicken Dosa"){
price=429.00;
return price;
}
else if(foodName=="Chicken Keema Dosa"){
price=520.00;
return price;
}
else if(foodName=="Chicken Cheese Dosa"){
price=550.00;
return price;
}
else if(foodName=="Mutton Keema Dosa"){
price=458.00;
return price;
}
else if(foodName=="Prawn Dosa"){
price=497.00;
return price;
}
else if(foodName=="Fish Dosa"){
price=421.00;
return price;
}
else if(foodName=="Pizza Dosa"){
price=491.00;
return price;
}
else if(foodName=="Chocolate Dosa"){
price=389.00;
return price;
}
else if(foodName=="Nutella Dosa"){
price=371.00;
return price;
}
else if(foodName=="Banana Dosa"){
price=607.00;
return price;
}
else if(foodName=="Coconut Dosa"){
price=489.00;
return price;
}
else if(foodName=="Ragi Dosa"){
price=505.00;
return price;
}
else if(foodName=="Millet Dosa"){
price=452.00;
return price;
}
else if(foodName=="Quinoa Dosa"){
price=337.00;
return price;
}
else if(foodName=="Moong Dal Dosa"){
price=341.00;
return price;
}
else if(foodName=="Adai Dosa"){
price=620.00;
return price;
}
else if(foodName=="Pesarettu Dosa"){
price=362.00;
return price;
}
else if(foodName=="Oats Dosa"){
price=491.00;
return price;
}
else if(foodName=="Wheat Dosa"){
price=368.00;
return price;
}
else if(foodName=="Garlic Dosa"){
price=610.00;
return price;
}
else if(foodName=="Pudina Dosa"){
price=630.00;
return price;
}
else if(foodName=="Coriander Dosa"){
price=376.00;
return price;
}
else if(foodName=="Thatte Dosa"){
price=438.00;
return price;
}
else if(foodName=="Mallige Dosa"){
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
if(foodName=="Plain Dosa"){
price=149.00 * quantity;
return price;
}else if(foodName=="Masala Dosa"){
price=129.00 * quantity;
return price;
}else if(foodName=="Butter Masala Dosa"){
price=399.00 * quantity;
return price;
}else if(foodName=="Ghee Roast Dosa"){
price=328.00 * quantity;
return price;
}else if(foodName=="Mysore Masala Dosa"){
price=349.00  * quantity;
return price;
}else if(foodName=="Set Dosa"){
price=350.00 * quantity;
return price;
}else if(foodName=="Rava Dosa"){
price=351.00 * quantity;
return price;
}else if(foodName=="Onion Rava Dosa"){
price=370.00 * quantity;
return price;
}else if(foodName=="Neer Dosa"){
price=299.00 * quantity;
return price;
}
else if(foodName=="PPaper Dosa"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Benne Dosa"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Open Butter Dosa"){
price=268.00 * quantity;
return price;
}
else if(foodName=="Onion Dosa"){
price=246.00 * quantity;
return price;
}
else if(foodName=="Tomato Dosa"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Podi Dosa"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Cheese Dosa"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Paneer Dosa"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Mushroom Dosa"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Spinach Dosa"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Beetroot Dosa"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Carrot Dosa"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Cabbage Dosa"){
price=351.00 * quantity;
return price;
}
else if(foodName=="Capsicum Dosa"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Mixed Veg Dosa"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Spring Dosa"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Schezwan Dosa"){
price=499.00 * quantity;
return price;
}
else if(foodName=="Chilli Cheese Dosa"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Palak Paneer Dosa"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Tandoori Paneer Dosa"){
price=408.00 * quantity;
return price;
}
else if(foodName=="Egg Dosa"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Egg Masala Dosa"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Chicken Dosa"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Chicken Keema Dosa"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Chicken Cheese Dosa"){
price=550.00 * quantity;
return price;
}
else if(foodName=="Mutton Keema Dosa"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Prawn Dosa"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Fish Dosa"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Pizza Dosa"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Chocolate Dosa"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Nutella Dosa"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Banana Dosa"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Coconut Dosa"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Ragi Dosa"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Millet Dosa"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Quinoa Dosa"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Moong Dal Dosa"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Adai Dosa"){
price=620.00 * quantity;
return price;
}
else if(foodName=="Pesarettu Dosa"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Oats Dosa"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Wheat Dosa"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Garlic Dosa"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Pudina Dosa"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Coriander Dosa"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Thatte Dosa"){
price=438.00 * quantity;
return price;
}
else if(foodName=="Mallige Dosa"){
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