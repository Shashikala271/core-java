class PeriodicTableElementRunner {

    public static void main(String[] tableinfo) {

        PeriodicTable table = new PeriodicTable();

        table.tableId = 1;
        table.tableName = "Modern Periodic Table";
        table.totalElements = 118;
        table.totalPeriods = 7;
        table.totalGroups = 18;
        table.discoveredBy = "Dmitri Mendeleev";
        table.discoveryYear = 1869;
        table.classificationType = "Atomic Number";
        table.hasMetals = true;
        table.hasNonMetals = true;
        table.hasMetalloids = true;
        table.firstElement = "Hydrogen";
        table.lastElement = "Oganesson";
        table.mostReactiveElement = "Fluorine";
        table.rareElement = "Francium";
        table.commonElement = "Oxygen";
        table.scientificUse = "Chemical Classification";
        table.tableVersion = "IUPAC";
        table.tableDesigner = "Mendeleev";
        table.referenceBook = "Chemistry Textbook";

       


        Element element = new Element();
        table.element=element;
        element.elementId = 101;
        element.elementName = "Oxygen";
        element.symbol = "O";
        element.atomicNumber = 8;
        element.atomicWeight = 15.999;
        element.elementType = "Non Metal";
        element.stateAtRoomTemp = "Gas";
        element.discoveredBy = "Carl Wilhelm Scheele";
        element.discoveryYear = 1774;
        element.groupName = "Chalcogens";
        element.periodNumber = 2;
        element.blockType = "p-block";
        element.isMetal = false;
        element.isNonMetal = true;
        element.isMetalloid = false;
        element.color = "Colorless";
        element.meltingPoint = -218.8;
        element.boilingPoint = -183.0;
        element.commonUses = "Respiration";
        element.electronConfiguration = "1s2 2s2 2p4";

        table.getPeriodicTableDetails();
    }
}