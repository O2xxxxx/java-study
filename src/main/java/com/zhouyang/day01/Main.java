package com.zhouyang.day01;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("zhouyang", 21);
        Student s2 = new Student("jiangfeng", 22);

        s1.setAge(-100);
        System.out.println(s1.getAge());

        s1.setAge(18);
        s1.setName("Jay");

        s1.introduce();
    }
}
