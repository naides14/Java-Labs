package main;
import java.util.ArrayList;
import java.util.List;

public interface filter_interface<T> {

    boolean test(T value);

    public static <T> List<T> filterValues(List<T> source, filter_interface<T> condition) {
        ArrayList<T> filtered = new ArrayList<>();
        for (T element:source){
            if (condition.test(element)){
                filtered.add(element);
            }
        }
        return filtered;
    }
}

