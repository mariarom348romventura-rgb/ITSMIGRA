/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principal;

/**
 *
 * @author Chayo
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        Alumno alumno= new Alumno();
        Coordinador coordinador = new Coordinador();
        Docente docente= new Docente ();

        System.out.println(" Alumno ");
        alumno.evalua();
        alumno.socializa();
        alumno.coordina();
        alumno.mostrarInformacion();

        System.out.println();

        System.out.println("Docente ");
        docente.evalua();
        docente.socializa();
        docente.coordina();
        docente.mostrarInformacion();

        System.out.println();

        System.out.println("Coordinador");
        coordinador.evalua();
        coordinador.socializa();
        coordinador.coordina();
        coordinador.mostrarInformacion();
    }
}
   
    
