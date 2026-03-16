class PeriodicTable {

    int tableId;
    String tableName;
    String scientistName;
    int discoveryYear;
    int totalElements;
    int totalGroups;
    int totalPeriods;
    String classificationType;
    String organization;
    String country;
    boolean includesMetals;
    boolean includesNonMetals;
    boolean includesMetalloids;
    boolean includesRadioactiveElements;
    String referenceBook;
    String website;
    int totalScientistsWorked;
    String updatedYear;
    double researchFunding;
    String status;

    Element element;

    public PeriodicTable(int tableId,String tableName,String scientistName,
    int discoveryYear,int totalElements,int totalGroups,int totalPeriods,
    String classificationType,String organization,String country,
    boolean includesMetals,boolean includesNonMetals,boolean includesMetalloids,
    boolean includesRadioactiveElements,String referenceBook,String website,
    int totalScientistsWorked,String updatedYear,double researchFunding,
    String status,Element element){

        this.tableId=tableId;
        this.tableName=tableName;
        this.scientistName=scientistName;
        this.discoveryYear=discoveryYear;
        this.totalElements=totalElements;
        this.totalGroups=totalGroups;
        this.totalPeriods=totalPeriods;
        this.classificationType=classificationType;
        this.organization=organization;
        this.country=country;
        this.includesMetals=includesMetals;
        this.includesNonMetals=includesNonMetals;
        this.includesMetalloids=includesMetalloids;
        this.includesRadioactiveElements=includesRadioactiveElements;
        this.referenceBook=referenceBook;
        this.website=website;
        this.totalScientistsWorked=totalScientistsWorked;
        this.updatedYear=updatedYear;
        this.researchFunding=researchFunding;
        this.status=status;
        this.element=element;
    }

    public void getPeriodicTableDetails(){

        System.out.println("------");
        System.out.println("Periodic Table Details");
        System.out.println("tableId : "+this.tableId);
        System.out.println("tableName : "+this.tableName);
        System.out.println("scientistName : "+this.scientistName);
        System.out.println("discoveryYear : "+this.discoveryYear);
        System.out.println("totalElements : "+this.totalElements);
        System.out.println("totalGroups : "+this.totalGroups);
        System.out.println("totalPeriods : "+this.totalPeriods);
        System.out.println("classificationType : "+this.classificationType);
        System.out.println("organization : "+this.organization);
        System.out.println("country : "+this.country);
        System.out.println("includesMetals : "+this.includesMetals);
        System.out.println("includesNonMetals : "+this.includesNonMetals);
        System.out.println("includesMetalloids : "+this.includesMetalloids);
        System.out.println("includesRadioactiveElements : "+this.includesRadioactiveElements);
        System.out.println("referenceBook : "+this.referenceBook);
        System.out.println("website : "+this.website);
        System.out.println("totalScientistsWorked : "+this.totalScientistsWorked);
        System.out.println("updatedYear : "+this.updatedYear);
        System.out.println("researchFunding : "+this.researchFunding);
        System.out.println("status : "+this.status);

        element.getElementDetails();
    }
}