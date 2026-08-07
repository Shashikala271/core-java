package com.xworkz.exceptionhandling;

import java.util.Scanner;

public class Block {

    public static void main(String[] args) {
        System.out.println("Main Started");

        m();
        System.out.println("main ended");
    }


    public static void m() {
        System.out.println("m started");
        Scanner sc = null;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter the number only ");
            sc.nextInt();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sc != null) {
                System.out.println("Scanner object is closed in finalllyyy");
                sc.close();
            }
        }

        System.out.println("m ended");
    }
            }