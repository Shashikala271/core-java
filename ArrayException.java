package com.xworkz.exceptionhandling;

public class ArrayException {

    public static void main(String[] args) {
      //  int [] arr={1,2,3,4};

        try {
            int [] arr={1,2,3,4};
            System.out.println(arr[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array size is  less ");
        }

    }
}
