package classes;
import java.util.Arrays;


public class Polyline {
    public Point[] p_arr;

    public Polyline(Point[] p_arr){
        this.p_arr=p_arr;
    }

    public String toString(){
        return "Линия "+Arrays.toString(p_arr);
    }
}