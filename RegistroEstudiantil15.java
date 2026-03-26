
package registroestudiantil.pkg15;

import java.util.ArrayList;
import java.util.Scanner;
public class RegistroEstudiantil15 {

    public static void main(String[] args) {
        
        ArrayList<String> Estudiantes = new ArrayList<>();
        
         Scanner scanner = new Scanner(System.in);
         
          System.out.println("-Registro de Estudiantes -");
          System.out.println("Ingresa los nombres de los estudiantes. Escribe 'fin' para terminar.");
 
        while (true){
          System.out.println("Ingrese el nombre del estudiante");
       String nombre = scanner.nextLine();
 
     if (nombre.equalsIgnoreCase("Fin")){
     break;
 }
       Estudiantes.add(nombre);

        System.out.println("Estudiante '" + nombre + "' agregado.");
 }
      scanner.close();
 
      System.out.println("\n-Lista de Estudiantes registrados-");
      if (Estudiantes.isEmpty())
      {System.out.println("No se registraron Estudiantes.");
 }    else{for(int i = 0; i< Estudiantes.size();i++)
 {     System.out.println((i + 1)+ "." + Estudiantes.get(i));
    
    }
      }
        }
          }
      
