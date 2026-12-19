package classes;
import main.Fractoperations;

public class Fraction implements Fractoperations {
    public int up;
    public int down;
    public Fraction(int up,int down){
        this.up = up;
        this.down = down;
        standardize();

    }
    private void standardize(){
        if (down<0 && up>0) {
            this.down = -down;
            this.up = -up;
        }
        else {
            this.down = down;
            this.up = up;
        }
    }

    @Override
    public String toString(){
        return this.up+"/"+this.down;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction other = (Fraction) obj;
        if (this.up == other.up && this.down == other.down) {
            return true;
        } else
            return false;
    }

    @Override
    public double decimal() {
        return (double) this.up / this.down;
    }

    @Override
    public void set(int up, int down) {
        this.up = up;
        this.down = down;
        standardize();
    }
}

