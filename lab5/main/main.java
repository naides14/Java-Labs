import classes.*;
import main.Fractoperations;
import main.Meowing;
import patterns.CachedFraction;
import patterns.Decorcat;


public static void main(String[] args){
    System.out.println("ЗАДАНИЕ 1-----------------------");
    Fractoperations a = new CachedFraction(new Fraction(5,10));

    System.out.println(a.decimal());
    System.out.println(a.decimal()); //второй раз из кэша?
    a.set(3,-7);
    System.out.println(a.decimal());
    System.out.println("ЗАДАНИЕ 2-----------------------");
    Cat cat1 = new Cat("chen");
    Cat cat2 = new Cat("orin");

    Decorcat countcat1 = new Decorcat(cat1);
    Decorcat countcat2 = new Decorcat(cat2);

    Meowing[] catg = {countcat1,countcat2, countcat1};

    Meowing.cathaus(catg);

    System.out.println(countcat1.getCount());
    System.out.println(countcat2.getCount());

    System.out.println("ЗАДАНИЕ 3-----------------------");
    List<Integer> somelist = new ArrayList<>();
    for (int i=0;i<5;i++){;
    somelist.add(1);
    }
    somelist.add(14);
    somelist.add(1);
    for (int i=0;i<5;i++){;
        somelist.add(4);
    }
    somelist.add(14);
    System.out.println(somelist);

    Set<Integer> unique = new LinkedHashSet<>(somelist);
    somelist = new ArrayList<>(unique);

    System.out.println(somelist);

    System.out.println("ЗАДАНИЕ 5-----------------------");

    Set<Character> text = new HashSet<>();
    Path path = Path.of("src/textru.txt");

    try (BufferedReader reader = Files.newBufferedReader(path)) {

        String line;
        int wordid = 1;

        while ((line = reader.readLine()) != null) {

            System.out.println(line);
            String[] brokenline = line.replaceAll("[,;!?.;()]","").split(" ");
            for (String word:brokenline){
                if (wordid%2==0){
                    for (Character ltr:word.toCharArray()){
                        text.add(ltr);
                    }
                }
                wordid++;
            }
        }
        System.out.println(text);

    } catch (IOException e) {
        System.out.println("Не удалось прочитать файл");
    }

    System.out.println("ЗАДАНИЕ 6-----------------------");
    Queue<String> queue = new ArrayDeque<>(); // слева интерфейс, он может быть и deque, и arraydeque

    queue.offer("Z"); //peek выведет это. выйдет первым при poll
    queue.offer("U");
    queue.offer("N");

    Deque<String> stack = new ArrayDeque<>(); //не стек строго а двусторонняя очередь?
    while (!queue.isEmpty()) {
        stack.push(queue.poll());
    }
    while (!stack.isEmpty()){
        System.out.println(stack.pop());
    }

    System.out.println("ЗАДАНИЕ 7-----------------------");
    List<Point> pointarr = Arrays.asList(new Point(1,1),new Point(1,1),new Point(2,3),new Point(5,-14), new Point(0,1),new Point(0,1));

    Polyline lom = new Polyline ( pointarr.stream().filter(x->x.x!=x.y).distinct().map(x->new Point(x.x,Math.abs(x.y))).sorted(Comparator.comparingInt(x->x.x)).toArray(Point[]::new) );
    // убрали в filter все точки вида (1,1), в map лямбда-функцией все точки заменили на вида (x, abs(y)), отсортировали по x
    // И ГЛАВНОЕ выходные точки поместили в новый массив точек, И ПОТОМ весь этот получившийся новый массив передали аргументом в ломаную линию
    System.out.println(lom);

}





