package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Q4 {
    public void sumInput2(){
        Scanner sc = new Scanner(System.in);

        System.out.print("정수를 입력하세요 : ");
        int num = sc.nextInt();

        int sum = 0;
        for (int i= 1; i <= num; i++){
            sum += i;
        }
        System.out.printf("1부터 %d까지의 합 : %d\n", num, sum);
    }
}
