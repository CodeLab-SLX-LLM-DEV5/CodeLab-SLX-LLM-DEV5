package com.ohgiraffers.chap05;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /* Q1. 2x3 크기의 정수형 정변 배열을 선언하고, 사용자로부터 값을 입력받아 저장한 후 출력하세요.
         *
         * -- 입력 예시 --
         * 배열 값을 입력하세요:
         * 1 2 3
         * 4 5 6
         *
         * -- 출력 예시 --
         * 배열의 값:
         * 1 2 3
         * 4 5 6
         * */

//        int[][] iarr1 = new int[2][3];
//
//        for (int i = 0; i < iarr1.length; i++) {
//            for (int j = 0; j < iarr1[i].length; j++) {
//
//                System.out.print("배열 값을 입력하세요 : ");
//                iarr1[i][j] = sc.nextInt();
//            }
//        }
//
//        for (int i = 0; i < iarr1.length; i++) {
//            for (int j = 0; j < iarr1[i].length; j++) {
//                System.out.print(iarr1[i][j] + " ");
//            }
//            System.out.println();
//        }

        /* Q2. 2개의 정수형 배열을 선언하고, 얕은 복사를 수행한 후 배열의 내용을 출력하세요.
         *
         * -- 입력 예시 --
         * 첫 번째 배열 값을 입력하세요: 1 2 3
         * 두 번째 배열 값 (복사 후): 1 2 3
         * */

//        int[] iarr2 = new int[3];
//        for (int i = 0; i < iarr2.length; i++) {
//            System.out.print("첫 번째 배열 값을 입력하세요 : ");
//            iarr2[i] = sc.nextInt();
//        }
//        int[] copy2 = iarr2;
//
//        for(int i : copy2){
//            System.out.print(i + " ");
//        }
//        System.out.println("\niarr2 = " + iarr2);
//        System.out.println("copy2 = " + copy2);

        /* Q1. 정수형 배열에 저장된 값들을 순차 정렬(오름차순)하여 출력하세요.
         *
         * -- 입력 예시 --
         * 정수 5개를 입력하세요: 5 2 3 1 4
         *
         * -- 출력 예시 --
         * 정렬된 값: 1 2 3 4 5
         * */
//        int[] iarr3 = new int[5];
//
//        for (int i = 0; i < iarr3.length; i++) {
//            System.out.print("정수 5개를 입력하세요 : ");
//            iarr3[i] = sc.nextInt();
//        }
//        int copy3 = 0;
//        for (int i = 0; i < iarr3.length ; i++) {
//            for (int j = i; j < iarr3.length; j++ ) {
//                if(iarr3[i] > iarr3[j]){
//                    copy3 = iarr3[i];
//                    iarr3[i] = iarr3[j];
//                    iarr3[j] = copy3;
//                }
//            }
//        }
//        for (int i : iarr3){
//            System.out.print(i + " ");
//        }



        /* Q2. 3x3 크기의 정수형 가변 배열을 선언하고 값을 입력받아 저장한 후, 각 행의 합계를 출력하세요.
         *
         * -- 입력 예시 --
         * 배열 값을 입력하세요:
         * 1 2
         * 3 4 5
         * 6
         *
         * -- 출력 예시 --
         * 행 1의 합: 3
         * 행 2의 합: 12
         * 행 3의 합: 6
         * */
//        int[][] iarr4 = new int[3][];
//        iarr4[0] = new int[2];
//        iarr4[1] = new int[3];
//        iarr4[2] = new int[1];
//
//        for (int i = 0; i < iarr4.length; i++) {
//            for (int j = 0; j < iarr4[i].length; j++) {
//                System.out.print("배열 값을 입력하세요:");
//                iarr4[i][j]= sc.nextInt();
//            }
//        }
//        for (int i = 0; i < iarr4.length; i++) {
//            int sumNum = 0;
//            for (int j = 0; j < iarr4[i].length; j++) {
//                sumNum += iarr4[i][j];
//            }
//            System.out.printf("행 %d의 합: %d\n",i+1,sumNum);
//        }




        /* Q3. 배열의 얕은 복사(shallow copy)와 깊은 복사(deep copy) 의 차이를 직접 비교하세요.
         *
         *  복습 포인트:
         *  - 얕은복사와 깊은복사의 개념을 이해할 수 있다.
         *  - 깊은복사의 방법을 숙지하고 적용할 수 있다.
         *
         *  조건:
         *   ① int[] origin = {1, 2, 3}; 을 준비한다.
         *
         *   ② [얕은 복사] int[] shallow = origin; 으로 같은 배열을 가리키게 한 뒤,
         *      shallow[0] = 99; 로 값을 바꾼다.
         *      origin[0] 도 함께 바뀌었는지 확인하기 위해 origin 을 출력한다.
         *
         *   ③ [깊은 복사] int[] deep = new int[origin.length];
         *      반복문으로 origin 의 각 요소를 deep 으로 복사한 뒤, deep[0] = 0; 으로 값을 바꾼다.
         *      origin 이 영향받지 않았음을 확인하기 위해 origin 을 다시 출력한다.
         *
         * -- 출력 예시 --
         * [얕은 복사] origin : [99, 2, 3]
         * [깊은 복사] origin : [99, 2, 3]
         * [깊은 복사] deep : [0, 2, 3]
         * */
//        int[] origin = {1, 2, 3};
//        int[] shallow = origin;
//        shallow[0] = 99;
//        System.out.println("shallow = " + shallow);
//        System.out.println("origin = " + origin);
//        System.out.println("Arrays.toString(origin) = " + Arrays.toString(origin));
//        System.out.println("Arrays.toString(shallow) = \n" + Arrays.toString(shallow));
//        int[] deep = new int[origin.length];
//        for (int i = 0; i < origin.length; i++) {
//            deep[i] = origin[i];
//        }
//        deep[0] = 0;
//        System.out.println("shallow = " + deep);
//        System.out.println("origin = " + origin);
//        System.out.println("Arrays.toString(origin) = " + Arrays.toString(origin));
//        System.out.println("Arrays.toString(deep) = " + Arrays.toString(deep));

        /* Q1. 다음 조건에 맞는 사용자 정의 자료형(클래스)을 작성하고, 인스턴스를 생성하여 필드를 출력하세요.
         *
         * 복습 포인트:
         * - 사용자 정의의 자료형을 이해할 수 있다.
         * - 클래스와 인스턴스의 차이를 이해하고 설명할 수 있다.
         *
         * 클래스명: Person
         * 필드: 이름(name, 문자열), 나이(age, 정수)
         *
         * 인스턴스 생성: 이름은 "홍길동", 나이는 20으로 설정
         *
         * 출력 예시:
         * 이름: 홍길동
         * 나이: 20
         * */

    }
}
