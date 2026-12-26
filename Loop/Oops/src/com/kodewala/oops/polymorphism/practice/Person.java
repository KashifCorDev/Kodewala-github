package com.kodewala.oops.polymorphism.practice;


class Person {
    void showRole() {
        System.out.println("I am a person with multiple roles");
    }
}

class Student extends Person {
    @Override
    void showRole() {
        System.out.println("I am a Student");
    }
}

class Boyfriend extends Person {
    @Override
    void showRole() {
        System.out.println("I want to be a bf");
    }
}

