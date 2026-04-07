class CourseraRunner {
    public static void main(String[] course) {

        Coursera obj = new Coursera();

        CourseraAccount acc = new CourseraAccount();
        acc.setId(102);
        acc.setUsername("learner");
        acc.setEmail("coursera@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



