class MusicInstrument {

    int instrumentId;
    String instrumentName;
    String instrumentType;
    String material;
    String originCountry;
    String brandName;
    double price;
    double weight;
    String color;
    String soundRange;
    boolean isElectric;
    boolean isAcoustic;
    boolean isPortable;
    String tuningType;
    String manufacturer;
    int warrantyYears;
    String releaseYear;
    boolean isAvailable;
    int stockQuantity;
    String instrumentCategory;
	Rhythms rhythm;

    public void getMusicInstrumentDetails(){

        System.out.println("-------");
        System.out.println("The Music Instrument details : ");
        System.out.println("The instrumentName : "+this.instrumentName);
        System.out.println("The instrumentType : "+this.instrumentType);
        System.out.println("The material : "+this.material);
        System.out.println("The originCountry : "+this.originCountry);
        System.out.println("The brandName : "+this.brandName);
        System.out.println("The price : "+this.price);
        System.out.println("The weight : "+this.weight);
        System.out.println("The color : "+this.color);
        System.out.println("The soundRange : "+this.soundRange);
        System.out.println("The isElectric : "+this.isElectric);
        System.out.println("The isAcoustic : "+this.isAcoustic);
        System.out.println("The isPortable : "+this.isPortable);
        System.out.println("The tuningType : "+this.tuningType);
        System.out.println("The manufacturer : "+this.manufacturer);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The releaseYear : "+this.releaseYear);
        System.out.println("The isAvailable : "+this.isAvailable);
        System.out.println("The stockQuantity : "+this.stockQuantity);
        System.out.println("The instrumentCategory : "+this.instrumentCategory);
		rhythm.getRhythmsDetails();
    }
}