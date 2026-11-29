package transclasses;

import main.filter_interface;

public class Filter_positives implements filter_interface<Integer> {
    @Override
    public boolean test(Integer num) {
        if (num>0){
            return true;
        }
        return false;
    }
}
