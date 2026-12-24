package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Q2 {
    public void checkNum2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 하나 입력하세요 : ");
        int num = sc.nextInt();

        if(num % 2 == 0) System.out.println("짝수다.");
        else if (num % 2 == 1) System.out.println("홀수다.");
    }
}
