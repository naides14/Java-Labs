package ru.java.classes;

import ru.java.annotations.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Default(Cat.class)
@ToString
@Validate({String.class,Integer.class})
@Two(first="test",second=14)
public class Cat {

    public String name;
    @ToString(value="NO")
    public String birthday;
    public int age;

    public Cat(String name, String birthday, int age){
        this.name=name;
        this.birthday = birthday;
        this.age=age;
    }

    public List<Object> strok(){
        Field[] fields = this.getClass().getDeclaredFields();

        List<Object> fieldvalues = new ArrayList<>();

        for(Field field:fields){
            ToString annotation = field.getAnnotation(ToString.class); //tostring не написан явно над name поэтому аннотация там = null
            if ( annotation == null || annotation.value()=="YES") { // обязательно проверяем на null, null у нас как YES

                try {
                    fieldvalues.add(field.get(this));
                }
                catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }

            }
        }
        return fieldvalues;
    }

    @Invoke
    public void meow(){
        System.out.println(this.name+": Мяу");
    }
}