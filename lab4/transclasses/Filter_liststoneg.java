package transclasses;
import main.filter_interface;

public class Filter_liststoneg implements filter_interface<int[]> {
    @Override
    public boolean test(int[] value) {
        for (int val : value) {
            if (val>0){
                return false;
            }
        }
        return true;
    }
}