package com.ohgiraffers.chap05.level02;

import java.util.Scanner;

public class Question {

    public static void main(String[] args) {
        /* Q1. 2x3 크기의 정수형 정변 배열을 선언하고, 사용자로부터 값을 입력받아 저장한 후 출력하세요.
         *
         * -- 입력 예시 --
         * 배열 값을 입력하세요:
         * 1 2 3
         * 4 5 6
         *
         * -- 출력 예시 --
         * 배열의 값:
         * 1 2 3
         * 4 5 6
         * */
        Scanner sc = new Scanner(System.in);
        int[][] iarr = new int[2][3];

        System.out.println("배열 값을 입력하세요:");
        for (int i = 0; i < iarr.length; i++) {
            for (int j = 0; j < iarr[i].length; j++) {
                iarr[i][j] = sc.nextInt();
            }
        }

        System.out.println("배열의 값:");
        for (int i = 0; i < iarr.length; i++) {
            for (int j = 0; j < iarr[i].length; j++) {
                System.out.print(iarr[i][j]);
                if (j < iarr[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


        /* Q2. 2개의 정수형 배열을 선언하고, 얕은 복사를 수행한 후 배열의 내용을 출력하세요.
         *
         * -- 입력 예시 --
         * 첫 번째 배열 값을 입력하세요: 1 2 3
         * 두 번째 배열 값 (복사 후): 1 2 3
         * */
        sc = new Scanner(System.in);
        int[] intArr = new int[3];
        System.out.print("첫 번째 배열 값을 입력하세요: ");
        for (int i = 0; i < intArr.length; i++) {
            intArr[i] = sc.nextInt();
        }

        int[] intArr2 = intArr;
        System.out.print("두 번째 배열 값 (복사 후): ");
        for (int i = 0; i < intArr2.length; i++) {
            System.out.print(intArr2[i]+" ");
        }
        System.out.println();
    }
}
