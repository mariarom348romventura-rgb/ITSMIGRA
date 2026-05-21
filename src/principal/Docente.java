/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Chayo
 */
public class Docente  implements Evalua,Socializa,Coordina{
    
@Override
    public void evalua() {
        System.out.println("El docente evalua al estudiante");
    }

@Override
    public void socializa() {
        System.out.println("El docente socializa con alumnos y docentes ");
        
    }
     public void coordina() {
        System.out.println("El docente coordina actividades ");
        
    }
    

    public void mostrarInformacion() {
        System.out.println("El docente evalua al estudiante");
        System.out.println("El docente socializa con alumnos y docentes " );
        System.out.println("El docente coordina actividades ");
      
    }
    }   
    
    

