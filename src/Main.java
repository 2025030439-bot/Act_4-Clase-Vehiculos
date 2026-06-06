public class Main {
    public static void main(String[] args){

        Vehiculos v1 = new Auto("Lexus","LC500",500,2);
        Vehiculos v2 = new Moto("Honda", "STORM", 200,1000);

        System.out.println("Costo Base: "+ v1.calcularCosto());
        System.out.println("Costo Base: "+v2.calcularCosto());
    }
}
