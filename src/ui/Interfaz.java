package ui;
import java.util.Scanner;
import model.*;
public class Interfaz{
    public static Scanner i;
    public static void main(String[] args){
        i=new Scanner(System.in);
        int opcion;
        do{
            System.out.println("Digite una opcion: \n 1.registrar pokemon \n 2.consultar pokemon \n 3. Actualizar carta \n 4. Eliminar carta \n 0.Salir del sistema");
            opcion = i.nextInt();
            i.nextLine();
            switch(opcion){
                case 1:
                    registrarCarta();
                    break;
                case 2:
                    consultarCarta();
                    break;
                case 3:
                    actualizarCarta();
                    break;
                case 4: 
                    eliminarCarta();
                    break;
                default: 
                    System.out.println("Opcion invalida");
            }
        }while(opcion != 0);
    }
     Public static void registrar(){
        System.out.println("Digite el nombre del apartamento");
        String nombreAparta=i.nextLine();
        System.out.println("Digite el numero del apartamento");
        int numeroApartamento=i.nextInt();
        i.nextLine();
        System.out.println("Digite la direccion");
        String direccion=i.nextline();

     }
}