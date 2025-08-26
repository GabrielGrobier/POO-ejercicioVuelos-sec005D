/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemavuelo;

/**
 *
 * @author USRVI-LC3
 */
public class CompañiaArea {
    private String idCompañia;
    private String nombre;
    private Vuelo vuelo;

    public CompañiaArea(String idCompañia, String nombre, Vuelo vuelo) {
        this.idCompañia = idCompañia;
        this.nombre = nombre;
        this.vuelo = vuelo;
    }

    public String getIdCompañia() {
        return idCompañia;
    }

    public void setIdCompañia(String idCompañia) {
        this.idCompañia = idCompañia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

   
    
    
}
