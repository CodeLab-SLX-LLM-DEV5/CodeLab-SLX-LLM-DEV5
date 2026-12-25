package com.ohgiraffers.chap04.level03;

import java.util.Random;
import java.util.Scanner;

public class Calculator3 {
    Scanner sc = new Scanner(System.in);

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
    public void calculateMethod(){
        System.out.print("1-1. 첫 번째 정수 : ");
        int input1 = sc.nextInt();

        System.out.print("1-2. 두 번째 정수 : ");
        int input2 = sc.nextInt();
        sc.nextLine();

        System.out.print("1-3. 연산 기호를 입력하세요(+, -, *, /, %) : ");
        String input3 = sc.nextLine();

        switch(input3){
            case "+" :
                System.out.printf("%d + %d = %d ", input1,  input2, (input1 + input2)); break;
            case "-" :
                System.out.printf("%d - %d = %d ", input1,  input2, (input1 - input2));   break;
            case "*" :
                System.out.printf("%d * %d = %d ", input1,  input2, (input1 * input2));   break;
            case "/" :
                System.out.printf("%d / %d = %d ", input1,  input2, (input1 / input2));   break;
            case "%" :
                System.out.printf("%d % %d = %d ", input1,  input2, (input1 % input2));   break;
            default :
                System.out.println("입력하신 연산은 없습니다. 프로그램을 종료합니다."); break;
        }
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
    public void checkFruit(){
        System.out.print("2. 과일 이름을 입력하세요 :");
        String inputStr = sc.nextLine();

        switch(inputStr){
            case "사과" :
                System.out.println(inputStr + "의 가격은 3,500원 입니다."); break;
            case "바나나" :
                System.out.println(inputStr + "의 가격은 2,800원 입니다."); break;
            case "복숭아" :
                System.out.println(inputStr + "의 가격은 5,000원 입니다."); break;
            case "키위" :
                System.out.println(inputStr + "의 가격은 4,500원 입니다."); break;
            default :
                System.out.println("준비된 상품이 없습니다.");
        }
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
    public void checkRandomNumber(){
        Random random = new Random();
        int quizNum = random.nextInt(100) + 1;
        System.out.print("3. 정수를 입력하세요 :");
        int inputNum = sc.nextInt();
        int succChkCount = 0;
        boolean succChk = false;

        while(!succChk){
            succChkCount++;

            if(inputNum < quizNum){
                System.out.println("입력하신 정수보다 큽니다.");
                System.out.print("정수를 입력하세요 :");
                inputNum = sc.nextInt();
            } else if(inputNum > quizNum){
                System.out.println("입력하신 정수보다 작습니다.");
                System.out.print("정수를 입력하세요 :");
                inputNum = sc.nextInt();
            } else if(inputNum == quizNum){
                System.out.println("정답입니다. "+succChkCount+"회 만에 정답을 맞추셨습니다.");
                succChk = true;
                break;
            } else {
                System.out.println("다시 입력해 주세요.");
                System.out.print("정수를 입력하세요 :");
                inputNum = sc.nextInt();
            }
        }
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
    public void checkEngCharacter(){
        boolean engChk = true;
        int matchCount = 0;

        System.out.print("4-1. 문자열 입력 :");
        String inputStr = sc.nextLine();

        System.out.print("4-2. 문자 입력 :");
        String checkStr = sc.nextLine();

        for (int i = 0; i < inputStr.length(); i++) {
            char ch = inputStr.charAt(i);

            if ((ch < 'A' || ch > 'Z') && (ch < 'a' || ch > 'z')) {
                System.out.println("영문자가 아닌 문자가 포함되어 있습니다.");
                engChk = false;
                break;
            } else {
                if(ch == checkStr.charAt(0)) {
                    matchCount++;
                }
            }
        }
        if(!engChk) return;

        for (int i = 0; i < checkStr.length(); i++) {
            char ch = checkStr.charAt(i);

            if ((ch < 'A' || ch > 'Z') && (ch < 'a' || ch > 'z')) {
                System.out.println("영문자가 아닌 문자가 포함되어 있습니다.");
                engChk = false;
                break;
            }
        }
        if(!engChk) return;

        System.out.println("포함된 갯수 : "+matchCount+"개");
    }
}
