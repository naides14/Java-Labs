package patterns;
import main.Meowing;

public class Decorcat implements Meowing {
    private final Meowing original;
    private int count;

    public Decorcat(Meowing original){
        this.original = original;
    }
    @Override
    public void meow() {
        original.meow();
        count++;
    }

    @Override
    public String toString() {
        return original.toString();
    }

    public int getCount(){
        return count;
    }
}
