class OtisElevator {

    static String modelName;
    static int capacity;
    static int floorsSupported;
    static String elevatorType;
    static boolean hasMusicSystem;
    static double speed;
    static double price;

    static boolean createElevator(String model, int cap, int floors,
                                  String type, boolean music,
                                  double spd, double pr) {

        boolean isCreated = false;

        boolean isModelValid = false;
        boolean isCapacityValid = false;
        boolean isFloorsValid = false;
        boolean isTypeValid = false;
        boolean isSpeedValid = false;
        boolean isPriceValid = false;

        if (model != null && !model.isEmpty()) {
            modelName = model;
            isModelValid = true;
            System.out.println("Model Name validated...");
        } else {
            System.out.println("Model Name is required...");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
            System.out.println("Capacity validated...");
        } else {
            System.out.println("Invalid Capacity...");
        }

        if (floors > 0) {
            floorsSupported = floors;
            isFloorsValid = true;
            System.out.println("Floors Supported validated...");
        } else {
            System.out.println("Invalid Floors...");
        }

        if (type != null && !type.isEmpty()) {
            elevatorType = type;
            isTypeValid = true;
            System.out.println("Elevator Type validated...");
        } else {
            System.out.println("Elevator Type is required...");
        }

        hasMusicSystem = music; // boolean no validation required

        if (spd > 0) {
            speed = spd;
            isSpeedValid = true;
            System.out.println("Speed validated...");
        } else {
            System.out.println("Invalid Speed...");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
            System.out.println("Price validated...");
        } else {
            System.out.println("Invalid Price...");
        }

        if (isModelValid && isCapacityValid && isFloorsValid &&
            isTypeValid && isSpeedValid && isPriceValid) {

            isCreated = true;
        }

        return isCreated;
    }

    static void getElevatorDetails() {

        System.out.println("Elevator Details:");
        System.out.println("Model Name: " + modelName);
        System.out.println("Capacity: " + capacity + " persons");
        System.out.println("Floors Supported: " + floorsSupported);
        System.out.println("Elevator Type: " + elevatorType);
        System.out.println("Music System: " + hasMusicSystem);
        System.out.println("Speed: " + speed + " m/s");
        System.out.println("Price: ₹" + price);
    }
}