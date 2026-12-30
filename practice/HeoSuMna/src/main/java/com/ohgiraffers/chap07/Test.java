package com.ohgiraffers.chap07;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        /* Q1. 다음 조건에 맞는 클래스를 작성하고, 객체 배열을 생성하여 출력하세요.
         *
         * 복습 포인트:
         * - 객체 배열의 개념을 이해하고 설명할 수 있다.
         * - 객체 배열을 활용하여 여러 객체를 관리할 수 있다.
         *
         * 클래스명: Student
         * 필드: 이름(name, 문자열), 점수(score, 정수)
         *
         * 객체 배열 생성: 크기가 3인 Student 배열을 생성하고,
         * 각각의 객체는 "학생1", 90, "학생2", 80, "학생3", 70의 값을 가짐
         *
         * 출력 예시:
         * 이름: 학생1, 점수: 90
         * 이름: 학생2, 점수: 80
         * 이름: 학생3, 점수: 70
         * */
        Student[] student = new Student[3];
        student[0] = new Student("학생1",90);
        student[1] = new Student("학생2",80);
        student[2] = new Student("학생3",70);

        for (int i = 0; i < student.length; i++) {
            System.out.printf("이름: %s, 점수: %b\n",student[i].getName(),student[i].getScore());
        }

        /* Q2. 다음 조건에 맞는 클래스를 작성하고, 객체 배열을 생성하여 총점을 출력하세요.
         *
         * 복습 포인트:
         * - 객체 배열의 개념을 이해하고 설명할 수 있다.
         * - 객체 배열을 활용하여 여러 객체를 관리할 수 있다.
         *
         * 클래스명: Product
         * 필드: 이름(name, 문자열), 가격(price, 정수)
         *
         * 객체 배열 생성: 크기가 3인 Product 배열을 생성하고,
         * 각각의 객체는 "상품1", 1000, "상품2", 2000, "상품3", 3000의 값을 가짐
         *
         * 총 가격을 계산하여 출력
         *
         * 출력 예시:
         * 총 가격: 6000
         * */
        Product[] products = new Product[3];
        products[0] = new Product("상품1",1000);
        products[1] = new Product("상품2",2000);
        products[2] = new Product("상품3",3000);

        int sumPrice = 0;
        for(Product pd : products){
            sumPrice += pd.getPrice();
        }
        System.out.println("총 가격: " + sumPrice);


        /* Q1. 다음 조건에 맞는 클래스를 작성하고, 객체 배열을 생성하여 평균 급여를 출력하세요.
         *
         * 복습 포인트:
         * - 객체 배열의 개념을 이해하고 설명할 수 있다.
         * - 객체 배열을 활용하여 여러 객체를 관리할 수 있다.
         *
         * 클래스명: Employee
         * 필드: 이름(name, 문자열), 급여(salary, 정수)
         *
         * 객체 배열 생성: 크기가 3인 Employee 배열을 생성하고,
         * 각각의 객체는 "직원1", 3000, "직원2", 4000, "직원3", 5000의 값을 가짐
         *
         * 평균 급여를 계산하여 출력
         *
         * 출력 예시:
         * 평균 급여: 4000
         * */
        Employee[] employee = new Employee[3];
        employee[0] = new Employee("상품1",3000);
        employee[1] = new Employee("상품2",4000);
        employee[2] = new Employee("상품3",5000);
        int sum = 0;
        for(Employee ep : employee){
            sum += ep.salary;
        }

        System.out.printf("평균 급여 : %d\n", sum/employee.length );

        /* Q2. 다음 조건에 맞는 클래스를 작성하고, 객체 배열을 생성하여 가장 높은 기록을 출력하세요.
         *
         * 복습 포인트:
         * - 객체 배열의 개념을 이해하고 설명할 수 있다.
         * - 객체 배열을 활용하여 여러 객체를 관리할 수 있다.
         *
         * 클래스명: Athlete
         * 필드: 이름(name, 문자열), 기록(record, 정수)
         *
         * 객체 배열 생성: 크기가 3인 Athlete 배열을 생성하고,
         * 각각의 객체는 "선수1", 10, "선수2", 20, "선수3", 15의 값을 가짐
         *
         * 가장 높은 기록을 찾아 출력
         *
         * 출력 예시:
         * 최고 기록: 20
         * */

        Athlete[] athlete = new Athlete[3];
        athlete[0] = new Athlete("선수1", 10);
        athlete[1] = new Athlete("선수2", 20);
        athlete[2] = new Athlete("선수3", 30);

        int maxRecord = athlete[0].getRecord();
        for (int i = 0; i < athlete.length; i++) {
            if(athlete[i].getRecord() > maxRecord) maxRecord = athlete[i].getRecord() ;
        }
        System.out.println("최고 기록: " + maxRecord);
    }
}
