package transclasses;
import main.transf_interface;

public class Transf_intliststomax implements transf_interface<int[],Integer> {
    @Override
    public Integer apply(int[] value) {
        int curr = value[0];
        for (int val:value){
            if (val>curr){
                curr=val;
            }
        }
        return curr;
    }
}

