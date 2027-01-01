package com.ohgiraffers.level03.hard;

public class Application01 {

    public static void main(String[] args) {

        /* Q1. 상수(final)를 활용해 int 자료형의 최댓값과 최솟값을 저장하고,
         *  최댓값에 1을 더하면 어떤 값이 되는지(오버플로우),
         *  최솟값에서 1을 빼면 어떤 값이 되는지(언더플로우) 출력하세요.
         *  단, 최댓값/최솟값은 직접 숫자로 적지 말고 Integer.MAX_VALUE / Integer.MIN_VALUE 를 사용하세요.
         *
         * -- 출력 예시 --
         * int 최댓값 : 2147483647
         * int 최솟값 : -2147483648
         * 최댓값 + 1 : -2147483648
         * 최솟값 - 1 : 2147483647
         * */

        final int INT_MAX = Integer.MAX_VALUE;
        final int INT_MIN = Integer.MIN_VALUE;

        System.out.println("int 최댓값 : " + INT_MAX);
        System.out.println("int 최솟값 : " + INT_MIN);
        System.out.println("최댓값 + 1 : " + (INT_MAX + 1));
        System.out.println("최솟값 - 1 : " + (INT_MIN - 1));

        /* 설명. 오버플로우와 언더플로우
         *  int 자료형은 4바이트(32비트) 공간에 값을 저장한다.
         *  표현 가능한 범위를 넘어가면, 값이 반대편 끝으로 순환(wrap-around)된다.
         *  - 최댓값(2147483647) + 1 → 최솟값(-2147483648)
         *  - 최솟값(-2147483648) - 1 → 최댓값(2147483647)
         *  이런 현상을 각각 오버플로우, 언더플로우라고 한다.
         * */
    }
}
