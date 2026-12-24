package com.ohgiraffers.level01.basic;

public class Q1 {
    public void inputArray(){
        int[] arr1 = new int[5];
        for (int i = 0; i < arr1.length; i++){
            arr1[i] = i + 1;
        }

        System.out.print("저장된 값: ");
        for (int num: arr1){
            System.out.printf("%d ", num);
        }
    }
}
