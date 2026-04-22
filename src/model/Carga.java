package model;
import java.time.LocalDate;
public class Cliente{
    private int numeroApartam;
    private Apartamento tipoAparta;
    private double valor;

    public Cliente(int numeroApartam, Apartamento tipoAparta, double valor){
        this.numeroApartam=numeroApartam;
        this.tipoAparta=tipoAparta;
        this.valor=valor;

    }
    public void setNumAparta(String newNumAparta){
        numeroApartam= newNumAparta;
    }
    public void setTipoAparta(String newTipoAparta){
        tipoAparta=newTipoAparta;
    }
    public void setValor(String newValor){
        valor=newValor;
    }
    public String getNumAparta(){
        return numeroAparta;
    }
    public String getTipoAparta(){
        return tipoAparta;
    }
    public String getValor(){
        return valor;
    }

    @Override
    public String toString(){
    return "Nombre: " + getNumAparta +
           "\nApartamento: " + getTipoAparta +
           "\nDireccion: " + getValor;
    }
}