package patterns;
import main.Fractoperations;

public class CachedFraction implements Fractoperations {
    private final Fractoperations original; // cсылка на оригинальный объект
    private Double cachedValue;

    public CachedFraction(Fractoperations original) {
        this.original = original;
    }

    @Override
    public double decimal() {

        if (cachedValue == null) {
            cachedValue = original.decimal(); //если кэш пуст то переводим в десятичную
        }
        return cachedValue;
    }

    @Override
    public void set(int up, int down) {

        original.set(up, down); //если меняем оригинальный обьект - кэш сбрасывается
        cachedValue = null;
    }

    @Override
    public String toString() {

        return original.toString();
    }
}
