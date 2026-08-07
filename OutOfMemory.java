package com.xworkz.exceptionhandling;

public class OutOfMemory {
        public static void main(String[] args) {

            try {
                int i[] = new int[100000 * 100000]; // OutOfMemoryError
                i[0] = 8;
                System.out.println(i);
                System.out.println("Memory storage");
            }catch(OutOfMemoryError e){
                System.out.println("Memory storage is not sufficienttt");

            }


        }
    }

