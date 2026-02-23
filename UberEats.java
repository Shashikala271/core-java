class UberEats{
public static double search(String foodName){
double price =0.0;
if(foodName=="Veg Hakka Noodles"){
price=179.00;
return price;
}else if(foodName=="Egg Hakka Noodles"){
price=129.00;
return price;
}else if(foodName=="Chicken Hakka Noodles"){
price=399.00;
return price;
}else if(foodName=="Schezwan Veg Noodles"){
price=328.00;
return price;
}else if(foodName=="Schezwan Chicken Noodles"){
price=349.00;
return price;
}else if(foodName=="Paneer Noodles"){
price=350.00;
return price;
}else if(foodName=="Mushroom Noodles"){
price=351.00;
return price;
}else if(foodName=="Garlic Noodles"){
price=370.00;
return price;
}else if(foodName=="Chilli Garlic Noodles"){
price=299.00;
return price;
}
else if(foodName=="Singapore Noodles"){
price=310.00;
return price;
}
else if(foodName=="Capsicum Pizza"){
price=278.00;
return price;
}
else if(foodName=="Chinese Chopsuey"){
price=268.00;
return price;
}
else if(foodName=="Triple Schezwan Noodles"){
price=246.00;
return price;
}
else if(foodName=="Burnt Garlic Noodles"){
price=331.00;
return price;
}
else if(foodName=="Butter Garlic Noodles"){
price=659.00;
return price;
}
else if(foodName=="Chicken Chilli Noodles"){
price=389.00;
return price;
}
else if(foodName=="Mixed Veg Noodles"){
price=331.00;
return price;
}
else if(foodName=="Seafood Noodles"){
price=341.00;
return price;
}
else if(foodName=="Prawns Noodles"){
price=450.00;
return price;
}
else if(foodName=="Thai Style Noodles"){
price=425.00;
return price;
}
else if(foodName=="Korean Spicy Noodles"){
price=321.00;
return price;
}
else if(foodName=="Cheese Noodles"){
price=351.00;
return price;
}
else if(foodName=="Soya Noodles"){
price=361.00;
return price;
}
else if(foodName=="Black Pepper Noodles"){
price=411.00;
return price;
}
else if(foodName=="Lemon Noodles"){
price=380.00;
return price;
}
else if(foodName=="Spinach Corn Noodles"){
price=499.00;
return price;
}
else if(foodName=="Egg Chilli Noodles"){
price=401.00;
return price;
}
else if(foodName=="Chocolate Truffle Cake"){
price=301.00;
return price;
}
else if(foodName=="Black Forest Cake"){
price=408.00;
return price;
}
else if(foodName=="White Forest Cake"){
price=501.00;
return price;
}
else if(foodName=="Butterscotch Cake"){
price=409.00;
return price;
}
else if(foodName=="Pineapple Cake"){
price=429.00;
return price;
}
else if(foodName=="Red Velvet Cake"){
price=520.00;
return price;
}
else if(foodName=="Chocolate Fudge Cake"){
price=550.00;
return price;
}
else if(foodName=="KitKat Chocolate Cake"){
price=458.00;
return price;
}
else if(foodName=="Ferrero Rocher Cake"){
price=497.00;
return price;
}
else if(foodName=="Blueberry Cake"){
price=421.00;
return price;
}
else if(foodName=="Mango Cake"){
price=491.00;
return price;
}
else if(foodName=="Strawberry Cake"){
price=389.00;
return price;
}
else if(foodName=="Vanilla Cream Cake"){
price=371.00;
return price;
}
else if(foodName=="Oreo Chocolate Cake"){
price=607.00;
return price;
}
else if(foodName=="Fruit Overload Cake"){
price=489.00;
return price;
}
else if(foodName=="Rasmalai Cake"){
price=505.00;
return price;
}
else if(foodName=="Coffee Mocha Cake"){
price=452.00;
return price;
}
else if(foodName=="Caramel Crunch Cake"){
price=337.00;
return price;
}
else if(foodName=="Nutella Cake"){
price=341.00;
return price;
}
else if(foodName=="Choco Chips Cake"){
price=620.00;
return price;
}
else if(foodName=="German Black Forest"){
price=362.00;
return price;
}
else if(foodName=="Belgian Chocolate Cake"){
price=491.00;
return price;
}
else if(foodName=="Chocolate Hazelnut Cake"){
price=368.00;
return price;
}
else if(foodName=="Chocolate Mousse Cake"){
price=610.00;
return price;
}
else if(foodName=="Pineapple Upside Down Cake"){
price=630.00;
return price;
}
else if(foodName=="Rainbow Cake"){
price=376.00;
return price;
}
else if(foodName=="Ice Cream Cake"){
price=438.00;
return price;
}
else if(foodName=="Heart Shape Chocolate Cake"){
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
if(foodName=="Veg Hakka Noodles"){
price=179.00 * quantity;
return price;
}else if(foodName=="Egg Hakka Noodles"){
price=129.00 * quantity;
return price;
}else if(foodName=="Chicken Hakka Noodles"){
price=399.00 * quantity;
return price;
}else if(foodName=="Schezwan Veg Noodles"){
price=328.00 * quantity;
return price;
}else if(foodName=="Schezwan Chicken Noodles"){
price=349.00 * quantity;
return price;
}else if(foodName=="Paneer Noodles"){
price=350.00;
return price;
}else if(foodName=="Mushroom Noodles"){
price=351.00 * quantity;
return price;
}else if(foodName=="Garlic Noodles"){
price=370.00 * quantity;
return price;
}else if(foodName=="Chilli Garlic Noodles"){
price=299.00 * quantity;
return price;
}
else if(foodName=="Singapore Noodles"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Capsicum Pizza"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Chinese Chopsuey"){
price=268.00 * quantity;
return price;
}
else if(foodName=="Triple Schezwan Noodles"){
price=246.00 * quantity;
return price;
}
else if(foodName=="Burnt Garlic Noodles"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Butter Garlic Noodles"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Chicken Chilli Noodles"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Mixed Veg Noodles"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Seafood Noodles"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Prawns Noodles"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Thai Style Noodles"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Korean Spicy Noodles"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Cheese Noodles"){
price=351.00 * quantity;
return price;
}
else if(foodName=="Soya Noodles"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Black Pepper Noodles"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Lemon Noodles"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Spinach Corn Noodles"){
price=499.00 * quantity;
return price;
}
else if(foodName=="Egg Chilli Noodles"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Chocolate Truffle Cake"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Black Forest Cake"){
price=408.00 * quantity;
return price;
}
else if(foodName=="White Forest Cake"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Butterscotch Cake"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Pineapple Cake"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Red Velvet Cake"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Chocolate Fudge Cake"){
price=550.00 * quantity;
return price;
}
else if(foodName=="KitKat Chocolate Cake"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Ferrero Rocher Cake"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Blueberry Cake"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Mango Cake"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Strawberry Cake"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Vanilla Cream Cake"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Oreo Chocolate Cake"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Fruit Overload Cake"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Rasmalai Cake"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Coffee Mocha Cake"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Caramel Crunch Cake"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Nutella Cake"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Choco Chips Cake"){
price=620.00 * quantity;
return price;
}
else if(foodName=="German Black Forest"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Belgian Chocolate Cake"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Chocolate Hazelnut Cake"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Chocolate Mousse Cake"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Pineapple Upside Down Cake"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Rainbow Cake"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Ice Cream Cake"){
price=438.00 * quantity;
return price;
}
else if(foodName=="Heart Shape Chocolate Cake"){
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