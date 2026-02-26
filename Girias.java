class Girias {

    static String brand;
    static String model;
    static int capacity;              
    static String type;               
    static int spinSpeed;             
    static double price;
    static int warranty;              
    static String energyRating;       
    static boolean isInverter;
    static String color;

    static boolean createWashingMachine(String br, String mod, int cap,
                                        String typ, int spin, double pr,
                                        int warr, String rating,
                                        boolean inverter, String col) {

        boolean isCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isSpinValid = false;
        boolean isPriceValid = false;
        boolean isWarrantyValid = false;
        boolean isRatingValid = false;
        boolean isColorValid = false;

        if (br != null && !br.isEmpty()) {
            System.out.println("Brand validated successfully...");
            brand = br;
            isBrandValid = true;
        } else {
            System.out.println("Brand is required...");
        }

        if (mod != null && !mod.isEmpty()) {
            System.out.println("Model validated successfully...");
            model = mod;
            isModelValid = true;
        } else {
            System.out.println("Model is required...");
        }

        if (cap > 0) {
            System.out.println("Capacity validated successfully...");
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity must be greater than 0...");
        }

        if (typ != null && !typ.isEmpty()) {
            System.out.println("Type validated successfully...");
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type is required...");
        }

        if (spin > 0) {
            System.out.println("Spin Speed validated successfully...");
            spinSpeed = spin;
            isSpinValid = true;
        } else {
            System.out.println("Spin Speed must be greater than 0...");
        }

        if (pr > 0) {
            System.out.println("Price validated successfully...");
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price must be greater than 0...");
        }

        if (warr > 0) {
            System.out.println("Warranty validated successfully...");
            warranty = warr;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty must be greater than 0...");
        }

        if (rating != null && !rating.isEmpty()) {
            System.out.println("Energy Rating validated successfully...");
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy Rating is required...");
        }

        if (col != null && !col.isEmpty()) {
            System.out.println("Color validated successfully...");
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color is required...");
        }

        isInverter = inverter; // boolean no need validation

        if (isBrandValid && isModelValid && isCapacityValid &&
            isTypeValid && isSpinValid && isPriceValid &&
            isWarrantyValid && isRatingValid && isColorValid) {

            isCreated = true;
        }

        return isCreated;
    }

    static void getWashingMachineDetails() {

        System.out.println("Washing Machine Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity + " Kg");
        System.out.println("Type: " + type);
        System.out.println("Spin Speed: " + spinSpeed + " RPM");
        System.out.println("Price: ₹" + price);
        System.out.println("Warranty: " + warranty + " Years");
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Inverter Technology: " + isInverter);
        System.out.println("Color: " + color);
    }
}