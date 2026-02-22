class EatSure{
public static double search(String foodName){
double price =0.0;
if(foodName=="Veg Grilled Sandwich"){
price=149.00;
return price;
}else if(foodName=="Cheese Corn Sandwich"){
price=129.00;
return price;
}else if(foodName=="Paneer Tikka Sandwich"){
price=399.00;
return price;
}else if(foodName=="Bombay Masala Sandwich"){
price=328.00;
return price;
}else if(foodName=="Veg Club Sandwich"){
price=349.00;
return price;
}else if(foodName=="Aloo Masala Sandwich"){
price=350.00;
return price;
}else if(foodName=="Mushroom Cheese Sandwich"){
price=351.00;
return price;
}else if(foodName=="Spinach Corn Sandwich"){
price=370.00;
return price;
}else if(foodName=="Mexican Veg Sandwich"){
price=299.00;
return price;
}
else if(foodName=="Tandoori Paneer Sandwich"){
price=310.00;
return price;
}
else if(foodName=="Chicken Grilled Sandwich"){
price=278.00;
return price;
}
else if(foodName=="Chicken Tikka Sandwich"){
price=268.00;
return price;
}
else if(foodName=="BBQ Chicken Sandwich"){
price=246.00;
return price;
}
else if(foodName=="Peri Peri Chicken Sandwich"){
price=331.00;
return price;
}
else if(foodName=="Chicken Club Sandwich"){
price=659.00;
return price;
}
else if(foodName=="Egg Mayo Sandwich"){
price=389.00;
return price;
}
else if(foodName=="Chicken Mayo Sandwich"){
price=331.00;
return price;
}
else if(foodName=="Veg Cheese Wrap"){
price=341.00;
return price;
}
else if(foodName=="Paneer Tikka Wrap"){
price=450.00;
return price;
}
else if(foodName=="Mexican Veg Wrap"){
price=425.00;
return price;
}
else if(foodName=="Falafel Wrap"){
price=321.00;
return price;
}
else if(foodName=="Chicken Tikka Wrap"){
price=351.00;
return price;
}
else if(foodName=="BBQ Chicken Wrap"){
price=361.00;
return price;
}
else if(foodName=="Peri Peri Chicken Wrap"){
price=411.00;
return price;
}
else if(foodName=="Egg Roll"){
price=380.00;
return price;
}
else if(foodName=="Double Egg Roll"){
price=499.00;
return price;
}
else if(foodName=="Chicken Roll"){
price=401.00;
return price;
}
else if(foodName=="Paneer Roll"){
price=301.00;
return price;
}
else if(foodName=="Veg Frankie"){
price=408.00;
return price;
}
else if(foodName=="Chicken Frankie"){
price=501.00;
return price;
}
else if(foodName=="Green Garden Salad"){
price=409.00;
return price;
}
else if(foodName=="Veg Caesar Salad"){
price=429.00;
return price;
}
else if(foodName=="Greek Veg Salad"){
price=520.00;
return price;
}
else if(foodName=="Corn & Olive Salad"){
price=550.00;
return price;
}
else if(foodName=="Sprouts Salad"){
price=458.00;
return price;
}
else if(foodName=="Paneer Protein Salad"){
price=497.00;
return price;
}
else if(foodName=="Mexican Bean Salad"){
price=421.00;
return price;
}
else if(foodName=="Quinoa Veg Bowl"){
price=491.00;
return price;
}
else if(foodName=="Brown Rice Veg Bowl"){
price=389.00;
return price;
}
else if(foodName=="Tofu Salad Bowl"){
price=371.00;
return price;
}
else if(foodName=="Chicken Caesar Salad"){
price=607.00;
return price;
}
else if(foodName=="Grilled Chicken Salad"){
price=489.00;
return price;
}
else if(foodName=="Chicken Protein Bowl"){
price=505.00;
return price;
}
else if(foodName=="Egg Protein Bowl"){
price=452.00;
return price;
}
else if(foodName=="Tuna Salad"){
price=337.00;
return price;
}
else if(foodName=="Chicken Brown Rice Bowl"){
price=341.00;
return price;
}
else if(foodName=="Peri Peri Chicken Bowl"){
price=620.00;
return price;
}
else if(foodName=="BBQ Chicken Bowl"){
price=362.00;
return price;
}
else if(foodName=="Mediterranean Bowl"){
price=491.00;
return price;
}
else if(foodName=="Falafel Bowl"){
price=368.00;
return price;
}
else if(foodName=="Paneer Brown Rice Bowl"){
price=610.00;
return price;
}
else if(foodName=="Chickpea Salad"){
price=630.00;
return price;
}
else if(foodName=="Avocado Veg Bowl"){
price=376.00;
return price;
}
else if(foodName=="Avocado Chicken Bowl"){
price=438.00;
return price;
}
else if(foodName=="Detox Salad Bowl"){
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
if(foodName=="Veg Grilled Sandwich"){
price=149.00  * quantity;
return price;
}else if(foodName=="Cheese Corn Sandwich"){
price=129.00 * quantity;
return price;
}else if(foodName=="Paneer Tikka Sandwich"){
price=399.00 * quantity;
return price;
}else if(foodName=="Bombay Masala Sandwich"){
price=328.00 * quantity;
return price;
}else if(foodName=="Veg Club Sandwich"){
price=349.00  * quantity;
return price;
}else if(foodName=="Aloo Masala Sandwich"){
price=350.00 * quantity;
return price;
}else if(foodName=="Mushroom Cheese Sandwich"){
price=351.00 * quantity;
return price;
}else if(foodName=="Spinach Corn Sandwich"){
price=370.00 * quantity;
return price;
}else if(foodName=="Mexican Veg Sandwich"){
price=299.00 * quantity;
return price;
}
else if(foodName=="Tandoori Paneer Sandwich"){
price=310.00 * quantity;
return price;
}
else if(foodName=="Chicken Grilled Sandwich"){
price=278.00 * quantity;
return price;
}
else if(foodName=="Chicken Tikka Sandwich"){
price=268.00 * quantity;
return price;
}
else if(foodName=="BBQ Chicken Sandwich"){
price=246.00 * quantity;
return price;
}
else if(foodName=="Peri Peri Chicken Sandwich"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Chicken Club Sandwich"){
price=659.00 * quantity;
return price;
}
else if(foodName=="Egg Mayo Sandwich"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Chicken Mayo Sandwich"){
price=331.00 * quantity;
return price;
}
else if(foodName=="Veg Cheese Wrap"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Paneer Tikka Wrap"){
price=450.00 * quantity;
return price;
}
else if(foodName=="Mexican Veg Wrap"){
price=425.00 * quantity;
return price;
}
else if(foodName=="Falafel Wrap"){
price=321.00 * quantity;
return price;
}
else if(foodName=="Chicken Tikka Wrap"){
price=351.00 * quantity;
return price;
}
else if(foodName=="BBQ Chicken Wrap"){
price=361.00 * quantity;
return price;
}
else if(foodName=="Peri Peri Chicken Wrap"){
price=411.00 * quantity;
return price;
}
else if(foodName=="Egg Roll"){
price=380.00 * quantity;
return price;
}
else if(foodName=="Double Egg Roll"){
price=499.00 * quantity;
return price;
}
else if(foodName=="Chicken Roll"){
price=401.00 * quantity;
return price;
}
else if(foodName=="Paneer Roll"){
price=301.00 * quantity;
return price;
}
else if(foodName=="Veg Frankie"){
price=408.00 * quantity;
return price;
}
else if(foodName=="Chicken Frankie"){
price=501.00 * quantity;
return price;
}
else if(foodName=="Green Garden Salad"){
price=409.00 * quantity;
return price;
}
else if(foodName=="Veg Caesar Salad"){
price=429.00 * quantity;
return price;
}
else if(foodName=="Greek Veg Salad"){
price=520.00 * quantity;
return price;
}
else if(foodName=="Corn & Olive Salad"){
price=550.00 * quantity;
return price;
}
else if(foodName=="Sprouts Salad"){
price=458.00 * quantity;
return price;
}
else if(foodName=="Paneer Protein Salad"){
price=497.00 * quantity;
return price;
}
else if(foodName=="Mexican Bean Salad"){
price=421.00 * quantity;
return price;
}
else if(foodName=="Quinoa Veg Bowl"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Brown Rice Veg Bowl"){
price=389.00 * quantity;
return price;
}
else if(foodName=="Tofu Salad Bowl"){
price=371.00 * quantity;
return price;
}
else if(foodName=="Chicken Caesar Salad"){
price=607.00 * quantity;
return price;
}
else if(foodName=="Grilled Chicken Salad"){
price=489.00 * quantity;
return price;
}
else if(foodName=="Chicken Protein Bowl"){
price=505.00 * quantity;
return price;
}
else if(foodName=="Egg Protein Bowl"){
price=452.00 * quantity;
return price;
}
else if(foodName=="Tuna Salad"){
price=337.00 * quantity;
return price;
}
else if(foodName=="Chicken Brown Rice Bowl"){
price=341.00 * quantity;
return price;
}
else if(foodName=="Peri Peri Chicken Bowl"){
price=620.00 * quantity;
return price;
}
else if(foodName=="BBQ Chicken Bowl"){
price=362.00 * quantity;
return price;
}
else if(foodName=="Mediterranean Bowl"){
price=491.00 * quantity;
return price;
}
else if(foodName=="Falafel Bowl"){
price=368.00 * quantity;
return price;
}
else if(foodName=="Paneer Brown Rice Bowl"){
price=610.00 * quantity;
return price;
}
else if(foodName=="Chickpea Salad"){
price=630.00 * quantity;
return price;
}
else if(foodName=="Avocado Veg Bowl"){
price=376.00 * quantity;
return price;
}
else if(foodName=="Avocado Chicken Bowl"){
price=438.00 * quantity;
return price;
}
else if(foodName=="Detox Salad Bowl"){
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