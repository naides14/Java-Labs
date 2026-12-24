package ru.java.classes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class CatTest {
    Cat cat = new Cat("name","birthday",1);
    //private Cat cat
    //@foreach
    @Test
    void outputOnlyFieldsThatHaveYesInToStringAnnotation(){
        //here a new class экземпляр
        List<Object> fieldvalues =List.of("name",1);
        assertEquals(fieldvalues,cat.strok());
    }

    @Test
    void dontOutputFieldsWithNoInToString(){
        List<Object> allfieldvalues =List.of("name","birthday",1);
        assertNotEquals(allfieldvalues,cat.strok());
    }

}