public class Ave implements Volador{
    @Override
    public void volar() {
        System.out.println("El ave vuela con sus alas de plumas");
    }

    @Override
    public void aterrizar(){
        System.out.println("El ave aterriza con las patas.");
    }
}
