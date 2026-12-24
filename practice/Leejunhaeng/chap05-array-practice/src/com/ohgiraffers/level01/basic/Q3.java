package com.ohgiraffers.level01.basic;

public class Q3 {
    int[] nums = {10, 20, 30, 40, 50};
    int[] empty = new int[3];
    String[] names = new String[3];

    public void printArray() {
        System.out.print("nums : ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.print("\nempty(int) : ");
        for (int num : empty) {
            System.out.print(num + " ");
        }
        System.out.print("\nnames(String) : ");
        for (String name : names) {
            System.out.print(name + " ");
        }
    }


}
