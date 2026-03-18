public class Rektor extends SkolPersoner{

    private String kontorsNummer;

    public Rektor(String namn, String kontorsNummer){
        super(namn);
        this.kontorsNummer = kontorsNummer;
    }

    @Override
    public String toString(){
        return "Rektor -" + super.toString() + "Kontor: " + kontorsNummer;
    }
}
