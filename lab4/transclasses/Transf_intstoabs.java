package transclasses;

import main.transf_interface;

public class Transf_intstoabs implements transf_interface<Integer,Integer> {
    @Override
    public Integer apply(Integer value) {
        return Math.abs(value);
    }
}
