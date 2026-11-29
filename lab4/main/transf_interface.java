package main;
import java.util.List;
import java.util.ArrayList;
public interface transf_interface<T,P>{

    P apply(T value);

    public static <T, P> List<P> transform(List<T> source, transf_interface<T, P> transf_interface) {
        ArrayList<P> transformed = new ArrayList<>();
        for (T element:source){
            transformed.add(transf_interface.apply(element));
        }
        return transformed;
    }
}

