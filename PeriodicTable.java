class PeriodicTable {

    int tableId;
    String tableName;
    int totalElements;
    int totalPeriods;
    int totalGroups;
    String discoveredBy;
    int discoveryYear;
    String classificationType;
    boolean hasMetals;
    boolean hasNonMetals;
    boolean hasMetalloids;
    String firstElement;
    String lastElement;
    String mostReactiveElement;
    String rareElement;
    String commonElement;
    String scientificUse;
    String tableVersion;
    String tableDesigner;
    String referenceBook;
	Element element;

    public void getPeriodicTableDetails(){

        System.out.println("-------");
        System.out.println("The Periodic Table details : ");
        System.out.println("The tableName : "+this.tableName);
        System.out.println("The totalElements : "+this.totalElements);
        System.out.println("The totalPeriods : "+this.totalPeriods);
        System.out.println("The totalGroups : "+this.totalGroups);
        System.out.println("The discoveredBy : "+this.discoveredBy);
        System.out.println("The discoveryYear : "+this.discoveryYear);
        System.out.println("The classificationType : "+this.classificationType);
        System.out.println("The hasMetals : "+this.hasMetals);
        System.out.println("The hasNonMetals : "+this.hasNonMetals);
        System.out.println("The hasMetalloids : "+this.hasMetalloids);
        System.out.println("The firstElement : "+this.firstElement);
        System.out.println("The lastElement : "+this.lastElement);
        System.out.println("The mostReactiveElement : "+this.mostReactiveElement);
        System.out.println("The rareElement : "+this.rareElement);
        System.out.println("The commonElement : "+this.commonElement);
        System.out.println("The scientificUse : "+this.scientificUse);
        System.out.println("The tableVersion : "+this.tableVersion);
        System.out.println("The tableDesigner : "+this.tableDesigner);
        System.out.println("The referenceBook : "+this.referenceBook);
		element.getElementDetails();
    }
}