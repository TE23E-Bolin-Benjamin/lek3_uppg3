import java.util.ArrayList;

public class Skola {

    private String namn;
    private String adress;
    private Rektor rektor;
    private ArrayList<SkolKlass> klasser = new ArrayList<>();

    public Skola(String namn, String adress, Rektor rektor){
        this.namn = namn;
        this.adress = adress;
        this.rektor = rektor;
    }

    public void läggTillKlass(SkolKlass sk){
        klasser.add(sk);
    }

    @Override
    public String toString(){
        String info = "SKOLA:" + namn + "Adress " + adress + rektor.toString();
        info += "------------------";
        for(SkolKlass sk : klasser){
            info += "-" + sk.toString() + "\n";
        }
        return info;
    }
}
