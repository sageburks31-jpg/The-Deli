package com.pluralsight.model;

public class Sauce extends Filling{

    private boolean isOnSide = false;

    public Sauce(){
        super("",0);
    }
    public Sauce(String name, int count) {
        super(name, count);
    }

    public boolean isOnSide() {return isOnSide;}

    public void setOnSide(boolean onSide) {isOnSide = onSide;}
}
