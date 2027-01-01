package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Application02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] jaggedArray = new int[3][];

        jaggedArray[0] = new int[2];
        jaggedArray[1] = new int[3];
        jaggedArray[2] = new int[1];

        System.out.println("배열 값을 입력하세요:");

        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < jaggedArray.length; i++) {
            
            int rowSum = 0;

            for (int j = 0; j < jaggedArray[i].length; j++) {
                rowSum += jaggedArray[i][j];
            }

            System.out.println("행 " + (i + 1) + "의 합: " + rowSum);
        }

        sc.close();
    }
}
