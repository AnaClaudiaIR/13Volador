public class Main {
    public static void main(String[] args) {
        Avion avion = new Avion();
        Ave ave = new Ave();

        ave.volar();
        ave.aterrizar();
        System.out.println("-----------------");
        avion.volar();
        avion.aterrizar();
    }
}