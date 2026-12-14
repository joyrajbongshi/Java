package com.joyrajbongshi.marvel.app;

import com.joyrajbongshi.marvel.heros.IronMan;

public class MarvelMain {

    public static void main(String[] args) {
        IronMan ironMan = new IronMan();
        ironMan.walk();
        ironMan.sleep();
        ironMan.eat("Rice");
        ironMan.usePower();
    }
}
