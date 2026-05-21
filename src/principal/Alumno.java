/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Chayo
 */

public class Alumno implements Evalua,Socializa,Coordina  {

 @Override
    public void evalua() {
        System.out.println("El alumno evalua al maestro");
    }

@Override
    public void socializa() {
        System.out.println("El alumno socializa con sus compañeros y maestros");
    }
    
    public void coordina() {
        System.out.println("El alumno coordina");
    }
    
    

    public void mostrarInformacion() {
        System.out.println("El alumno evalua al maestro");
        System.out.println("El alumno socializa con sus compañeros y maestros "  );
        System.out.println("El alumno coordina");
      
    }
    }  
    

