public class SkolPersoner {

    private String namn;

    public SkolPersoner(String namn){
        setNamn(namn);
    }

    public void setNamn(String namn){
        if (namn == null || namn.isEmpty()) {
            throw new IllegalArgumentException("Namnet får inte vara tomt");
        }
        this.namn = namn;
    }

    public String getNamn(){
        return namn;
    }

    @Override
    public String toString(){
        return "Namn:" + namn;
    }

}
