package transclasses;

import main.transf_interface;

public class Transf_strtolens implements transf_interface<String,Integer> {
    @Override
    public Integer apply(String value) {
        return value.length();
    }
}
