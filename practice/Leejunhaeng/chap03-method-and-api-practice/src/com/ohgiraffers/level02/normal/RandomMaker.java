package com.ohgiraffers.level02.normal;

public class RandomMaker {
    public int generate(){
        return (int)(Math.random() * 100 + 1);
    }
    public int generateInRange(int min, int max){
        return (int)(Math.random() * max + min);
    }
}
