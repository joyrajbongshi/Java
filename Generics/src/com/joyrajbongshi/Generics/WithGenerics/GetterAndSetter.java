package com.joyrajbongshi.Generics.WithGenerics;

class BoxGS<T> {

    private T value;
    BoxGS(T value) {
        this.value = value;
    }
    public void setValue(T value) {
        this.value = value;
    }
    public T getValue() {
        return value;
    }

}

public class GetterAndSetter {


    public static void main(String[] args) {

        BoxGS<Integer> obj1 = new BoxGS<>(101);

        System.out.println(obj1.getValue());

        obj1.setValue(501);

        System.out.println(obj1.getValue());

    }
}
