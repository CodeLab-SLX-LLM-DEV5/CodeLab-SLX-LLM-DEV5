package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Q2 {
    public void inputArrayReverse(){
        int[] arr1 = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.print("정수 5개를 입력하세요: ");
        for (int i = 0; i < arr1.length; i++){
            int num = sc.nextInt();
            arr1[i] = num;
        }
        System.out.print("저장된 값: ");
        for (int i = arr1.length - 1; i >= 0; i--) {    // 4 3 2 1 0
            System.out.print(arr1[i] + " ");
        }
    }
}
