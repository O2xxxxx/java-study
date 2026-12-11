package com.zhouyang.day01.exercise;

public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        setAge(age);git
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age>=0 && age<=30) {
            this.age =age;
        }else {
            System.out.println("年龄不对头！");
        }
    }

    public void speak(){
        System.out.println("我能大叫");
    }

    public void introduce(){
        System.out.println( getName() +"的年龄：" +getAge());
    }
}
