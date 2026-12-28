package com.ohgiraffers.chap05.level03;

import java.util.Arrays;
import java.util.Scanner;

public class Question {
    public static void main(String[] args) {
        /* 안내. 이 레벨은 난이도가 있는 편입니다. 너무 어려우면 모범답안을 먼저 보고
         *      흐름을 파악한 뒤, 직접 다시 풀어보면 학습 효과가 더 좋습니다.
         * */

        /* Q1. 정수형 배열에 저장된 값들을 순차 정렬(오름차순)하여 출력하세요.
         *
         * -- 입력 예시 --
         * 정수 5개를 입력하세요: 5 2 3 1 4
         *
         * -- 출력 예시 --
         * 정렬된 값: 1 2 3 4 5
         * */
        Scanner sc = new Scanner(System.in);
        int[] iarr = new int[5];

        System.out.println("정수 5개를 입력하세요:");
        for (int i = 0; i < iarr.length; i++) {
            iarr[i] = sc.nextInt();
        }

        int bigNum = 0;
        for (int i = 0; i < iarr.length-1; i++) {
            for (int j = i+1; j < iarr.length; j++) {
                if(iarr[i] > iarr[j]){
                    bigNum = iarr[i];
                    iarr[i] = iarr[j];
                    iarr[j] = bigNum;
                }
            }
        }

        System.out.print("정렬된 값: ");
        for (int inum : iarr) {
            System.out.print(inum+" ");
        }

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
        sc = new Scanner(System.in);
        int[][] iArr = new int[3][];
        iArr[0] = new int[2];
        iArr[1] = new int[3];
        iArr[2] = new int[1];

        System.out.println("배열 값을 입력하세요:");
        for (int i = 0; i < iArr.length; i++) {
            for (int j = 0; j < iArr[i].length; j++) {
                iArr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < iArr.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < iArr[i].length; j++) {
                rowSum += iArr[i][j];
            }
            System.out.println("행 "+(i+1)+"의 합: " + rowSum);
        }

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
        int[] origin = {1, 2, 3};
        int[] shallow = origin;
        shallow[0] = 99;
        System.out.println("[얕은 복사] shallow = " + Arrays.toString(shallow));
        System.out.println("[얕은 복사] origin = " + Arrays.toString(origin));

        origin[0] = 1;
        int[] deep = new int[origin.length];
        for (int i = 0; i < origin.length; i++) {
            deep[i] = origin[i];
        }
        deep[0] = 0;
        System.out.println("[깊은 복사] origin = " + Arrays.toString(origin));
        System.out.println("[깊은 복사] deep = " + Arrays.toString(deep));


    }
}
