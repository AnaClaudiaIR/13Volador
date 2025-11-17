public class Avion implements Volador {
    @Override
    public void volar() {
        System.out.println("El avión vuela con sus alas de aluminio");
    }

    @Override
    public void aterrizar(){
        System.out.println("El avión aterriza con las ruedas.");
    }
}
