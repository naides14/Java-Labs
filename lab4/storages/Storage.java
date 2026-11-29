package storages;

public class Storage<T> {

    private T value;
    private T altvalue;

    public Storage(T val,T altval){
        this.value=val;
        this.altvalue=altval;
    }

    public T getValue(){
        if (this.value!=null){
            return this.value;
        }
        return this.altvalue;
    }

    @Override
    public String toString() {
        return "Значение в хранилище: "+this.value.toString();
    }
}