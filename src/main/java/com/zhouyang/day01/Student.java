package com.zhouyang.day01;

public class Student {
    private String name;
    private int age;

    //构造方法
    public Student(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age>= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法！");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void study() {
        System.out.println(name + "正在学习Java");
    }
    void introduce() {
        System.out.println("我的名字是" + name + "，我今年" + age +"岁了。");
    }
}
