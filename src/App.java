public class App {
    public static void main(String[] args) {
        try {
            // 1. Skapa en Rektor
            Rektor rektor = new Rektor("Anders Andersson", "A-101");

            // 2. Skapa en Skola
            Skola minSkola = new Skola("Teknikgymnasiet", "Skolvägen 1", rektor);

            // 3. Skapa en klass och lägg till elever
            SkolKlass t21b = new SkolKlass("T21B", "Mån-Fre 08:00-16:00");
            t21b.läggTillKurs(new Elev("Kalle", "Teknik", 2));
            t21b.läggTillKurs(new Elev("Lisa", "Teknik", 2));

            // 4. Skapa en lärare och kurser
            Larare lärare1 = new Larare("Britta");
            lärare1.läggTillKurs("Programmering 1");
            lärare1.läggTillKurs("Matte 3c");

            // 5. Lägg till klassen i skolan
            minSkola.läggTillKlass(t21b);

            // 6. Skriv ut allt
            IO.println(minSkola.toString());
            IO.println("Ansvarig lärare: " + lärare1.toString());

        } catch (IllegalArgumentException e) {
            IO.println("Systemfel: " + e.getMessage());
        }
    }
}
