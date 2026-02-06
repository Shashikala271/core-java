class AmazonPrimeVideo{

public static void main(String[] amazon){

String tamilMovies[] = {"Jailer", "Leo", "Vikram", "Master", "Kaithi", "Asuran", "96", "Super Deluxe", "Ponniyin Selvan: I", "Ponniyin Selvan: II", "Thuppakki", "Mersal", "Viswasam", "Don", "Doctor", "Love Today", "Soorarai Pottru", "Theeran Adhigaaram Ondru", "Bigil", "Sivaji"};

String bengaliMovies[] = {"Baishe Srabon", "Chotushkone", "Autograph", "Praktan", "Dracula Sir", "Vinci Da", "Nagarkirtan", "Bhooter Bhabishyat", "Eagoler Chokh", "Zulfiqar", "Hemlock Society", "Jaatishwar", "Khaad", "Uma", "Gumnaami", "Bisorjon", "Amazon Obhijaan", "Haami", "Kelor Kirti", "Karnasubarner Guptodhon"};

String marathiMovies[] = {"Sairat", "Natsamrat", "Court", "Fandry", "Katyar Kaljat Ghusali", "Timepass", "Duniyadari", "Mumbai Pune Mumbai", "Elizabeth Ekadashi", "Balak Palak", "Shwaas", "Mulshi Pattern", "Harishchandrachi Factory", "Lai Bhaari", "Deool", "Ventilator", "Aga Bai Arechyaa", "Jogwa", "Double Seat", "Anandi Gopal"};

String gujaratiMovies[] = {"Chhello Show", "Hellaro", "Wrong Side Raju", "Love Ni Bhavai", "Chaal Jeevi Laiye", "Bey Yaar", "Ventilator Gujarati", "Passport", "Reva", "Gujjubhai The Great", "Shubh Aarambh", "Sharato Lagu", "Kevi Rite Jaish", "Montu Ni Bittu", "Fakt Mahilao Maate", "Natsamrat Gujarati", "Tari Maate Once More", "Golkeri", "Order Order Out of Order", "Aav Taru Kari Nakhu"};

String punjabiMovies[] = {"Carry On Jatta", "Qismat", "Shadaa", "Sufna", "Ardaas", "Jatt & Juliet", "Angrej", "Punjab 1984", "Chal Mera Putt", "Muklawa", "Super Singh", "Saunkan Saunkne", "Bambukat", "Kala Shah Kala", "Love Punjab", "Manje Bistre", "Nikka Zaildar", "Honsla Rakh", "Warning", "Laung Laachi"};

System.out.println("The number of tamil movies are: "+tamilMovies.length);
for(String tamilMovie:tamilMovies)System.out.println(tamilMovie);

System.out.println();
System.out.println("The number of Bengal movies are: "+bengaliMovies.length);
for(String bengaliMovie : bengaliMovies)System.out.println(bengaliMovie);
System.out.println();

System.out.println("The number of marathi movie are: "+marathiMovies.length);
for(String marathiMovie : marathiMovies) System.out.println(marathiMovie);
System.out.println();

System.out.println("The number of Malayalam movie are :"+gujaratiMovies.length);
for(String gujaratiMovie : gujaratiMovies) System.out.println(gujaratiMovie);
System.out.println();

System.out.println("The number of punjabi movies are : "+punjabiMovies.length);
for(String punjabiMovie : punjabiMovies) System.out.println(punjabiMovie);


}

}