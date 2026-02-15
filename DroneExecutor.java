class DroneExecutor {

    public static void main(String[] args) {

        String brand = Drone.brand();
        System.out.println(brand);

        String camera = Drone.cameraQuality();
        System.out.println(camera);

        String time = Drone.flightTime();
        System.out.println(time);

        String range = Drone.controlRange();
        System.out.println(range);

        String gps = Drone.gpsSupport();
        System.out.println(gps);

        String battery = Drone.batteryCapacity();
        System.out.println(battery);

        String country = Drone.countryOfOrigin();
        System.out.println(country);
    }
}
