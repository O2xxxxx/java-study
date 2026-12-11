package com.zhouyang.day01.inheritance;

public class Teacher extends Person {

    public Teacher(String name, int age) {
        super(name, age);
    }

    public void teach() {
        System.out.println(getName() + "正在教授Java。");
    }

    @Override
    public void introduce() {
        System.out.println("我是一名老师，我叫" + getName()
                + "，今年" + getAge() + "岁。");
    }
}
