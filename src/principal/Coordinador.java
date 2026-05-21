/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Chayo
 */

    public class Coordinador implements Evalua,Socializa,Coordina{
  
    @Override
    public void evalua() {
        System.out.println("El coordinador lleva el control");
    }

@Override
    public void socializa() {
        System.out.println("El coordinador socializa con alumnos y docentes");
        
    }
    
    @Override
    public void coordina() {
        System.out.println("El coordinador lleva el control");
        
    }
    
    

    public void mostrarInformacion() {
        System.out.println("El coordinador lleva el control");
        System.out.println("El coordinador socializa con alumnos y docentes "  );
        System.out.println("El coordinador lleva el control");
      
    }
    }   
    


   
