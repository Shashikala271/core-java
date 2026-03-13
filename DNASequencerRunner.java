class DNASequencerRunner{

public static void main(String[] args){

DNASequencer d1 = new DNASequencer("Illumina","NovaSeq","SequencingBySynthesis","ResearchLab","USA");

System.out.println("Brand: " + d1.brand);
System.out.println("Model: " + d1.model);
System.out.println("Technology: " + d1.technology);
System.out.println("Lab Type: " + d1.labType);
System.out.println("Country: " + d1.country);

DNASequencer d2 = new DNASequencer(300,1000,3);

System.out.println("Read Length: " + d2.readLength);
System.out.println("Throughput: " + d2.throughput);
System.out.println("Warranty: " + d2.warranty);

DNASequencer d3 = new DNASequencer(5000000,45.5);

System.out.println("Price: " + d3.price);
System.out.println("Weight: " + d3.weight);

DNASequencer d4 = new DNASequencer(true,true);

System.out.println("Portable: " + d4.portable);
System.out.println("AI Enabled: " + d4.aiEnabled);

}
}