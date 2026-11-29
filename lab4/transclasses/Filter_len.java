package transclasses;
import main.filter_interface;
public class Filter_len implements filter_interface<String>{
    @Override
    public boolean test(String word) {
    if (word.length()>3){
        return true;
    }
    return false;
    }
}
