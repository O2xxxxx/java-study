package com.zhouyang.day01.exercise;

public class Cat extends Animal{

    public Cat (String name, int age) {
        super(name, age);
    }

    @Override
    public void speak(){
        System.out.println( getName() + "喵喵叫");
    }

}
