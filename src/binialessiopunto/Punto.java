/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binialessiopunto;

/**
 *
 * @author bini.alessio
 */
public class Punto {
    private double x;
    private double y;
    
    public Punto(){
        
    }
    public Punto(float x, float y){
        this.x=x;
        this.y=y;
    }
    public float distanzaOrigine(){
        return (float) Math.sqrt(Math.pow(x, 2)+Math.pow(y, 2));
    }
    public int getX(){
        return(int) this.x;
    }
    public int getY(){
        return(int) this.y;
    }
    public float DistanzaAltroPunto(){
        float d;
        d= (float) Math.sqrt(Math.pow(x, 2)+Math.pow(x, 2));
        return (float) Math.sqrt(Math.pow(y, 2)+Math.pow(y, 2));
    }
}
