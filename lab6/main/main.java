package main;
import annotations.*;
import classes.*;

import java.lang.reflect.*;

public class main {
    public static void main(String[] args) throws Exception {
        System.out.println("ЗАДАНИЕ 1----------------");

        Cat cat = new Cat("excat","14.05.2008",7);
        Class<?> catClass = cat.getClass();

        Method[] catMethods = catClass.getDeclaredMethods();

        for (Method method : catMethods) {
            method.setAccessible(true);
            if (method.isAnnotationPresent(Invoke.class)) {
                method.invoke(cat);
            }
        }

        System.out.println("ЗАДАНИЕ 2----------------");

        //catclass из первого задания используется отсюда по 5 включительно

        Default defname = catClass.getAnnotation(Default.class);
        if (defname != null) {
            System.out.println(defname.value());
        }

        System.out.println("ЗАДАНИЕ 3----------------");
        cat.strok();

        System.out.println("ЗАДАНИЕ 4----------------");
        Validate valAnnotation = catClass.getAnnotation(Validate.class);
        Class[] a = valAnnotation.value();
        for (Class<?> klos:a){
            System.out.println(klos);
        }

        System.out.println("ЗАДАНИЕ 5----------------");
        Two twoAnnotation = catClass.getAnnotation(Two.class);
        System.out.println(twoAnnotation.first());
        System.out.println(twoAnnotation.second());

        System.out.println("ЗАДАНИЕ 6----------------");
        Simplestcalc calc = new Simplestcalc();
        Class<?> calcClass = calc.getClass();
        Cache cacheAnnotation = calcClass.getAnnotation(Cache.class);

        String[] cacheareas=cacheAnnotation.value();
        if (cacheareas.length==0){
            System.out.println("Кэшируемых областей нет");
        }
        for (String cachearea:cacheareas){
            System.out.println(cachearea);
        }
}
}
