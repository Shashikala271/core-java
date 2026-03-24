class ArchitectRunner {

    public static void main(String[] args){

        Architect architect = new Architect();

        architect.addInteriorDesignName("Minimalist");
        architect.addInteriorDesignName("Modern");
        architect.addInteriorDesignName("Contemporary");
        architect.addInteriorDesignName("Industrial");
        architect.addInteriorDesignName("Traditional");
        architect.addInteriorDesignName("Scandinavian");
        architect.addInteriorDesignName("Bohemian");
        architect.addInteriorDesignName("Rustic");
        architect.addInteriorDesignName("Vintage");
        architect.addInteriorDesignName("Luxury");
        architect.addInteriorDesignName("Art Deco");

        architect.getInteriorDesignNameDetails();
    }
}