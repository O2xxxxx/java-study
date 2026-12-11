package com.zhouyang.day01.exercise;

public class Dog extends Animal{

    public Dog (String name, int age) {
        super(name, age);
    }

    @Override
    public void speak(){
        System.out.println( getName() + "汪汪叫");
    }
}
