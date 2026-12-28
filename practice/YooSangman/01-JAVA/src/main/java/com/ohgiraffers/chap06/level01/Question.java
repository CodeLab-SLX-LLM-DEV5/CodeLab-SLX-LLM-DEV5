package com.ohgiraffers.chap06.level01;

public class Question {

    public static void main(String[] args) {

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
        Person person = new Person();
        person.setName("홍길동");
        person.setAge(20);

        System.out.println("이름 : " + person.getName());
        System.out.println("나이 : " + person.getAge());
    }
}
