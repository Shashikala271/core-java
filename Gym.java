class Gym {

    String equipments[] = new String[16];
    int index;

    public boolean addEquipment(String equipment){

        boolean isEquipmentAdded = false;

        if(equipment != null && !equipment.isEmpty()){
            equipments[index] = equipment;
            index++;
            isEquipmentAdded = true;
        } else {
            System.out.println("Provide valid equipment!!");
        }

        return isEquipmentAdded;
    }

    public void getEquipmentDetails(){

        for(String equipment : equipments){
            System.out.println("Gym equipments are : " + equipment);
        }
    }
}