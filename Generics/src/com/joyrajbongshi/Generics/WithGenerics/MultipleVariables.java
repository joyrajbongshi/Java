package com.joyrajbongshi.Generics.WithGenerics;

class MultipleVariablesStudent <I, N, C> {
    I id;
    N name;
    C cgpa;
    MultipleVariablesStudent(I id, N name, C cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }
    void display() {
        System.out.println("ID - " + id + " : Name - " + name + " : CGPA - " + cgpa);
    }
}

public class MultipleVariables {

    public static void main(String[] args) {

        MultipleVariablesStudent<Integer, String, Double> std1 = new MultipleVariablesStudent<>(101, "Joy", 3.34);
        MultipleVariablesStudent<Integer, String, Double> std2 = new MultipleVariablesStudent<>(102, "Kumar", 3.35);
        MultipleVariablesStudent<Integer, String, Double> std3 = new MultipleVariablesStudent<>(103, "Rajbongshi", 3.36);

        std1.display(); std2.display(); std3.display();

    }
}
