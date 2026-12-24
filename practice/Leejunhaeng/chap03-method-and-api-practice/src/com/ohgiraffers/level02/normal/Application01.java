package com.ohgiraffers.level02.normal;

public class Application01 {
    public static void main(String[] args) {
        RandomMaker randomMaker = new RandomMaker();
        System.out.println("1 ~ 100 난수 : " + randomMaker.generate());
        System.out.println("50 ~ 60 난수 : " + randomMaker.generateInRange(50, 60));
        System.out.println("");

        
        // Question02
        System.out.println("max(20, 35) : " + Math.max(20, 35));
        System.out.println("min(20, 35) : " + Math.min(20, 35));
        System.out.println("abs(-17) : " + Math.abs(-17));
        System.out.println("pow(2, 10) : " + Math.pow(2, 10));
        System.out.println("sqrt(81) : " + Math.sqrt(81));
    }
}
