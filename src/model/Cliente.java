package model;
import java.time.LocalDate;
public class Cliente{
    private String nombreEdificio;
    private int numeroAparta;
    private String direccion;

    public Cliente(String nombreEdificio, int numeroAparta, String direccion){
        this.nombreEdificio=nombreEdificio;
        this.numeroAparta=numeroAparta;
        this.direccion=direccion;

    }
    public void setNombre(String newNombre){
        nombreEdificio = newNombre;
    }
    public void setNum(String newNum){
        numeroAparta=newNum;
    }
    public void setDireccion(String newDireccion){
        direccion=newTDireccion;
    }
    public String getNombre(){
        return nombreEdificio;
    }
    public String getNum(){
        return numeroAparta;
    }
    public String getDireccion(){
        return direccion;
    }

    @Override
    public String toString(){
    return "Nombre: " + getNombre +
           "\nApartamento: " + getNum +
           "\nDireccion: " + getDireccion ;
    }
}