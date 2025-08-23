/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2308;
import java.util.Scanner;
/**
 *
 * @author Paul Granados
 */
public class Ejercicio2308 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Funcion
        int op;
        String pregunta;
        do{
        Scanner lector=new Scanner(System.in);
        System.out.println("+++++++++++++++CALculadora+++++++");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Potencia");
        System.out.println("6. Salir");
          op=lector.nextInt();
       switch (op){
                case 1:{
                    Suma();
               break;
           }
                case 2:{
                    Resta();
               break;
           }
                case 3:{
                    Multiplicacion ();
               break;
           }
                case 4:{
                    Division();
               break;
           }
                case 5:{
                    Potencia ();
               break;
                }
               
                case 6:{
                System.out.println("Bye");
               break;
                }
                default:{
                System.out.println("La opcion no existe");
                break;
                }
              }    
               System.out.println("desea continuar?");
               pregunta=lector.next().toUpperCase();
               }while(pregunta.equals("SI"));
              
                
    }
  public static void Suma(){
  int num1, num2, Suma;
  Scanner lector=new Scanner (System.in);
  System.out.println("Ingrese numero 1");
  num1=lector.nextInt();
    System.out.println("Ingrese numero 2");
  num2=lector.nextInt();
  Suma=num1+num2;
    System.out.println("La suma es"+Suma);
  }
    
      public static void Resta(){
  int num1, num2, Resta;
  Scanner lector=new Scanner (System.in);
  System.out.println("Ingrese numero 1");
  num1=lector.nextInt();
    System.out.println("Ingrese numero 2");
  num2=lector.nextInt();
Resta=num1-num2;
    System.out.println("La resta es"+Resta);
}
    
      public static void Multiplicacion(){
  int num1, num2, Multiplicacion;
  Scanner lector=new Scanner (System.in);
  System.out.println("Ingrese numero 1");
  num1=lector.nextInt();
    System.out.println("Ingrese numero 2");
  num2=lector.nextInt();
Multiplicacion=num1-num2;
    System.out.println("La Multiplicaciones"+Multiplicacion);    
      }
         public static void Division(){
  int num1, num2, Division;
  Scanner lector=new Scanner (System.in);
  System.out.println("Ingrese numero 1");
  num1=lector.nextInt();
    System.out.println("Ingrese numero 2");
  num2=lector.nextInt();
Division=num1/num2;
    System.out.println("La Divicion es"+Division);  
         }
       public static void Potencia(){
  int num1, num2, Potencia;
  Scanner lector=new Scanner (System.in);
  System.out.println("Ingrese la base");
  num1=lector.nextInt();
    System.out.println("Ingrese el exponente");
  num2=lector.nextInt();
 Potencia=(int) Math.pow(num1, num2);
    System.out.println("La Multiplicaciones"+Potencia); 
    
       }
    
  }

          
       
        
    
