package com.zhouyang.day01.exercise;

public class Main {
    public static void main(String[] args){
        Animal a1 = new Cat("小咪", 2);
        Animal a2 = new Dog("旺财", 3);

        a1.speak();
        a2.speak();

        a1.setAge(-20);
        a1.introduce();

        a1.setAge(55);
        a1.introduce();

        a2.setAge(2);
        a2.introduce();

        a2.setAge(5);
        a2.introduce();

        a1.setName("耄耋");
        a1.introduce();
    }

}
