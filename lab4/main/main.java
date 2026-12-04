import main.filter_interface;
import main.transf_interface;
import storages.*;
import java.util.ArrayList;
import java.util.List;


public static void main(String[] args){
    System.out.println("ЗАДАНИЕ 1-----------------------");

    Box box1 = new Box();
    box1.setvalue(3);
    System.out.println(box1);
    box1.take();
    box1.setvalue("chen");
    System.out.println(box1);
    System.out.println(box1.isfull());

    System.out.println("ЗАДАНИЕ 2-----------------------");

    Storage store1=new Storage(null,0);
    System.out.println(store1.getValue());
    Storage store2 =new Storage(99,-1);
    System.out.println(store2.getValue());
    Storage store3=new Storage(null,"default");
    System.out.println(store3.getValue());
    Storage store4=new Storage("hello","hello world");
    System.out.println(store4.getValue());

    System.out.println("ЗАДАНИЕ 3-----------------------");

    Box box2 = new Box();
    box2.setvalue(5);
    Box box3 = new Box();
    box3.setvalue(14.5);
    Box box4 = new Box();
    box4.setvalue(-2008);

    List<Box>boxes=new ArrayList<>();
    boxes.add(box2);
    boxes.add(box3);
    boxes.add(box4);

    System.out.println(maxbox(boxes));

    System.out.println("ЗАДАНИЕ 4------------------------");

    String[] stringsarr = {"qwerty","asdfg","zx"};
    Integer[] numbersarr = {1,-3,7};
    List<int[]> intarr_arr = List.of(new int[]{1,2}, new int[]{1,3},new int[]{-7,3},new int[]{-5,-14});

    List<String> stringList = Arrays.asList(stringsarr);
    List<Integer> lengths = transf_interface.transform(stringList, s -> s.length());

    List<Integer> numberList = Arrays.asList(numbersarr);
    List<Integer> positives = transf_interface.transform(numberList, n -> Math.abs(n));

    List<Integer> maxvals = transf_interface.transform(intarr_arr, arr -> {
        int curr = arr[0];
        for (int val : arr) {
            if (val > curr) {
                curr = val;
            }
        }
        return curr;
    });

    System.out.println(lengths);
    System.out.println(positives);
    System.out.println(maxvals);

    System.out.println("ЗАДАНИЕ 5------------------------");

    List<String> filtstrings = filter_interface.filter(stringList, s->s.length()>3);

    List<Integer> filtpositives = filter_interface.filter(numberList, n->n>0);

    List<int[]> filtnegarr = filter_interface.filter(intarr_arr, arr -> {
        for (int val : arr) {
            if (val>0){
                return false;
            }
        }
        return true;
    });

    System.out.println(filtstrings);
    System.out.println(filtpositives);
    System.out.println(Arrays.deepToString(filtnegarr.toArray()));
}

public static double maxbox(List<Box> boxes) { // List<? extends Box<? extends Number>> boxes --- но dousashikata wakaran
    Object maxval = boxes.getFirst().getValue();
    Number max = (Number) maxval;

    for (Box<? extends Number> box : boxes) {
        Object val = box.getValue();

        if (val instanceof String){
            throw new IllegalArgumentException("Одна из коробок содержит не число");
        }

        Number num = (Number) val;

        if (num.doubleValue() > max.doubleValue()) {
            max = num.doubleValue();
        }
    }
    return max.doubleValue();
}


