class Dominos{
public static double search(String foodName){
double price =0.0;
if(foodName=="Veg White Sauce Pasta"){
price=189.00;
return price;
}else if(foodName=="Veg Red Sauce Pasta"){
price=129.00;
return price;
}else if(foodName=="Veg Mix Sauce Pasta"){
price=399.00;
return price;
}else if(foodName=="Paneer White Sauce Pasta"){
price=328.00;
return price;
}else if(foodName=="Paneer Red Sauce Pasta"){
price=349.00;
return price;
}else if(foodName=="Mushroom Pasta"){
price=350.00;
return price;
}else if(foodName=="Corn & Cheese Pasta"){
price=351.00;
return price;
}else if(foodName=="Tandoori Paneer Pasta"){
price=370.00;
return price;
}else if(foodName=="Cheesy Veg Pasta"){
price=299.00;
return price;
}
else if(foodName=="Spinach Corn Pasta"){
price=310.00;
return price;
}
else if(foodName=="Chicken White Sauce Pasta"){
price=278.00;
return price;
}
else if(foodName=="Chicken Red Sauce Pasta"){
price=268.00;
return price;
}
else if(foodName=="Chicken Mix Sauce Pasta"){
price=246.00;
return price;
}
else if(foodName=="Chicken Tikka Pasta"){
price=331.00;
return price;
}
else if(foodName=="Butter Chicken Pasta"){
price=659.00;
return price;
}
else if(foodName=="Peri Peri Chicken Pasta"){
price=389.00;
return price;
}
else if(foodName=="BBQ Chicken Pasta"){
price=331.00;
return price;
}
else if(foodName=="Chicken & Mushroom Pasta"){
price=341.00;
return price;
}
else if(foodName=="Cheese Burst Pasta"){
price=450.00;
return price;
}
else if(foodName=="Alfredo Pasta"){
price=425.00;
return price;
}
else if(foodName=="Arrabbiata Pasta"){
price=321.00;
return price;
}
else if(foodName=="Creamy Tomato Pasta"){
price=351.00;
return price;
}
else if(foodName=="Spicy Garlic Pasta"){
price=361.00;
return price;
}
else if(foodName=="Loaded Veg Pasta"){
price=411.00;
return price;
}
else if(foodName=="Loaded Chicken Pasta"){
price=380.00;
return price;
}
else if(foodName=="Stuffed Veg Bread"){
price=499.00;
return price;
}
else if(foodName=="Stuffed Chicken Bread"){
price=401.00;
return price;
}
else if(foodName=="Cheesy Stuffed Bread"){
price=301.00;
return price;
}
else if(foodName=="Cheese Dip Extra"){
price=408.00;
return price;
}
else if(foodName=="Garlic Mayo Dip"){
price=501.00;
return price;
}
else if(foodName=="Loaded Potato Wedges"){
price=409.00;
return price;
}
else if(foodName=="Potato Wedges"){
price=429.00;
return price;
}
else if(foodName=="Chicken Meatballs"){
price=520.00;
return price;
}
else if(foodName=="Chicken Wings"){
price=550.00;
return price;
}
else if(foodName=="Zingy Parcel Chicken"){
price=458.00;
return price;
}
else if(foodName=="Zingy Parcel Veg"){
price=497.00;
return price;
}
else if(foodName=="Chicken Parcel"){
price=421.00;
return price;
}
else if(foodName=="Veg Parcel"){
price=491.00;
return price;
}
else if(foodName=="Taco Mexicana Chicken"){
price=389.00;
return price;
}
else if(foodName=="Taco Mexicana Veg"){
price=371.00;
return price;
}
else if(foodName=="Garlic Bread (Extra Cheese)"){
price=607.00;
return price;
}
else if(foodName=="Classic Garlic Bread"){
price=489.00;
return price;
}
else if(foodName=="Garlic Bread Supreme"){
price=505.00;
return price;
}
else if(foodName=="Garlic Bread with Dip"){
price=452.00;
return price;
}
else if(foodName=="Cheese Garlic Bread"){
price=337.00;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Jalapeno)"){
price=341.00;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Corn & Cheese)"){
price=620.00;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Paneer)"){
price=362.00;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Cheese)"){
price=491.00;
return price;
}
else if(foodName=="Garlic Breadsticks"){
price=368.00;
return price;
}
else if(foodName=="Paneer Stuffed Bread"){
price=610.00;
return price;
}
else if(foodName=="Chicken Stuffed Bread"){
price=630.00;
return price;
}
else if(foodName=="Mountain Dew"){
price=376.00;
return price;
}
else if(foodName=="Chocolate Lava Delight"){
price=438.00;
return price;
}
else if(foodName=="Choco Brownie"){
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
if(foodName=="Veg White Sauce Pasta"){
price=189.00  * quantity;
return price;
}else if(foodName=="Veg Red Sauce Pasta"){
price=129.00 * quantity;
return price;
}else if(foodName=="Veg Mix Sauce Pasta"){
price=399.00 * quantity;
return price;
}else if(foodName=="Paneer White Sauce Pasta"){
price=328.00 * quantity;
return price;
}else if(foodName=="Paneer Red Sauce Pasta"){
price=349.00 * quantity;
return price;
}else if(foodName=="Mushroom Pasta"){
price=350.00 * quantity;
return price;
}else if(foodName=="Corn & Cheese Pasta"){
price=351.00 * quantity;
return price;
}else if(foodName=="Tandoori Paneer Pasta"){
price=370.00 * quantity;
return price;
}else if(foodName=="Cheesy Veg Pasta"){
price=299.00 * quantity;
return price;
}
else if(foodName=="Spinach Corn Pasta"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Chicken White Sauce Pasta"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Chicken Red Sauce Pasta"){
price=268.00 * quantity;
return price;
}
else if(foodName=="Chicken Mix Sauce Pasta"){
price=246.00 * quantity;
return price;
}
else if(foodName=="Chicken Tikka Pasta"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Butter Chicken Pasta"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Peri Peri Chicken Pasta"){
price=389.00 * quantity;
return price;
}
else if(foodName=="BBQ Chicken Pasta"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Chicken & Mushroom Pasta"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Cheese Burst Pasta"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Alfredo Pasta"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Arrabbiata Pasta"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Creamy Tomato Pasta"){
price=351.00 * quantity;
return price;
}
else if(foodName=="Spicy Garlic Pasta"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Loaded Veg Pasta"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Loaded Chicken Pasta"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Stuffed Veg Bread"){
price=499.00 * quantity;
return price;
}
else if(foodName=="Stuffed Chicken Bread"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Cheesy Stuffed Bread"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Cheese Dip Extra"){
price=408.00 * quantity;
return price;
}
else if(foodName=="Garlic Mayo Dip"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Loaded Potato Wedges"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Potato Wedges"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Chicken Meatballs"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Chicken Wings"){
price=550.00 * quantity;
return price;
}
else if(foodName=="Zingy Parcel Chicken"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Zingy Parcel Veg"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Chicken Parcel"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Veg Parcel"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Taco Mexicana Chicken"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Taco Mexicana Veg"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Garlic Bread (Extra Cheese)"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Classic Garlic Bread"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Garlic Bread Supreme"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Garlic Bread with Dip"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Cheese Garlic Bread"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Jalapeno)"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Corn & Cheese)"){
price=620.00 * quantity;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Paneer)"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Stuffed Garlic Bread (Cheese)"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Garlic Breadsticks"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Paneer Stuffed Bread"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Chicken Stuffed Bread"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Mountain Dew"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Chocolate Lava Delight"){
price=438.00 * quantity;
return price;
}
else if(foodName=="Choco Brownie"){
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