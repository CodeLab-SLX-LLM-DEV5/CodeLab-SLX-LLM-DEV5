package com.ohgiraffers.level03.hard;

public class Question {

    public static void main(String[] args) {

        /* 안내. 이 레벨은 난이도가 있는 편입니다. 너무 어려우면 모범답안을 먼저 보고
         *      흐름을 파악한 뒤, 직접 다시 풀어보면 학습 효과가 더 좋습니다.
         * */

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

        final int MAX_VALUE = Integer.MAX_VALUE;
        final int MIN_VALUE = Integer.MIN_VALUE;

        System.out.println("int 최댓값 : " + MAX_VALUE);
        System.out.println("int 최솟값 : " + MIN_VALUE);
        System.out.println("최댓값 + 1 : " + (MAX_VALUE + 1));
        System.out.println("최솟값 - 1 : " + (MIN_VALUE - 1));

        /* Q2. 다음 변수들을 선언하고, 형변환 시 발생하는 데이터 손실을 직접 확인하세요.
         *  단, 강제 형변환(명시적 형변환) 문법을 사용해야 합니다.
         *
         *   - double dNum = 3.99;
         *   - long lNum = 12345678901L;
         *
         *  dNum 을 int 로 변환했을 때의 결과(소수점 손실)와,
         *  lNum 을 int 로 변환했을 때의 결과(상위 비트 손실)를 출력하세요.
         *
         * -- 출력 예시 --
         * double 원본 : 3.99
         * int 로 강제 변환 : 3
         * long 원본 : 12345678901
         * int 로 강제 변환 : -539222987
         * */
        double dNum = 3.99;
        long lNum = 12345678901L;

        System.out.println("double 원본 : " + dNum);
        System.out.println("int 로 강제 변환 : " + (int) dNum);
        System.out.println("long 원본 : " + lNum);
        System.out.println("int 로 강제 변환 : " + (int) lNum);

        /* Q3. 자동 형변환과 명시적 형변환의 차이를 직접 확인하는 문제입니다.
         *  다음 두 변수를 선언하고, 아래 조건에 맞춰 결과를 출력하세요.
         *
         *   - int iNum = 10;
         *   - double dNum = 3.5;
         *
         *  ① 두 값을 더한 결과(자동 형변환)
         *  ② 위 ①의 결과를 int 로 강제 형변환한 결과(명시적 형변환)
         *  ③ char 'A' 와 int 1 을 더한 결과(자동 형변환)
         *  ④ 위 ③의 결과를 char 로 강제 형변환한 결과(명시적 형변환)
         *
         * -- 출력 예시 --
         * iNum + dNum (자동) : 13.5
         * (int)(iNum + dNum) (강제) : 13
         * 'A' + 1 (자동) : 66
         * (char)('A' + 1) (강제) : B
         * */
        int iNum = 10;
        dNum = 3.5;

        System.out.println("iNum + dNum (자동) : " + (iNum + dNum));
        System.out.println("(int)(iNum + dNum) (강제) : " + (int)(iNum + dNum));
        System.out.println("'A' + 1 (자동) : " + ('A' + 1));
        System.out.println("(char)('A' + 1) (강제) : " + (char)('A' + 1));
    }
}
