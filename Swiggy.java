class Swiggy{
public static double search(String foodName){
double price =0.0;
if(foodName=="Margherita"){
price=120.00;
return price;
}else if(foodName=="Double Cheese Margherita"){
price=329.00;
return price;
}else if(foodName=="Cheese Burst Margherita"){
price=399.00;
return price;
}else if(foodName=="Farmhouse"){
price=328.00;
return price;
}else if(foodName=="Peppy Paneer"){
price=349.00;
return price;
}else if(foodName=="Veg Extravaganza"){
price=350.00;
return price;
}else if(foodName=="Deluxe Veggie"){
price=351.00;
return price;
}else if(foodName=="Paneer Makhani Pizza"){
price=370.00;
return price;
}else if(foodName=="Corn & Cheese Pizza"){
price=299.00;
return price;
}
else if(foodName=="Mushroom Pizza"){
price=310.00;
return price;
}
else if(foodName=="Capsicum Pizza"){
price=278.00;
return price;
}
else if(foodName=="Onion Pizza"){
price=268.00;
return price;
}
else if(foodName=="Tomato Cheese Pizza"){
price=246.00;
return price;
}
else if(foodName=="Spinach & Corn Pizza"){
price=331.00;
return price;
}
else if(foodName=="Mexican Green Wave"){
price=659.00;
return price;
}
else if(foodName=="Tandoori Paneer Pizza"){
price=389.00;
return price;
}
else if(foodName=="Achari Paneer Pizza"){
price=331.00;
return price;
}
else if(foodName=="Veggie Paradise"){
price=341.00;
return price;
}
else if(foodName=="Indi Tandoori Paneer"){
price=450.00;
return price;
}
else if(foodName=="Triple Cheese Pizza"){
price=425.00;
return price;
}
else if(foodName=="Chicken Golden Delight"){
price=321.00;
return price;
}
else if(foodName=="Pepper Barbecue Chicken"){
price=351.00;
return price;
}
else if(foodName=="Chicken Sausage Pizza"){
price=361.00;
return price;
}
else if(foodName=="Chicken Dominator"){
price=411.00;
return price;
}
else if(foodName=="Chicken Fiesta"){
price=380.00;
return price;
}
else if(foodName=="Chicken Supreme"){
price=499.00;
return price;
}
else if(foodName=="BBQ Chicken Pizza"){
price=401.00;
return price;
}
else if(foodName=="Spicy Chicken Pizza"){
price=301.00;
return price;
}
else if(foodName=="Tandoori Chicken Pizza"){
price=408.00;
return price;
}
else if(foodName=="Peri Peri Chicken Pizza"){
price=501.00;
return price;
}
else if(foodName=="Chicken Keema Pizza"){
price=409.00;
return price;
}
else if(foodName=="Butter Chicken Pizza"){
price=429.00;
return price;
}
else if(foodName=="Chicken Tikka Pizza"){
price=520.00;
return price;
}
else if(foodName=="Chicken Makhani Pizza"){
price=550.00;
return price;
}
else if(foodName=="Smoked Chicken Pizza"){
price=458.00;
return price;
}
else if(foodName=="Chicken Pepperoni Pizza"){
price=497.00;
return price;
}
else if(foodName=="Chicken & Mushroom Pizza"){
price=421.00;
return price;
}
else if(foodName=="Chicken & Corn Pizza"){
price=491.00;
return price;
}
else if(foodName=="Garlic Chicken Pizza"){
price=389.00;
return price;
}
else if(foodName=="Mutton Keema Pizza"){
price=371.00;
return price;
}
else if(foodName=="Lamb Pizza"){
price=607.00;
return price;
}
else if(foodName=="Prawns Pizza"){
price=489.00;
return price;
}
else if(foodName=="Seafood Special Pizza"){
price=505.00;
return price;
}
else if(foodName=="Four Cheese Pizza"){
price=452.00;
return price;
}
else if(foodName=="Jalapeno & Cheese Pizza"){
price=337.00;
return price;
}
else if(foodName=="Pineapple Pizza"){
price=341.00;
return price;
}
else if(foodName=="Hawaiian Chicken Pizza"){
price=620.00;
return price;
}
else if(foodName=="Chilli Paneer Pizza"){
price=362.00;
return price;
}
else if(foodName=="Ultimate Veg Loaded Pizza"){
price=491.00;
return price;
}
else if(foodName=="Paneer & Mushroom Pizza"){
price=368.00;
return price;
}
else if(foodName=="Chicken Supreme Cheese Burst"){
price=610.00;
return price;
}
else if(foodName=="Veg Supreme Cheese Burst"){
price=630.00;
return price;
}
else if(foodName=="Loaded Veggie Pizza"){
price=376.00;
return price;
}
else if(foodName=="Schezwan Paneer Pizza"){
price=338.00;
return price;
}
else if(foodName=="Desi Masala Pizza"){
price=344.00;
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
if(foodName=="Margherita"){
price=120.00 * quantity;
return price;
}else if(foodName=="Double Cheese Margherita"){
price=329.00  * quantity;
return price;
}else if(foodName=="Cheese Burst Margherita"){
price=399.00 * quantity;
return price;
}else if(foodName=="Farmhouse"){
price=328.00 * quantity;
return price;
}else if(foodName=="Peppy Paneer"){
price=349.00 * quantity;
return price;
}else if(foodName=="Veg Extravaganza"){
price=350.00 * quantity;
return price;
}else if(foodName=="Deluxe Veggie"){
price=351.00 * quantity;
return price;
}else if(foodName=="Paneer Makhani Pizza"){
price=370.00 * quantity;
return price;
}else if(foodName=="Corn & Cheese Pizza"){
price=299.00 * quantity;
return price;
}
else if(foodName=="Mushroom Pizza"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Capsicum Pizza"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Onion Pizza"){
price=268.00 * quantity;
return price;
}
else if(foodName=="Tomato Cheese Pizza"){
price=246.00 * quantity;
return price;
}
else if(foodName=="Spinach & Corn Pizza"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Mexican Green Wave"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Tandoori Paneer Pizza"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Achari Paneer Pizza"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Veggie Paradise"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Indi Tandoori Paneer"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Triple Cheese Pizza"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Chicken Golden Delight"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Pepper Barbecue Chicken"){
price=351.00 * quantity;
return price;
}
else if(foodName=="Chicken Sausage Pizza"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Chicken Dominator"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Chicken Fiesta"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Chicken Supreme"){
price=499.00 * quantity;
return price;
}
else if(foodName=="BBQ Chicken Pizza"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Spicy Chicken Pizza"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Tandoori Chicken Pizza"){
price=408.00 * quantity;
return price;
}
else if(foodName=="Peri Peri Chicken Pizza"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Chicken Keema Pizza"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Butter Chicken Pizza"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Chicken Tikka Pizza"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Chicken Makhani Pizza"){
price=550.00 * quantity;
return price;
}
else if(foodName=="Smoked Chicken Pizza"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Chicken Pepperoni Pizza"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Chicken & Mushroom Pizza"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Chicken & Corn Pizza"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Garlic Chicken Pizza"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Mutton Keema Pizza"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Lamb Pizza"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Prawns Pizza"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Seafood Special Pizza"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Four Cheese Pizza"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Jalapeno & Cheese Pizza"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Pineapple Pizza"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Hawaiian Chicken Pizza"){
price=620.00 * quantity;
return price;
}
else if(foodName=="Chilli Paneer Pizza"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Ultimate Veg Loaded Pizza"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Paneer & Mushroom Pizza"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Chicken Supreme Cheese Burst"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Veg Supreme Cheese Burst"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Loaded Veggie Pizza"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Schezwan Paneer Pizza"){
price=338.00 * quantity;
return price;
}
else if(foodName=="Desi Masala Pizza"){
price=344.00 * quantity;
return price;
}
else
{
System.out.println("No food matched!!!");
}
return price;
}
}