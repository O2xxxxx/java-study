package com.zhouyang.day01.inheritance;

public class Student extends Person {

    public Student(String name, int age) {
        super(name, age);
    }

    public void study() {
        System.out.println(getName() + "正在学习Java");
    }

    @Override
    public void introduce() {
        System.out.println("我是一名学生，我叫" + getName()
                + "，今年" + getAge() + "岁。");
    }
}