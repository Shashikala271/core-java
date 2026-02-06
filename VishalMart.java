class  VishalMart{ 
public static void main(String[] supermarket){


String groceries[]={"Rice","Wheat flour","Sugar","Salt","Toor Dal","MoongDal","Chana Dal","Cooking oil","Ghee","Tea powder","Coffee Powder"," Tumeric powder","Species","Red Chilli Powder","Cumin seeds","Mustard Seeds","Eggs","Rava","maida","Black gram","Corn flour","Baking powder","Baking soda","Chickpeas", "Honey" };
String fruits[]={"Apple","Banana","Strawberry","Orange","Grapes","Custard Apple","Pine Apple","Mango","Papaya","Watermelon","Gauva","Chikoo","Pomogranate","Blueberry","Cherry","Kiwi","Peach","Pear","Plum","Litchi","Dragon Fruit","Muskmelon","Sapota","Fig","Apricot"};
String perfumes[]={"Chanel No.5", "Dior J'adore","YSL Black Opium","Gucci Bloom","Versace Bright Crystal","Marc Jacobs Daisy", "Carolina Herrera Good Girl","Dolce & Gabbana Light Blue","Lancôme La Vie Est Belle","Prada Candy","Burberry Her","Armani Acqua di Gio","Creed Aventus","Tom Ford Black Orchid","Jean Paul Gaultier Le Male","Givenchy L'Interdit","Guerlain Shalimar","Elizabeth Arden Green Tea","Bvlgari Omnia","Calvin Klein Euphoria","Hugo Boss Bottled","Paco Rabanne 1 Million","Narciso Rodriguez For Her","Victoria's Secret Bombshell","Mugler Alien"};
String menClothes[]={"T-Shirts","Shirts","Jeans","Shorts","Formal Pants","Blazers","Suits","Kurta","Sherwani","Ethnic Waistcoat","Jackets","Hoodies","Sweatshirts","Tracksuits","Casual Pants","Cargo Pants","Chinos","Polos","Vests","Thermal Wear","Underwear","Boxer Shorts","Pyjamas","Swimwear"};
String toys[]={"Teddy Bear", "Doll", "Barbie Doll", "Toy Car", "Remote Control Car", "Action Figure", "Building Blocks", "Lego Set", "Puzzle", "Board Game", "Rubik's Cube", "Yo-Yo", "Toy Train", "Drone Toy", "Skipping Rope", "Cricket Bat", "Football", "Basketball", "Toy Kitchen Set", "Doctor Set", "Soft Ball", "Water Gun", "Kite", "Slime Kit", "Musical Toy"};
String stationaries[]={"Pen", "Pencil", "Eraser", "Sharpener", "Scale", "Notebook", "Sticky Notes", "Highlighter", "Marker", "Sketch Pens", "Crayons", "Color Pencils", "Glue", "Glue Stick", "Stapler", "Stapler Pins", "Paper Clips", "Binder Clips", "File Folder", "Envelope", "Compass", "Protractor", "Calculator", "Whiteboard Marker", "Correction Tape"};
String jewels[]={"Necklace", "Chain", "Pendant", "Earrings", "Stud Earrings", "Jhumka", "Hoop Earrings", "Bangles", "Bracelet", "Anklet", "Toe Ring", "Ring", "Engagement Ring", "Mangalsutra", "Nose Ring", "Nose Pin", "Maang Tikka", "Choker", "Kamarbandh", "Brooch", "Hair Pin", "Hair Clip", "Armlet", "Cufflinks", "Charm Bracelet"};
String womenClothes[]={"Saree", "Salwar Kameez","Trousers", "Kurti", "Leggings", "Jeans", "Tops", "T-Shirts", "Skirts", "Dresses", "Gowns", "Palazzo Pants", "Sharara", "Lehenga", "Blouse", "Dupatta", "Jacket", "Sweater", "Hoodie", "Nightwear", "Innerwear", "Capri", "Shorts", "Track Pants", "Shrug", "Cardigan"};
String kidsClothes[] = {"T-Shirts", "Shirts", "Trousers","Frocks", "Skirts", "Shorts", "Leggings", "Jeans", "Dresses", "Sweaters", "Hoodies", "Nightwear", "Pyjamas", "Caps", "Jackets", "School Uniforms", "Track Pants", "Salwar Kameez", "Tops", "Vests", "Innerwear"};
String householdEssentials[] = {"Mop", "Broom", "Dustpan", "Bucket", "Cleaning Cloth", "Detergent Powder", "Dishwashing Liquid", "Air Freshener", "Room Spray", "Garbage Bags", "Laundry Basket", "Cloth Hanger", "Iron", "Ironing Board", "Pressure Cooker", "Kettle", "Cookware Set", "Non-Stick Pan", "Thermal Flask", "Water Bottle", "Storage Jar", "Plastic Container", "Table Cloth", "Napkin Holder", "Cutting Board"};
String kitchenFoods[] = {"Pasta", "Spaghetti", "Instant Noodles", "Canned Beans", "Canned Corn", "Tomato Sauce", "Mayonnaise", "Jam", "Honey", "Peanut Butter", "Pickle", "Snack Bars", "Chips", "Popcorn", "Dry Fruits Mix", "Almonds", "Cashews", "Walnuts", "Raisins", "Dates", "Oats", "Cornflakes", "Muesli", "Flavored Milk Powder", "Soup Packets"};
String beverages[] = {"Tea Bags", "Coffee Powder", "Instant Coffee", "Soft Drinks", "Juice Packs", "Mineral Water", "Flavored Water", "Energy Drinks", "Cold Coffee", "Milkshake Mix", "Protein Powder", "Health Drink Powder", "Coconut Water", "Green Tea", "Herbal Tea", "Lemonade", "Iced Tea", "Smoothie Mix", "Chocolate Drink", "Fruit Punch"};
String electronics[] = {"Earphones", "Headphones", "Bluetooth Speaker", "Power Bank", "USB Cable", "Phone Charger", "Smartwatch", "Mobile Cover", "Laptop Sleeve", "Mouse", "Keyboard", "HDMI Cable", "Extension Cord", "Flash Drive", "Memory Card", "LED Bulb", "Table Lamp", "Desk Fan", "Portable Fan", "Alarm Clock"};
String snacks[] = {"Potato Chips", "Corn Chips", "Nachos", "Popcorn", "Peanuts", "Chikki", "Sev", "Bhel Mix", "Murukku", "Mixture", "Fried Peas", "Cornflakes Snack", "Cheese Balls", "Cheese Crackers", "Pretzels", "Roasted Chickpeas", "Namkeen Mix", "Peanut Cookies", "Wafers", "Salted Nuts", "Popcorn Balls", "Corn Puffs", "Cheese Sticks", "Masala Peanuts", "Papad"};
String footwears[] = {"Sports Shoes", "Casual Shoes", "Sandals", "Slippers", "Flip Flops", "Formal Shoes", "Loafers", "Heels","Ballet Flats", "Boots", "Sneakers", "Running Shoes", "Canvas Shoes", "Mules", "Wedges", "Flip-Flops with Socks","Jutti", "Kolhapuri Chappal", "Slip-On Shoes", "Platform Shoes", "Oxford Shoes", "Derby Shoes", "Monk Strap Shoes","Clogs", "Espadrilles"};
String bagsTravel[] = {"Backpack", "Tote Bag", "Handbag", "Messenger Bag", "Clutch", "Wallet", "Passport Holder", "Travel Pouch","Laptop Bag", "Suitcase", "Duffle Bag", "School Bag", "Sports Bag", "Gym Bag", "Cosmetic Bag", "Makeup Kit Bag","Crossbody Bag", "Shoulder Bag", "Travel Organizer", "Travel Pillow", "Luggage Tag", "Carry-On Bag", "Briefcase","Sling Bag", "Wallet Chain"};
String sportsFitness[] = {"Football", "Basketball", "Cricket Bat", "Cricket Ball", "Tennis Racket", "Tennis Balls", "Badminton Racket","Shuttlecock", "Yoga Mat", "Dumbbells", "Resistance Bands", "Skipping Rope", "Kettlebell", "Exercise Ball","Pull-Up Bar", "Gym Gloves", "Water Bottle", "Sports Shoes", "Fitness Tracker", "Punching Bag", "Boxing Gloves","Cycling Helmet", "Soccer Goal Net", "Ping Pong Paddle", "Skateboard"};
String dairyProducts[] = {"Milk", "Paneer", "Butter", "Cheese", "Curd", "Yogurt", "Cream", "Ghee", "Flavored Milk", "Condensed Milk","Evaporated Milk", "Mysore Pak", "Milk Powder", "Cheese Slice", "Cheese Block", "Ice Cream", "Lassi","Buttermilk", "Milkshake Mix", "Chocolate Milk", "Sour Cream", "Cottage Cheese", "Cream Cheese", "Khoa", "Dahi Dessert"};
String babyCares[] = {"Baby Diaper", "Baby Wipes", "Baby Lotion", "Baby Oil", "Baby Powder", "Baby Shampoo", "Baby Soap","Baby Toothpaste", "Baby Feeding Bottle", "Baby Pacifier", "Baby Bib", "Baby Blanket", "Baby Clothes","Baby Booties", "Baby Caps", "Teething Ring", "Baby Comb", "Baby Towel", "Baby Lotion Cream", "Baby Bath Seat","Baby Food Jar", "Baby Formula Milk", "Baby Sippy Cup", "Baby Thermometer", "Baby Diaper Rash Cream"};
String kitchenEssentials[] = {"Knife Set", "Chopping Board", "Spatula", "Ladle", "Tongs", "Peeler", "Whisk", "Colander", "Mixing Bowl","Pressure Cooker", "Pan", "Kadai", "Saucepan", "Grater", "Sieve", "Rolling Pin", "Mortar and Pestle", "Baking Tray","Measuring Cups", "Measuring Spoons", "Tiffin Box", "Water Jug", "Tea Strainer", "Oil Dispenser", "Coffee Maker"};
String healthWellness[] = {"Multivitamins", "Vitamin C Tablets", "Protein Powder", "Energy Bars", "Whey Protein", "Omega 3 Capsules","Fish Oil", "Glucosamine Tablets", "Calcium Tablets", "Iron Tablets", "Zinc Supplements", "Herbal Tea","Immunity Booster Syrup", "First Aid Kit", "Bandages", "Antiseptic Cream", "Pain Relief Gel", "Thermometer","Face Mask", "Hand Sanitizer", "Disinfectant Spray", "Foot Care Cream", "Joint Pain Balm", "Health Drink Powder","Electrolyte Powder"};

System.out.println("The number of groceries are: "+groceries.length);
for(String grocery:groceries)System.out.println(grocery);

System.out.println();
System.out.println("The number of fruit are: "+fruits.length);
for(String fruit : fruits)System.out.println(fruit);
System.out.println();
System.out.println("The number of perfumes are: "+perfumes.length);
for(String perfume : perfumes) System.out.println(perfume);
System.out.println();
System.out.println("The number of menClothes are :"+menClothes.length);
for(String menCloth : menClothes) System.out.println(menCloth);
System.out.println();
System.out.println("The number of toys are : "+toys.length);
for(String toy : toys) System.out.println(toy);

System.out.println();
System.out.println("The number of stationaries are : "+stationaries.length);
for(String stationary : stationaries) System.out.println(stationary);

System.out.println();
System.out.println("The number of jewels are : "+jewels.length);
for(String jewell : jewels) System.out.println(jewell);

System.out.println();
System.out.println("The number of womenClothes are : "+womenClothes.length);
for(String womenCloth: womenClothes) System.out.println(womenCloth);

System.out.println();
System.out.println("The number of toys are : "+toys.length);
for(String toy : toys) System.out.println(toy);

System.out.println();
System.out.println("The number of kidsClothes are : "+kidsClothes.length);
for(String kidsCloth : kidsClothes) System.out.println(kidsCloth);

System.out.println();
System.out.println("The number of householdEssentials are : "+householdEssentials.length);
for(String householdEssential : householdEssentials) System.out.println(householdEssential);
System.out.println();

System.out.println("The number of kitchenFoods are : "+kitchenFoods.length);
for(String kitchenFood : kitchenFoods) System.out.println(kitchenFood);

System.out.println();
System.out.println("The number of beverages are : "+beverages.length);
for(String beverage : beverages) System.out.println(beverage);

System.out.println();
System.out.println("The number of electronics are : "+electronics.length);
for(String electronic : electronics) System.out.println(electronic);

System.out.println();
System.out.println("The number of snacks are : "+snacks.length);
for(String snack : snacks) System.out.println(snack);

System.out.println();
System.out.println("The number of footwears are : "+footwears.length);
for(String footwear : footwears) System.out.println(footwear);

System.out.println();
System.out.println("The number of bagsTravel are : "+bagsTravel.length);
for(String bagTravel : bagsTravel) System.out.println(bagTravel);

System.out.println();
System.out.println("The number of sportsFitness are : "+sportsFitness.length);
for(String sportFitness : sportsFitness) System.out.println(sportFitness);

System.out.println();
System.out.println("The number of dairyProducts are : "+dairyProducts.length);
for(String dairyProduct : dairyProducts) System.out.println(dairyProduct);

System.out.println();
System.out.println("The number of babyCares are : "+babyCares.length);
for(String babyCare : babyCares) System.out.println(babyCare);

System.out.println();
System.out.println("The number of kitchenEssentials are : "+kitchenEssentials.length);
for(String kitchenEssential : kitchenEssentials) System.out.println(kitchenEssential);

System.out.println();
System.out.println("The number of healthWellness are : "+healthWellness.length);
for(String healthWellnes : healthWellness) System.out.println(healthWellnes);
}

}