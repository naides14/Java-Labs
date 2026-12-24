package ru.java.classes;
import ru.java.annotations.Cache;

@Cache({"addition","subtraction"})
public class Simplestcalc {

    public double add(double a,double b){
        return a+b;
    }
    public double subt(double a,double b){
        return a-b;
    }

}
