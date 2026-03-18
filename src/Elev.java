public class Elev extends SkolPersoner{

    private String program;
    private int årskurs;

    public Elev(String namn, String program, int årskurs){
        super(namn);
        this.program = program;
        this.årskurs = årskurs;
    }

    @Override
    public String toString(){
        return "Elev - " + super.toString() + program + "år" + årskurs;
    }
}
