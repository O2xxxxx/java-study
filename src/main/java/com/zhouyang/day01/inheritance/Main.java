package com.zhouyang.day01.inheritance;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Student("zhouyang", 21);
        Person p2 = new Teacher("张老师", 35);

        p1.introduce();
        p2.introduce();
    }
}