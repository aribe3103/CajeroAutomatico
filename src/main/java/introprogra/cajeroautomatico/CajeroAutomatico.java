/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
*/

package introprogra.cajeroautomatico;
import java.io.*;

/**
*
* @author alexi
*/
public class CajeroAutomatico {
public static BufferedReader teclado = new BufferedReader( new InputStreamReader(System.in));

public static void main(String[] args)
throws IOException
{
System.out.print("Cuántos minutos estuviste estacionado?> ");
int minutos = Integer.parseInt(teclado.readLine());

if(minutos < 31){
System.out.println("Gracias por usar este estacionamiento");
}
if(minutos >= 31 && minutos <= 60){
System.out.println("Pague $20. Gracias por usar este estacionamiento.");
}
if(minutos >= 61 && minutos <= 120){
System.out.println("Pague $40. Gracias por usar este estacionamiento.");
}
if(minutos >= 121){

System.out.println("Pague $80. Gracias por usar este estacionamiento.");
}
}
}