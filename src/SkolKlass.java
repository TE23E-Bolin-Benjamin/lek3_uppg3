import java.util.ArrayList;

public class SkolKlass {
    private String klassNamn;
    private String schema;
    private ArrayList<Elev> elever = new ArrayList<>();

    public SkolKlass(String klassNamn, String schema){
        this.klassNamn = klassNamn;
        this.schema = schema;
    }

    public void läggTillKurs(Elev elev){
        elever.add(elev);
    }

    @Override
    public String toString(){
        String info = "Klass:" + klassNamn + "Schema " + schema + "\nElever\n";
        for(Elev e : elever){
            info += "-" + e.toString() + "\n";
        }

        return info;
    }
}
