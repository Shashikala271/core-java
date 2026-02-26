class Food {

    static String foodName;
    static String type;          
    static double price;
    static int quantity;
    static String restaurantName;

    static boolean createFood(String name, String typ,
                              double pr, int qty,
                              String restaurant) {

        boolean isFoodCreated = false;

        boolean isNameValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isQuantityValid = false;
        boolean isRestaurantValid = false;

        if (name != null && !name.isEmpty()) {
            System.out.println("Food Name validated successfully...");
            foodName = name;
            isNameValid = true;
        } else {
            System.out.println("Food Name is required...");
        }

        if (typ != null && !typ.isEmpty()) {
            System.out.println("Food Type validated successfully...");
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Food Type is required...");
        }

        if (pr > 0) {
            System.out.println("Price validated successfully...");
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price must be greater than 0...");
        }

        if (qty > 0) {
            System.out.println("Quantity validated successfully...");
            quantity = qty;
            isQuantityValid = true;
        } else {
            System.out.println("Quantity must be greater than 0...");
        }

        if (restaurant != null && !restaurant.isEmpty()) {
            System.out.println("Restaurant Name validated successfully...");
            restaurantName = restaurant;
            isRestaurantValid = true;
        } else {
            System.out.println("Restaurant Name is required...");
        }

        if (isNameValid && isTypeValid && isPriceValid &&
            isQuantityValid && isRestaurantValid) {

            isFoodCreated = true;
        }

        return isFoodCreated;
    }

    static void getFoodDetails() {

        System.out.println("Food Details:");
        System.out.println("Food Name: " + foodName);
        System.out.println("Type: " + type);
        System.out.println("Price: ₹" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Restaurant: " + restaurantName);
    }
}