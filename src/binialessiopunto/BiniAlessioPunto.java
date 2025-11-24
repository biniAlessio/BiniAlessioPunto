/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package binialessiopunto;

/**
 *
 * @author bini.alessio
 */
public class BiniAlessioPunto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Punto p0,p1;
        p0=new Punto(3,3);
        p1=new Punto(2,3);
        System.out.println(p0.distanzaOrigine());
        System.out.println(p1.distanzaOrigine());
    }
    
}
