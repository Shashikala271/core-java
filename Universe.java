class Universe {

    String galaxies[] = new String[17];
    int index;

    public boolean addGalaxy(String galaxy){

        boolean isGalaxyAdded = false;

        if(galaxy != null && !galaxy.isEmpty()){
            galaxies[index] = galaxy;
            index++;
            isGalaxyAdded = true;
        } else {
            System.out.println("Provide valid galaxy!!");
        }

        return isGalaxyAdded;
    }

    public void getGalaxyDetails(){

        for(String galaxy : galaxies){
            System.out.println("Galaxies are : " + galaxy);
        }
    }
}