class DisneyHotstar {

public static void main(String[] disney){

String koreanMovies[] = {"Parasite", "Train to Busan", "The Host", "Oldboy", "Memories of Murder", "The Handmaiden", "I Saw the Devil", "The Wailing", "Snowpiercer", "A Taxi Driver", "Burning", "The Man from Nowhere", "Along with the Gods: The Two Worlds", "Along with the Gods: The Last 49 Days", "The Chaser", "Miracle in Cell No. 7", "Veteran", "The Age of Shadows", "Decision to Leave", "Extreme Job"};

String spanishMovies[] = {"The Platform", "Pan's Labyrinth", "The Invisible Guest", "Roma", "The Orphanage", "Julia's Eyes", "The Skin I Live In", "Rec", "Rec 2", "Cell 211", "Wild Tales", "The Sea Inside", "Open Your Eyes", "Timecrimes", "The Bar", "Pain and Glory", "Marshland", "The Body", "While at War", "The Motive"};

String frenchMovies[] = {"Amélie", "The Intouchables", "La Haine", "Blue Is the Warmest Color", "The Artist", "Portrait of a Lady on Fire", "Les Choristes", "The Fifth Element", "Taken", "Raw", "The Diving Bell and the Butterfly", "Irreversible", "Delicatessen", "The 400 Blows", "Breathless", "Rust and Bone", "A Prophet", "Three Colors: Blue", "Three Colors: White", "Three Colors: Red"};

String japaneseMovies[] = {"Spirited Away", "Your Name", "Seven Samurai", "Rashomon", "Akira", "Princess Mononoke", "Grave of the Fireflies", "Howl's Moving Castle", "Shoplifters", "Battle Royale", "The Ring", "Departures", "Godzilla", "Perfect Blue", "Tokyo Story", "Weathering with You", "Suzume", "Drive My Car", "Cure", "Paprika"};

String germanMovies[] = {"Run Lola Run", "Downfall", "The Lives of Others", "Good Bye Lenin!", "The Wave", "Das Boot", "Victoria", "The Baader Meinhof Complex", "Toni Erdmann", "Nowhere in Africa", "A Coffee in Berlin", "Head-On", "Barbara", "The Counterfeiters", "Phoenix", "Lore", "Never Look Away", "Who Am I", "The Experiment", "All Quiet on the Western Front"};

System.out.println("The number of korean movies are: "+koreanMovies.length);
for(String koreanMovie:koreanMovies)System.out.println(koreanMovie);

System.out.println();
System.out.println("The number of spanish movies are: "+spanishMovies.length);
for(String spanishMovie : spanishMovies)System.out.println(spanishMovie);
System.out.println();
System.out.println("The number of french movie are: "+frenchMovies.length);
for(String frenchMovie : frenchMovies) System.out.println(frenchMovie);
System.out.println();

System.out.println("The number of japanese movie are :"+japaneseMovies.length);
for(String japaneseMovie : japaneseMovies) System.out.println(japaneseMovie);
System.out.println();
System.out.println("The number of german movies are : "+germanMovies.length);
for(String germanMovie : germanMovies) System.out.println(germanMovie);


}

}