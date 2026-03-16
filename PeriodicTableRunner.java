class PeriodicTableRunner {

    public static void main(String[] names) {

        Element element = new Element(
        1,"Hydrogen","H",
        "Non Metal",
        1.008,1,1,
        "s-block",
        "Gas",
        -259.1,-252.9,
        0.000089,
        "Henry Cavendish",
        1766,
        false,true,false,
        "1s1",
        1,
        "Stable");

        PeriodicTable table = new PeriodicTable(
        1,"Modern Periodic Table",
        "Dmitri Mendeleev",
        1869,
        118,18,7,
        "Atomic Number",
        "IUPAC",
        "International",
        true,true,true,true,
        "Chemistry Handbook",
        "www.iupac.org",
        50,
        "2023",
        5000000,
        "Active",
        element);

        table.getPeriodicTableDetails();
    }
}