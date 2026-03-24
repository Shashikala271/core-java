class GymRunner {

    public static void main(String[] gyminfo){

        Gym gym = new Gym();

        gym.addEquipment("Treadmill");
        gym.addEquipment("Dumbbells");
        gym.addEquipment("Barbell");
        gym.addEquipment("Bench Press");
        gym.addEquipment("Leg Press Machine");
        gym.addEquipment("Pull-up Bar");
        gym.addEquipment("Cable Machine");
        gym.addEquipment("Lat Pulldown Machine");
        gym.addEquipment("Smith Machine");
        gym.addEquipment("Elliptical Trainer");
        gym.addEquipment("Exercise Bike");
        gym.addEquipment("Rowing Machine");
        gym.addEquipment("Kettlebells");
        gym.addEquipment("Medicine Ball");
        gym.addEquipment("Battle Ropes");
        gym.addEquipment("Resistance Bands");

        gym.getEquipmentDetails();
    }
}