package com.ohgiraffers.chap04.level01;

import java.util.Scanner;

public class Calculator {

    /* Q1. 정수를 하나 입력 받아 그 수가 양수이면 "양수다." 라고 출력하고,
     * 양수가 아닌 경우 "양수가 아니다." 라고 출력하세요.
     *
     * -- 입력 예시 --
     * 정수를 하나 입력하세요 : 5
     *
     * -- 출력 예시 --
     * 양수다.
     * */
    public void checkMethod() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1. 정수를 하나 입력하세요 :");
        int inputNumber = sc.nextInt();

        if (inputNumber > 0) {
            System.out.println("양수다.");
        } else {
            System.out.println("양수가 아니다.");
        }

    }

    /* Q2. 정수를 입력 받아 그 수가 짝수인지 홀수인지 판단해서 결과를 출력하세요.
     * 짝수인 경우 "짝수다." 출력, 홀수인 경우 "홀수다." 출력
     *
     * -- 입력 예시 --
     * 정수를 하나 입력하세요 : 5
     *
     * -- 출력 예시 --
     * 홀수다.
     * */
    public void checkMethod2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("2. 정수를 하나 입력하세요 :");
        int inputNumber2 = sc.nextInt();

        if (inputNumber2 % 2 != 0) {
            System.out.println("홀수다.");
        } else {
            System.out.println("짝수다.");
        }
    }

    /* Q3. 1부터 10까지 합계를 구하고 결과를 출력하세요. (반복문 사용)
     *
     * -- 출력 예시 --
     * 1부터 10까지의 합 : 55
     * */
    public void numberSum() {
        int sumNumber = 0;

        for (int i = 1; i <= 10; i++) {
            sumNumber += i;
        }

        System.out.printf("3. %d부터 %d까지의 합 : %d \n", 1, 10, sumNumber);
    }


    /* Q4. 정수 한 개를 입력 받고, 1부터 입력 받은 정수까지의 합을 계산해서 출력하세요.
     *
     * -- 입력 예시 --
     * 정수를 입력하세요 : 5
     *
     * -- 출력 예시 --
     * 1부터 5까지의 합 : 15
     * */
    public void numberSum2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("4. 정수를 입력하세요 :");
        int inputNumber = sc.nextInt();

        int sumNumber = 0;

        for (int i = 1; i <= inputNumber; i++) {
            sumNumber += i;
        }

        System.out.printf("%d부터 %d까지의 합 : %d \n", 1, inputNumber, sumNumber);
    }

    /* Q5. 1부터 입력받은 정수까지의 짝수의 합을 구하세요.
     *
     * -- 입력 예시 --
     * 정수를 입력하세요 : 10
     *
     * -- 출력 예시 --
     * 1부터 10까지 짝수의 합 : 30
     * */
    public void numberSum3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("5. 정수를 입력하세요 :");
        int inputNumber = sc.nextInt();

        int sumNumber = 0;

        for (int i = 1; i <= inputNumber; i++) {
            if (i % 2 == 0) {
                sumNumber += i;
            }
        }

        System.out.printf("%d부터 %d까지 짝수의 합 : %d \n", 1, inputNumber, sumNumber);
    }
}
