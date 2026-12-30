package com.ohgiraffers.chap05;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /* Q1. 정수를 하나 입력 받아 그 수가 양수이면 "양수다." 라고 출력하고,
         * 양수가 아닌 경우 "양수가 아니다." 라고 출력하세요.
         *
         * -- 입력 예시 --
         * 정수를 하나 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 양수다.
         * */
        System.out.print("정수를 하나 입력하세요 : ");
        int plusMinus = sc.nextInt();
        if(plusMinus > 0){
            System.out.println("양수다.");
        }else{
            System.out.println("양수가 아니다.");
        }
        /* Q2. 정수를 입력 받아 그 수가 짝수인지 홀수인지 판단해서 결과를 출력하세요.
         * 짝수인 경우 "짝수다." 출력, 홀수인 경우 "홀수다." 출력
         *
         * -- 입력 예시 --
         * 정수를 하나 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 홀수다.
         * */

        System.out.print("정수를 하나 입력하세요 : ");
        int oddEvenNumber = sc.nextInt();

        if(oddEvenNumber%2 == 1){
            System.out.println("홀수다.");

        }else{
            if(oddEvenNumber == 0){
                System.out.println("0이다");
            }else{
                System.out.println("짝수다.");
            }
        }

        /* Q3. 1부터 10까지 합계를 구하고 결과를 출력하세요. (반복문 사용)
         *
         * -- 출력 예시 --
         * 1부터 10까지의 합 : 55
         * */
        int num3 = 0;
        for (int i = 1; i <=10 ; i++) {
            num3 += i;
        }
        System.out.println("1부터 10까지의 합 = " + num3);


        /* Q4. 정수 한 개를 입력 받고, 1부터 입력 받은 정수까지의 합을 계산해서 출력하세요.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 1부터 5까지의 합 : 15
         * */
        System.out.print("정수를 입력하세요 : ");
        int inputNum4 = sc.nextInt();
        int num4 = 0;
        for (int i = 1; i <= inputNum4; i++) {
            num4 += i;
        }
        System.out.println("1부터 " + inputNum4 + "까지의 합 : " + num4);

        /* Q5. 1부터 입력받은 정수까지의 짝수의 합을 구하세요.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 10
         *
         * -- 출력 예시 --
         * 1부터 10까지 짝수의 합 : 30
         * */

        System.out.print("정수를 입력하세요 : ");
        int inputNum5 = sc.nextInt();
        int num5 = 0;

        for (int i = 1; i <= inputNum5; i++) {

            if(i%2 == 0) num5 += i;
        }
        System.out.println("1부터 " + inputNum5 + "까지 짝수의 합 : " + num5);


        /* Q1. 1~10 사이의 정수 한 개를 입력받아 홀수인지 짝수인지 확인하고,
         * 홀수이면 "홀수다.", 짝수이면 "짝수다."라고 출력하세요.
         * 단, 1~10 사이의 정수가 아닌 경우 "반드시 1~10 사이의 정수를 입력해야 합니다."를 출력하세요.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 홀수다.
         * */
        System.out.print("정수를 입력하세요 : ");
        int inputNum6 = sc.nextInt();
        if( 0 < inputNum6 && inputNum6 <= 10 ){
            if (inputNum6 % 2 == 0) {
                System.out.println("짝수다.");
            } else {
                System.out.println("홀수다.");
            }
        }else {
            System.out.println("반드시 1~10 사이의 정수를 입력해야 합니다.");
        }
        /* Q2. BMI(신체질량지수)를 계산하고, 계산된 값에 따라
         * 저체중(20 미만)인 경우 "당신은 저체중입니다.",
         * 정상체중(20 이상 25 미만)인 경우 "당신은 정상체중입니다.",
         * 과체중(25 이상 30 미만)인 경우 "당신은 과체중입니다.",
         * 비만(30 이상)인 경우 "당신은 비만입니다."를 출력하세요.
         *
         * BMI 계산 방법은 체중(kg) / (신장(m) * 신장(m)) 입니다.
         *
         * -- 입력 예시 --
         * 체중(kg)을 입력하세요: 67
         * 신장(m)을 입력하세요: 1.7
         *
         * -- 출력 예시 --
         * 당신은 정상체중입니다.
         * */
        System.out.print("체중(kg)을 입력하세요: ");
        int bodyWeightNum7 = sc.nextInt();

        System.out.print("신장(m)을 입력하세요: ");
        double heightNum7 = sc.nextDouble();

        int bmi7 = (int)(bodyWeightNum7 / (heightNum7 * heightNum7));

        if(bmi7 >= 30){
            System.out.println("당신은 비만입니다.");
        }else if(bmi7 >= 25){
            System.out.println("당신은 과체중입니다.");
        }else if(bmi7 >= 20){
            System.out.println("당신은 정상체중입니다.");
        }else{
            System.out.println("당신은 저체중입니다.");
        }

        /* Q3. 문자열을 입력 받아서 문자열의 각 인덱스별로 한 글자씩 출력하세요. 8
         *
         * -- 입력 예시 --
         * 문자열을 입력하세요 : apple
         *
         * -- 출력 예시 --
         * 0 : a
         * 1 : p
         * 2 : p
         * 3 : l
         * 4 : e
         * */

        String str8 = "";
        System.out.print("문자열을 입력하세요 : ");
        str8 = sc.nextLine();
        int num8 = str8.length();
        char[] carr8 = new char[num8];
        for (int i = 0; i < str8.length() ; i++) {
            carr8[i] = str8.charAt(i);
            System.out.println( i + " : " + carr8[i]);
        }

        /* 안내. 이 레벨은 난이도가 있는 편입니다. 너무 어려우면 모범답안을 먼저 보고
         *      흐름을 파악한 뒤, 직접 다시 풀어보면 학습 효과가 더 좋습니다.
         * */

        /* Q1. 두 개의 정수를 입력 받아 변수에 저장하고, 연산 기호(+, -, *, /, %)를 입력 받아 해당 연산의 수행 결과를 출력하세요.
         * 단, 준비된 연산기호 외의 문자를 입력하는 경우 "입력하신 연산은 없습니다. 프로그램을 종료합니다." 출력 후 프로그램 종료.
         *
         * -- 입력 예시 --
         * 첫 번째 정수 : 4
         * 두 번째 정수 : 3
         * 연산 기호를 입력하세요 : +
         *
         * -- 출력 예시 --
         * 4 + 3 = 7
         * */
        System.out.print("첫 번째 정수 : ");
        int firstNum9 = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int endNum9 = sc.nextInt();
        sc.nextLine();

        System.out.print("연산 기호를 입력하세요 : ");
        char char9 = sc.nextLine().charAt(0);

        switch (char9){
            case '+' :
                System.out.printf("%d %c %d = %d",firstNum9 , char9, endNum9 , firstNum9 + endNum9);
                break;
            case '-' :
                System.out.printf("%d %c %d = %d",firstNum9 , char9, endNum9 , firstNum9 - endNum9);
                break;
            case '*' :
                System.out.printf("%d %c %d = %d",firstNum9 , char9, endNum9 , firstNum9 * endNum9);
                break;
            case '/' :
                System.out.printf("%d %c %d = %d",firstNum9 , char9, endNum9 , firstNum9 / endNum9);
                break;
            case '%' :
                System.out.printf("%d %c %d = %d",firstNum9 , char9, endNum9 , firstNum9 % endNum9);
                break;
            default:
                System.out.println("입력하신 연산은 없습니다. 프로그램을 종료합니다.");

        }

        /* Q2. 과일 이름("사과", "바나나", "복숭아", "키위") 중 한 가지를 문자열로 입력하면
         * 해당하는 가격에 맞게 상품명과 가격이 출력되게 하세요.
         * 단, 목록에 없는 과일을 입력 시 "준비된 상품이 없습니다." 출력 후 프로그램 종료.
         *
         * -- 입력 예시 --
         * 과일 이름을 입력하세요 : 바나나
         *
         * -- 출력 예시 --
         * 바나나의 가격은 3000원 입니다.
         * */
        System.out.print("과일 이름을 입력하세요 : ");
        String str10 = sc.nextLine();

        switch (str10){
            case "바나나" :
                System.out.println("바나나의 가격은 3000원 입니다");
                break;
            case "사과" :
                System.out.println("사과의 가격은 2000원 입니다");
                break;
            case "복숭아" :
                System.out.println("복숭아의 가격은 1500원 입니다");
                break;
            case "키위" :
                System.out.println("키위의 가격은 1000원 입니다");
                break;
            default:
                System.out.println("준비된 상품이 없습니다.");

        }


        /* Q3. 1부터 100 사이의 난수를 발생시키고, 정수를 입력 받아 난수를 맞추는 프로그램을 작성하세요.
         * 입력한 정수보다 난수가 크면 "입력하신 정수보다 큽니다." 출력,
         * 입력한 정수보다 난수가 작으면 "입력하신 정수보다 작습니다." 출력.
         * 정답을 맞추는 경우 "정답입니다. X회 만에 정답을 맞추셨습니다."를 출력하고 프로그램 종료.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 4
         *
         * -- 출력 예시 --
         * 정답입니다. 3회 만에 정답을 맞추셨습니다.
         * */


        /* 범위를 10으로 해서 정답 도출이 쉽게 되도록 했지만 난 3번만 입력 했는대 34번만에 정답이되었다 난 운이없는가 */
        int forInteger = 1;
        end:
        for(;;){
            int random11 = (int)(Math.random()*100)+1;
            System.out.print("정수를 입력하세요 : ");
            int rdNum11 = sc.nextInt();

            if(random11 == rdNum11){
                System.out.println("정답입니다. " + forInteger +  "회 만에 정답을 맞추셨습니다.");
                break end;
            }else{
                if(random11 > rdNum11){
                    System.out.println("입력하신 정수보다 큽니다.");
                }else{
                    System.out.println("입력하신 정수보다 작습니다.");
                }

            }
            forInteger++;
        }

        /* Q4. 문자열과 검색할 문자를 입력 받아, 해당 문자열에서 검색할 문자가 몇 개 포함되어 있는지를 출력하세요.
         * 단, 문자열에 영문자가 아닌 문자가 섞여 있는 경우 "영문자가 아닌 문자가 포함되어 있습니다." 출력 후 종료.
         * 대소문자를 구분하여 검색.
         *
         * -- 입력 예시 --
         * 문자열 입력 : apple
         * 문자 입력 : p
         *
         * -- 출력 예시 --
         * 포함된 갯수 : 2개
         * */

        System.out.print("문자열 입력 :");
        String str12 = sc.nextLine();
        System.out.print("문자 입력 :");
        char ch12 = sc.next().charAt(0);
        int countNm = 0;
        for (int i = 0; i < str12.length(); i++) {
            if(ch12 == str12.charAt(i)){
                countNm++;
            }
        }
        System.out.println("포함된 갯수 : " + countNm +"개");

        /* Q1. 5개의 정수를 입력받아 배열에 저장한 후, 저장된 값을 순서대로 출력하세요.
         *
         * -- 입력 예시 --
         * 정수 5개를 입력하세요: 1 2 3 4 5
         *
         * -- 출력 예시 --
         * 저장된 값: 1 2 3 4 5
         * */
        int[] arr13 = new int[5];
        for (int i = 0 ; i < arr13.length ;i++) {
            System.out.print("정수 5개를 입력하세요: ");
            int num13 = sc.nextInt();
            arr13[i] = num13;
        }
        for (int i  : arr13) {
            System.out.println("저장된 값 : " + i);
        }

        /* Q2. 5개의 정수를 입력받아 배열에 저장한 후, 저장된 값을 거꾸로 출력하세요.
         *
         * -- 입력 예시 --
         * 정수 5개를 입력하세요: 1 2 3 4 5
         *
         * -- 출력 예시 --
         * 저장된 값 (거꾸로): 5 4 3 2 1
         * */
        int[] arr14 = new int[5];
        for (int i = 0; i < 5 ; i++) {
            System.out.print("정수 5개를 입력하세요: ");
            int num13 = sc.nextInt();
            arr14[i] = num13;
        }
        for (int i = arr14.length-1 ; i >= 0 ; i--) {
            System.out.println("저장된 값 (거꾸로): " + arr14[i]);
        }
        /* Q3. 배열을 "선언과 동시에 초기화" 하는 방식과 "선언만 하고 자동 기본값으로 두는" 방식을
         *  비교하는 문제입니다.
         *
         *  복습 포인트:
         *  - 배열을 선언하면서 동시에 초기화를 할 수 있다.
         *  - 배열에 저장되는 값의 형태별 기본값에 대해 이해할 수 있다.
         *
         *  조건:
         *   ① int[] nums = {10, 20, 30, 40, 50}; 형식으로 선언과 동시에 초기화한 뒤 모든 요소 출력
         *   ② int[] empty = new int[3]; 으로 길이 3 짜리 빈 배열을 만들어 모든 요소 출력 (자동 기본값 0)
         *   ③ String[] names = new String[3]; 로 길이 3 짜리 문자열 배열 만들어 모든 요소 출력 (기본값 null)
         *
         * -- 출력 예시 --
         * nums : 10 20 30 40 50
         * empty(int) : 0 0 0
         * names(String) : null null null
         * */

        int[] nums = {10, 20, 30, 40, 50};
        for (int i : nums) {
            System.out.println("nums : " +i);
        }
        int[] empty = new int[3];
        for (int i : empty) {
            System.out.println("empty : " +i);
        }
        String[] names = new String[3];
        for (String i : names) {
            System.out.println("names : " +i);
        }
    }
}
