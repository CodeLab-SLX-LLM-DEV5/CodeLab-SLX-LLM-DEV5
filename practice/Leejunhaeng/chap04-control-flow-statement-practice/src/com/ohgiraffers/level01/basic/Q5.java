package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Q5 {
    public void sumInputEvenNumber(){
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력하세요 : ");
        int num = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= num; i++){
            if (i % 2 == 0) sum += i;
        }
        System.out.printf("1부터 %d까지 짝수의 합 : %d\n", num, sum);
    }
}
