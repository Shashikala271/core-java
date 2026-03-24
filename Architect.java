class Architect {

    String interiorDesignNames[] = new String[11];
    int index;

    public boolean addInteriorDesignName(String interiorDesignName){

        boolean isDesignAdded = false;

        if(interiorDesignName != null && !interiorDesignName.isEmpty()){
            interiorDesignNames[index] = interiorDesignName;
            index++;
            isDesignAdded = true;
        } else {
            System.out.println("Provide valid interiorDesignName!!");
        }

        return isDesignAdded;
    }

    public void getInteriorDesignNameDetails(){

        for(String interiorDesignName : interiorDesignNames){
            System.out.println("Interior design names are : " + interiorDesignName);
        }
    }
}