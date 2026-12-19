package classes;

public class Line {
    public Point start;
    public Point end;
    public Line(Point startpoint, Point endpoint){
        this.start=startpoint;
        this.end=endpoint;
    }

    public String toString(){
        return "Линия от "+start+" до "+end;
    }

}
