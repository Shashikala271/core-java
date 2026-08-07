package com.xworkz.exceptionhandling.classnotfoundex;

import java.util.Scanner;

public class CompileEx {

    public static void main(String[] args)  {

        System.out.println("main started");

            m();
        System.out.println("Main ended ");
    }

    public  static  void m(){
        System.out.println("m started");

            m1();

        System.out.println("m ended ");
    }
    public  static  void m1() {
        System.out.println("m1 started");


            m2();


        System.out.println("m1 ended ");
    }

    public  static  void m2() {
        System.out.println("m2 started");

        try {
            Class ref = Class.forName("com.xworkz.exceptionhandling.thows.ThrowsRunner");
            System.out.println(ref.getMethods());

            int i[] = new int[2];
            i[0] = 1;
            i[1] = 2;
            //i[2] = 3;

            Scanner sc= new Scanner(System.in);
            System.out.println("Enter the number only");
            int n= sc.nextInt();

        } /*catch (ClassNotFoundException | ArrayIndexOutOfBoundsException c){
            c.printStackTrace();
        }*/
        /*catch (ClassNotFoundException | Exception e){
            e.printStackTrace(); // this is not possible gives error - cant use the parent exception with the other
        }*/

        catch (ClassNotFoundException e){  // can use like this also
            System.out.println("1st catch");
            e.printStackTrace();
        }catch (ArrayIndexOutOfBoundsException a){
            System.out.println("2nd catch ");
            a.printStackTrace();
        }catch (Exception e){
            System.out.println("i will catch everything");
            e.printStackTrace();
        }
        System.out.println("m2 ended ");
    }
}
