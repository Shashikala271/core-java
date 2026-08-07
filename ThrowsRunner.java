package com.xworkz.exceptionhandling.thows;

public class ThrowsRunner {

    public static void main(String[] args)  {

        System.out.println("main started");
       try {
           m();
       }catch (NullPointerException ne){
           ne.printStackTrace();
       }
        System.out.println("Main ended ");
    }

    public  static  void m() throws NullPointerException{
        System.out.println("m started");
       try {
           m1();
       }catch (NullPointerException ne){
           ne.printStackTrace();
       }
        System.out.println("m ended ");
    }
    public  static  void m1() throws NullPointerException{
        System.out.println("m1 started");
        try {

            m2();
        }catch (NullPointerException ne){
            ne.printStackTrace();
            System.out.println("Cant access the method from null reference");
        }

        System.out.println("m1 ended ");
    }

    public  static  void m2() throws NullPointerException{
        System.out.println("m2 started");


        try {
            String s = null;
            System.out.println(s.hashCode());
        }catch (NullPointerException ne){
            ne.printStackTrace();
            System.out.println("Cant access the method from null reference");
        }

            /*String s = null;
            System.out.println(s.hashCode());*/

        System.out.println("m2 ended ");
    }

}
