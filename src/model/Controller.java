package model;
import java.util.ArrayList;
public class Controller{

public static int CANTIDAD_APARTAMENTOS= 50;
private String <Carta> Apartamentos;

private int contador=0;
    public Controller(){
        Apartamentos = new Arraylist<Apartamento>(CANTIDAD_APARTAMENTOS);
    }
public void registroAparta(String nombreAparta, int numeroApartamento, String direccion){
    Cliente edificio= new Cliente(nombreAparta, numeroApartamento, direccion);
    Apartamentos[contador];
    contador++;
}
}