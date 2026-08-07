package com.xworkz.exceptionhandling;
public class NullPointer {
    public static void main(String[] args) {
        try {
            String s=null;
            System.out.println("value is null");
        }catch (NullPointerException e){
            System.out.println("The value assigned is null ");
        }


    }

}
