class Lg {

    static String modelName;
    static int capacity;              
    static String type;               
    static int starRating;
    static boolean hasInverter;
    static String color;
    static double price;
    static int warrantyYears;
    static boolean hasWaterDispenser;
    static double weight;

    static boolean createRefrigerator(String model, int cap, String typ,
                                      int rating, boolean inverter,
                                      String col, double pr,
                                      int warranty, boolean dispenser,
                                      double wt) {

        boolean isCreated = false;

        boolean isModelValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isRatingValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isWarrantyValid = false;
        boolean isWeightValid = false;

        if (model != null && !model.isEmpty()) {
            modelName = model;
            isModelValid = true;
            System.out.println("Model validated...");
        } else {
            System.out.println("Model is required...");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
            System.out.println("Capacity validated...");
        } else {
            System.out.println("Invalid Capacity...");
        }

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
            System.out.println("Type validated...");
        } else {
            System.out.println("Type is required...");
        }

        if (rating >= 1 && rating <= 5) {
            starRating = rating;
            isRatingValid = true;
            System.out.println("Star Rating validated...");
        } else {
            System.out.println("Invalid Star Rating (1-5 allowed)...");
        }

        hasInverter = inverter;

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
            System.out.println("Color validated...");
        } else {
            System.out.println("Color is required...");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
            System.out.println("Price validated...");
        } else {
            System.out.println("Invalid Price...");
        }

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
            System.out.println("Warranty validated...");
        } else {
            System.out.println("Invalid Warranty...");
        }

        hasWaterDispenser = dispenser;

        if (wt > 0) {
            weight = wt;
            isWeightValid = true;
            System.out.println("Weight validated...");
        } else {
            System.out.println("Invalid Weight...");
        }

        if (isModelValid && isCapacityValid && isTypeValid &&
            isRatingValid && isColorValid &&
            isPriceValid && isWarrantyValid &&
            isWeightValid) {

            isCreated = true;
        }

        return isCreated;
    }

    static void getRefrigeratorDetails() {

        System.out.println("Refrigerator Details:");
        System.out.println("Model: " + modelName);
        System.out.println("Capacity: " + capacity + " Litres");
        System.out.println("Type: " + type);
        System.out.println("Star Rating: " + starRating);
        System.out.println("Inverter: " + hasInverter);
        System.out.println("Color: " + color);
        System.out.println("Price: ₹" + price);
        System.out.println("Warranty: " + warrantyYears + " Years");
        System.out.println("Water Dispenser: " + hasWaterDispenser);
        System.out.println("Weight: " + weight + " kg");
    }
}