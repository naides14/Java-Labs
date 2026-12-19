package classes;
import annotations.Default;
import annotations.ToString;
import annotations.Two;
import annotations.Validate;
import annotations.Invoke;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

@Default(Cat.class)
@ToString
@Validate({String.class,int.class})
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

    public void strok(){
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
        System.out.println(fieldvalues.toString());
    }

    @Invoke
    public void meow(){
        System.out.println(this.name+": Мяу");
    }
}