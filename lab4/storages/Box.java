package storages;

public class Box<T> {

    private T value;

    public Box(){
        this.value=null;
    }
    public T getValue(){
        return this.value;
    }

    public void setvalue(T val) {

        if (this.value!=null){

            try {
                throw new NullPointerException("В коробке уже есть обьект!");
            }
            catch (NullPointerException e) {
                throw e;
            }
        }
        this.value=val;
    }

    public T take(){
        T takenval=this.value;
        this.value=null;
        return takenval;
    }

    public String isfull(){
        if (this.value!=null){
            return "Коробка полная";
        }
        return "Коробка пустая";
    }

    @Override
    public String toString() {
        return "Значение в коробке: "+this.value.toString();
    }
}
