class Forever24 {

    static String brand;
    static String clothName;
    static String type;          
    static String size;
    static String color;
    static String material;
    static double price;
    static int stock;
    static String season;
    static String pattern;
    static boolean isDiscountAvailable;
    static double discountPercentage;

    static boolean createCloth(String br, String name, String typ,
                               String sz, String col, String mat,
                               double pr, int stk, String seas,
                               String pat, boolean discount,
                               double discountPer) {

        boolean isCreated = false;

        boolean isBrandValid = false;
        boolean isNameValid = false;
        boolean isTypeValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isMaterialValid = false;
        boolean isPriceValid = false;
        boolean isStockValid = false;
        boolean isSeasonValid = false;
        boolean isPatternValid = false;

        if (br != null && !br.isEmpty()) {
            brand = br;
            isBrandValid = true;
            System.out.println("Brand validated...");
        } else {
            System.out.println("Brand is required...");
        }

        if (name != null && !name.isEmpty()) {
            clothName = name;
            isNameValid = true;
            System.out.println("Cloth Name validated...");
        } else {
            System.out.println("Cloth Name is required...");
        }

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type is required...");
        }

        if (sz != null && !sz.isEmpty()) {
            size = sz;
            isSizeValid = true;
        } else {
            System.out.println("Size is required...");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color is required...");
        }

        if (mat != null && !mat.isEmpty()) {
            material = mat;
            isMaterialValid = true;
        } else {
            System.out.println("Material is required...");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price must be greater than 0...");
        }

        if (stk >= 0) {
            stock = stk;
            isStockValid = true;
        } else {
            System.out.println("Invalid stock...");
        }

        if (seas != null && !seas.isEmpty()) {
            season = seas;
            isSeasonValid = true;
        } else {
            System.out.println("Season is required...");
        }

        if (pat != null && !pat.isEmpty()) {
            pattern = pat;
            isPatternValid = true;
        } else {
            System.out.println("Pattern is required...");
        }

        isDiscountAvailable = discount;
        discountPercentage = discountPer;

        if (isBrandValid && isNameValid && isTypeValid &&
            isSizeValid && isColorValid && isMaterialValid &&
            isPriceValid && isStockValid &&
            isSeasonValid && isPatternValid) {

            isCreated = true;
        }

        return isCreated;
    }

    static void getClothDetails() {

        System.out.println("Cloth Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Cloth Name: " + clothName);
        System.out.println("Type: " + type);
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Price: ₹" + price);
        System.out.println("Stock: " + stock);
        System.out.println("Season: " + season);
        System.out.println("Pattern: " + pattern);
        System.out.println("Discount Available: " + isDiscountAvailable);
        System.out.println("Discount Percentage: " + discountPercentage + "%");
    }
}