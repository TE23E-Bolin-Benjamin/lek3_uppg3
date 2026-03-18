import java.util.ArrayList;

public class Larare extends SkolPersoner{

    private ArrayList<String> kurser = new ArrayList<>();

    public Larare(String namn){
        super(namn);
    }

    public void läggTillKurs(String kursNamn){
        kurser.add(kursNamn);
    }

    @Override
    public String toString(){
        return "Lärare -" + super.toString() + "Undervisar i:" + kurser;
    }
}
