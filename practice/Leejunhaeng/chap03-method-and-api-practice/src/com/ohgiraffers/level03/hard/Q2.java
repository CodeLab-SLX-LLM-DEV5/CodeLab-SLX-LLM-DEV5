package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        // Q2.
        Scanner sc = new Scanner(System.in);
        System.out.print("나이를 입력하세요 : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("이름을 입력하세요 : ");
        String name = sc.nextLine();

        System.out.print("좋아하는 색을 한 단어로 입력하세요 : ");
        String color = sc.nextLine();

        System.out.printf("나이 : %d\n이름 : %s\n좋아하는 색 : %s\n", age, name, color);
    }
}
