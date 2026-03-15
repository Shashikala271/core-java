class RhythmsMusicInstrumentRunner {

    public static void main(String[] rhythminfo) {





 MusicInstrument instrument = new MusicInstrument();
       
        instrument.instrumentId = 101;
        instrument.instrumentName = "Guitar";
        instrument.instrumentType = "String";
        instrument.material = "Wood";
        instrument.originCountry = "Spain";
        instrument.brandName = "Yamaha";
        instrument.price = 15000;
        instrument.weight = 2.5;
        instrument.color = "Brown";
        instrument.soundRange = "Wide";
        instrument.isElectric = false;
        instrument.isAcoustic = true;
        instrument.isPortable = true;
        instrument.tuningType = "Standard";
        instrument.manufacturer = "Yamaha Corp";
        instrument.warrantyYears = 2;
        instrument.releaseYear = "2023";
        instrument.isAvailable = true;
        instrument.stockQuantity = 40;
        instrument.instrumentCategory = "Musical";
		
		
		
        Rhythms rhythm = new Rhythms();
         instrument.rhythm=rhythm;
        rhythm.rhythmId = 1;
        rhythm.rhythmName = "Tala";
        rhythm.rhythmType = "Classical";
        rhythm.originCountry = "India";
        rhythm.tempo = "Medium";
        rhythm.timeSignature = "4/4";
        rhythm.musicGenre = "Carnatic";
        rhythm.mainInstrument = "Mridangam";
        rhythm.composerName = "Tyagaraja";
        rhythm.rhythmPattern = "Adi Tala";
        rhythm.beatsPerMinute = 120;
        rhythm.isTraditional = true;
        rhythm.isModern = false;
        rhythm.isPopular = true;
        rhythm.festivalUsed = "Temple Festival";
        rhythm.performanceType = "Stage";
        rhythm.culturalRegion = "South India";
        rhythm.popularityRank = 1;
        rhythm.rhythmMood = "Energetic";
        rhythm.rhythmCategory = "Percussion";

        
         

       

        instrument.getMusicInstrumentDetails();
    }
}