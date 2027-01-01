package com.ohgiraffers.level02.normal;

import java.util.Scanner;

public class Application02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] original = new int[3];

        System.out.print("첫 번째 배열 값을 입력하세요: ");

        for (int i = 0; i < original.length; i++) {
            original[i] = sc.nextInt();
        }

        int[] copy = original; // 얕은 복사

        System.out.print("두 번째 배열 값 (복사 후): ");

        for (int num : copy) {
            System.out.print(num + " ");
        }

        System.out.println();

        sc.close();
    }
}
