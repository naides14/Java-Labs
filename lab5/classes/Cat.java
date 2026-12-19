package classes;
import main.Meowing;

public class Cat implements Meowing {
    public String name;
    public Cat(String name){
        this.name=name;
    }
    public String toString(){
        return "кот: "+name;
    }
    @Override
    public void meow(){
        System.out.println(this.name+": Мяу");
    }
}
