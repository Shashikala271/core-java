class SonyLIV{

public static void main(String[] sony){


String italianMovies[] = {"Life Is Beautiful", "Cinema Paradiso", "The Great Beauty", "Bicycle Thieves", "La Dolce Vita", "8½", "Call Me by Your Name", "Gomorrah", "Roman Holiday", "Suspiria", "Malèna", "The Leopard", "Dogman", "Mediterraneo", "The Best of Youth", "Il Divo", "Reality", "I'm Not Scared", "The Hand of God", "Pinocchio"};

String chineseMovies[] ={"Crouching Tiger Hidden Dragon", "Hero", "House of Flying Daggers", "Raise the Red Lantern", "Farewell My Concubine", "The Wandering Earth", "Red Cliff", "Ip Man", "Curse of the Golden Flower", "Shadow", "To Live", "The Grandmaster", "In the Mood for Love", "Infernal Affairs", "Kung Fu Hustle", "The Battle at Lake Changjin", "Detective Chinatown", "The Eight Hundred", "Still Life", "A Touch of Sin"};

String portugueseMovies[] = {"City of God", "Elite Squad", "Central Station", "The Invisible Life", "Bacurau", "Aquarius", "The Second Mother", "Carandiru", "The Way He Looks", "Tropa de Elite 2", "Blindness", "Neighbouring Sounds", "O Auto da Compadecida", "Linha de Passe", "Only When I Dance", "Tabu", "Getulio", "The Clown", "Marighella", "The Man from the Future"};

String russianMovies[] = {"Leviathan", "Stalingrad", "Night Watch", "Day Watch", "Russian Ark", "The Return", "Hardcore Henry", "Brother", "Brother 2", "Burnt by the Sun", "Sputnik", "Loveless", "The Island", "Mongol", "Dovlatov", "Attraction", "The Bride", "Admiral", "Guardians", "Solaris"};

String arabicMovies[] = {"Theeb", "Wadjda", "Capernaum", "Omar", "The Yacoubian Building", "Clash", "Caramel", "West Beirut", "Paradise Now", "Where Do We Go Now?", "The Insult", "Cairo 678", "Ali Zaoua", "The Message", "The Nile Hilton Incident", "In the Last Days of the City", "When Monaliza Smiled", "Theeb Returns", "3000 Nights", "Amreeka"};


System.out.println("The number of italian movies are: "+italianMovies.length);
for(String italianMovie:italianMovies)System.out.println(italianMovie);

System.out.println();
System.out.println("The number of chinese movies are: "+chineseMovies.length);
for(String chineseMovie : chineseMovies)System.out.println(chineseMovie);
System.out.println();

System.out.println("The number of portuguese movie are: "+portugueseMovies.length);
for(String portugueseMovie : portugueseMovies) System.out.println(portugueseMovie);
System.out.println();

System.out.println("The number of russian movie are :"+russianMovies.length);
for(String russianMovie : russianMovies) System.out.println(russianMovie);
System.out.println();

System.out.println("The number of arabic movie are : "+arabicMovies.length);
for(String arabicMovie : arabicMovies) System.out.println(arabicMovie);


}
}