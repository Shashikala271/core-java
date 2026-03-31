class NutritionTableRunner {

    public static void main(String[] nutrition) {

        System.out.println("Started with Encapsulation.............");

        NutritionTable n1 = new NutritionTable();
        n1.setItemId(1);
        n1.setItemName("Apple");
        n1.setCalories(52);
        n1.setProtein(0.3);
        n1.setFat(0.2);
        n1.setCarbs(14);
        n1.setHealthy(true);

        System.out.println("Id: " + n1.getItemId());
        System.out.println("Name: " + n1.getItemName());
        System.out.println("Calories: " + n1.getCalories());
        System.out.println("Protein: " + n1.getProtein());
        System.out.println("Fat: " + n1.getFat());
        System.out.println("Carbs: " + n1.getCarbs());
        System.out.println("Healthy: " + n1.isHealthy());
        System.out.println("--------------------------------");

        NutritionTable n2 = new NutritionTable();
        n2.setItemId(2);
        n2.setItemName("Burger");
        n2.setCalories(295);
        n2.setProtein(17);
        n2.setFat(12);
        n2.setCarbs(30);
        n2.setHealthy(false);

        System.out.println("Id: " + n2.getItemId());
        System.out.println("Name: " + n2.getItemName());
        System.out.println("Calories: " + n2.getCalories());
        System.out.println("Protein: " + n2.getProtein());
        System.out.println("Fat: " + n2.getFat());
        System.out.println("Carbs: " + n2.getCarbs());
        System.out.println("Healthy: " + n2.isHealthy());
        System.out.println("--------------------------------");

        NutritionTable n3 = new NutritionTable();
        n3.setItemId(3);
        n3.setItemName("Milk");
        n3.setCalories(150);
        n3.setProtein(8);
        n3.setFat(8);
        n3.setCarbs(12);
        n3.setHealthy(true);

        System.out.println("Id: " + n3.getItemId());
        System.out.println("Name: " + n3.getItemName());
        System.out.println("Calories: " + n3.getCalories());
        System.out.println("Protein: " + n3.getProtein());
        System.out.println("Fat: " + n3.getFat());
        System.out.println("Carbs: " + n3.getCarbs());
        System.out.println("Healthy: " + n3.isHealthy());
        System.out.println("--------------------------------");

        NutritionTable n4 = new NutritionTable();
        n4.setItemId(4);
        n4.setItemName("Pizza");
        n4.setCalories(266);
        n4.setProtein(11);
        n4.setFat(10);
        n4.setCarbs(33);
        n4.setHealthy(false);

        System.out.println("Id: " + n4.getItemId());
        System.out.println("Name: " + n4.getItemName());
        System.out.println("Calories: " + n4.getCalories());
        System.out.println("Protein: " + n4.getProtein());
        System.out.println("Fat: " + n4.getFat());
        System.out.println("Carbs: " + n4.getCarbs());
        System.out.println("Healthy: " + n4.isHealthy());
        System.out.println("--------------------------------");

        NutritionTable n5 = new NutritionTable();
        n5.setItemId(5);
        n5.setItemName("Egg");
        n5.setCalories(155);
        n5.setProtein(13);
        n5.setFat(11);
        n5.setCarbs(1.1);
        n5.setHealthy(true);

        System.out.println("Id: " + n5.getItemId());
        System.out.println("Name: " + n5.getItemName());
        System.out.println("Calories: " + n5.getCalories());
        System.out.println("Protein: " + n5.getProtein());
        System.out.println("Fat: " + n5.getFat());
        System.out.println("Carbs: " + n5.getCarbs());
        System.out.println("Healthy: " + n5.isHealthy());
        System.out.println("--------------------------------");
		
		NutritionTable n6 = new NutritionTable();
n6.setItemId(6);
n6.setItemName("Banana");
n6.setCalories(89);
n6.setProtein(1.1);
n6.setFat(0.3);
n6.setCarbs(23);
n6.setHealthy(true);

System.out.println("Id: " + n6.getItemId());
System.out.println("Name: " + n6.getItemName());
System.out.println("Calories: " + n6.getCalories());
System.out.println("Protein: " + n6.getProtein());
System.out.println("Fat: " + n6.getFat());
System.out.println("Carbs: " + n6.getCarbs());
System.out.println("Healthy: " + n6.isHealthy());
System.out.println("--------------------------------");

NutritionTable n7 = new NutritionTable();
n7.setItemId(7);
n7.setItemName("Fries");
n7.setCalories(312);
n7.setProtein(3.4);
n7.setFat(15);
n7.setCarbs(41);
n7.setHealthy(false);

System.out.println("Id: " + n7.getItemId());
System.out.println("Name: " + n7.getItemName());
System.out.println("Calories: " + n7.getCalories());
System.out.println("Protein: " + n7.getProtein());
System.out.println("Fat: " + n7.getFat());
System.out.println("Carbs: " + n7.getCarbs());
System.out.println("Healthy: " + n7.isHealthy());
System.out.println("--------------------------------");

NutritionTable n8 = new NutritionTable();
n8.setItemId(8);
n8.setItemName("Rice");
n8.setCalories(130);
n8.setProtein(2.7);
n8.setFat(0.3);
n8.setCarbs(28);
n8.setHealthy(true);

System.out.println("Id: " + n8.getItemId());
System.out.println("Name: " + n8.getItemName());
System.out.println("Calories: " + n8.getCalories());
System.out.println("Protein: " + n8.getProtein());
System.out.println("Fat: " + n8.getFat());
System.out.println("Carbs: " + n8.getCarbs());
System.out.println("Healthy: " + n8.isHealthy());
System.out.println("--------------------------------");

NutritionTable n9 = new NutritionTable();
n9.setItemId(9);
n9.setItemName("Chocolate");
n9.setCalories(546);
n9.setProtein(4.9);
n9.setFat(31);
n9.setCarbs(61);
n9.setHealthy(false);

System.out.println("Id: " + n9.getItemId());
System.out.println("Name: " + n9.getItemName());
System.out.println("Calories: " + n9.getCalories());
System.out.println("Protein: " + n9.getProtein());
System.out.println("Fat: " + n9.getFat());
System.out.println("Carbs: " + n9.getCarbs());
System.out.println("Healthy: " + n9.isHealthy());
System.out.println("--------------------------------");

NutritionTable n10 = new NutritionTable();
n10.setItemId(10);
n10.setItemName("Chicken");
n10.setCalories(239);
n10.setProtein(27);
n10.setFat(14);
n10.setCarbs(0);
n10.setHealthy(true);

System.out.println("Id: " + n10.getItemId());
System.out.println("Name: " + n10.getItemName());
System.out.println("Calories: " + n10.getCalories());
System.out.println("Protein: " + n10.getProtein());
System.out.println("Fat: " + n10.getFat());
System.out.println("Carbs: " + n10.getCarbs());
System.out.println("Healthy: " + n10.isHealthy());
System.out.println("--------------------------------");

NutritionTable n11 = new NutritionTable();
n11.setItemId(11);
n11.setItemName("IceCream");
n11.setCalories(207);
n11.setProtein(3.5);
n11.setFat(11);
n11.setCarbs(24);
n11.setHealthy(false);

System.out.println("Id: " + n11.getItemId());
System.out.println("Name: " + n11.getItemName());
System.out.println("Calories: " + n11.getCalories());
System.out.println("Protein: " + n11.getProtein());
System.out.println("Fat: " + n11.getFat());
System.out.println("Carbs: " + n11.getCarbs());
System.out.println("Healthy: " + n11.isHealthy());
System.out.println("--------------------------------");

NutritionTable n12 = new NutritionTable();
n12.setItemId(12);
n12.setItemName("Paneer");
n12.setCalories(265);
n12.setProtein(18);
n12.setFat(20);
n12.setCarbs(1.2);
n12.setHealthy(true);

System.out.println("Id: " + n12.getItemId());
System.out.println("Name: " + n12.getItemName());
System.out.println("Calories: " + n12.getCalories());
System.out.println("Protein: " + n12.getProtein());
System.out.println("Fat: " + n12.getFat());
System.out.println("Carbs: " + n12.getCarbs());
System.out.println("Healthy: " + n12.isHealthy());
System.out.println("--------------------------------");

NutritionTable n13 = new NutritionTable();
n13.setItemId(13);
n13.setItemName("Soda");
n13.setCalories(150);
n13.setProtein(0);
n13.setFat(0);
n13.setCarbs(39);
n13.setHealthy(false);

System.out.println("Id: " + n13.getItemId());
System.out.println("Name: " + n13.getItemName());
System.out.println("Calories: " + n13.getCalories());
System.out.println("Protein: " + n13.getProtein());
System.out.println("Fat: " + n13.getFat());
System.out.println("Carbs: " + n13.getCarbs());
System.out.println("Healthy: " + n13.isHealthy());
System.out.println("--------------------------------");

NutritionTable n14 = new NutritionTable();
n14.setItemId(14);
n14.setItemName("Salad");
n14.setCalories(50);
n14.setProtein(2);
n14.setFat(0.5);
n14.setCarbs(10);
n14.setHealthy(true);

System.out.println("Id: " + n14.getItemId());
System.out.println("Name: " + n14.getItemName());
System.out.println("Calories: " + n14.getCalories());
System.out.println("Protein: " + n14.getProtein());
System.out.println("Fat: " + n14.getFat());
System.out.println("Carbs: " + n14.getCarbs());
System.out.println("Healthy: " + n14.isHealthy());
System.out.println("--------------------------------");

NutritionTable n15 = new NutritionTable();
n15.setItemId(15);
n15.setItemName("Pasta");
n15.setCalories(131);
n15.setProtein(5);
n15.setFat(1.1);
n15.setCarbs(25);
n15.setHealthy(false);

System.out.println("Id: " + n15.getItemId());
System.out.println("Name: " + n15.getItemName());
System.out.println("Calories: " + n15.getCalories());
System.out.println("Protein: " + n15.getProtein());
System.out.println("Fat: " + n15.getFat());
System.out.println("Carbs: " + n15.getCarbs());
System.out.println("Healthy: " + n15.isHealthy());
System.out.println("--------------------------------");

NutritionTable n16 = new NutritionTable();
n16.setItemId(16);
n16.setItemName("Fish");
n16.setCalories(206);
n16.setProtein(22);
n16.setFat(12);
n16.setCarbs(0);
n16.setHealthy(true);

System.out.println("Id: " + n16.getItemId());
System.out.println("Name: " + n16.getItemName());
System.out.println("Calories: " + n16.getCalories());
System.out.println("Protein: " + n16.getProtein());
System.out.println("Fat: " + n16.getFat());
System.out.println("Carbs: " + n16.getCarbs());
System.out.println("Healthy: " + n16.isHealthy());
System.out.println("--------------------------------");

NutritionTable n17 = new NutritionTable();
n17.setItemId(17);
n17.setItemName("Donut");
n17.setCalories(452);
n17.setProtein(4.9);
n17.setFat(25);
n17.setCarbs(51);
n17.setHealthy(false);

System.out.println("Id: " + n17.getItemId());
System.out.println("Name: " + n17.getItemName());
System.out.println("Calories: " + n17.getCalories());
System.out.println("Protein: " + n17.getProtein());
System.out.println("Fat: " + n17.getFat());
System.out.println("Carbs: " + n17.getCarbs());
System.out.println("Healthy: " + n17.isHealthy());
System.out.println("--------------------------------");

NutritionTable n18 = new NutritionTable();
n18.setItemId(18);
n18.setItemName("Oats");
n18.setCalories(389);
n18.setProtein(17);
n18.setFat(7);
n18.setCarbs(66);
n18.setHealthy(true);

System.out.println("Id: " + n18.getItemId());
System.out.println("Name: " + n18.getItemName());
System.out.println("Calories: " + n18.getCalories());
System.out.println("Protein: " + n18.getProtein());
System.out.println("Fat: " + n18.getFat());
System.out.println("Carbs: " + n18.getCarbs());
System.out.println("Healthy: " + n18.isHealthy());
System.out.println("--------------------------------");

NutritionTable n19 = new NutritionTable();
n19.setItemId(19);
n19.setItemName("Cake");
n19.setCalories(350);
n19.setProtein(6);
n19.setFat(15);
n19.setCarbs(50);
n19.setHealthy(false);

System.out.println("Id: " + n19.getItemId());
System.out.println("Name: " + n19.getItemName());
System.out.println("Calories: " + n19.getCalories());
System.out.println("Protein: " + n19.getProtein());
System.out.println("Fat: " + n19.getFat());
System.out.println("Carbs: " + n19.getCarbs());
System.out.println("Healthy: " + n19.isHealthy());
System.out.println("--------------------------------");

NutritionTable n20 = new NutritionTable();
n20.setItemId(20);
n20.setItemName("Orange");
n20.setCalories(47);
n20.setProtein(0.9);
n20.setFat(0.1);
n20.setCarbs(12);
n20.setHealthy(true);

System.out.println("Id: " + n20.getItemId());
System.out.println("Name: " + n20.getItemName());
System.out.println("Calories: " + n20.getCalories());
System.out.println("Protein: " + n20.getProtein());
System.out.println("Fat: " + n20.getFat());
System.out.println("Carbs: " + n20.getCarbs());
System.out.println("Healthy: " + n20.isHealthy());
System.out.println("--------------------------------");

    }
}