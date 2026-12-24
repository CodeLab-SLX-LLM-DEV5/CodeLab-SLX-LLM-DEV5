package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public  class Calculator {

    Scanner sc = new Scanner(System.in);

    public void checkMethod(){System.out.println("메소드 호출 확인");}

    public int sumTwoNumber(int a, int b) {return a + b;}
    public int minusTwoNumber(int a, int b){return a - b;}
    public int multiTwoNumber(int a, int b){return a * b;}
    public int divideTwoNumber(int a, int b){return a / b;}

}