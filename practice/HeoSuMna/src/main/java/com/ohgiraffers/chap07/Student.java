package com.ohgiraffers.chap07;

public class Student {
    String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
        System.out.printf("이름: %s, 점수: %d\n",name ,score);
    }
}
