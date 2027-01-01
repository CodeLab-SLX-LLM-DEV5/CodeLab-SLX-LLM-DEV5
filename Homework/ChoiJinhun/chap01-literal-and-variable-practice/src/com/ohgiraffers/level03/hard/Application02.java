package com.ohgiraffers.level03.hard;

public class Application02 {

    public static void main(String[] args) {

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

        /* 설명. 형변환 시 데이터 손실
         *  ① double → int: 소수점 이하가 잘려나간다(반올림이 아니라 절삭).
         *  ② long → int: int 가 표현할 수 있는 32비트보다 큰 값이라면,
         *     상위 비트가 잘려나가 전혀 다른 값이 된다.
         *  큰 자료형 → 작은 자료형으로 변환할 때는 항상 데이터 손실 가능성을 의식해야 한다.
         * */
    }
}
