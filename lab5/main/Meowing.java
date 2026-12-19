package main;

public interface Meowing {

    void meow();
    static void cathaus(Meowing[] cats){
        for (Meowing cat: cats){
            cat.meow();
        }
    }
}
