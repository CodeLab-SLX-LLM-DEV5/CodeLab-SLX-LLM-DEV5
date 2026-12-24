package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int num1 = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int num2 = sc.nextInt();

        sc.nextLine();
        System.out.print("연산 기호(+, -, *, /) : ");
        char op = sc.nextLine().charAt(0);

        if (op == '/' && num2 == 0) {
            System.out.println("0 으로 나눌 수 없습니다.");
        }

        int result = 0;
        switch (op) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': result = num1 / num2; break;

            default:
                System.out.println("지원하지 않는 연산입니다.");
        }

        System.out.printf("%d %c %d = %d", num1, op, num2, result);

        // Q2.

        sc.nextLine();
        System.out.print("나이를 입력하세요 : ");
        int age = sc.nextInt();

        sc.nextLine();
        System.out.print("이름을 입력하세요 : ");
        String name = sc.nextLine();

        sc.nextLine();
        System.out.print("좋아하는 색을 한 단어로 입력하세요 : ");
        char color = sc.nextLine().charAt(0);

        System.out.printf("나이 : %d\n 이름 : %s\n 좋아하는 색 : %c\n", age, name, color);
    }
}
