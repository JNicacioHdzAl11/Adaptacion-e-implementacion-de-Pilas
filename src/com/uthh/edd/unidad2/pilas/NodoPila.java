/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author Lenovo_PC
 */
public class NodoPila {
    
    private int dato;
    private NodoPila siguiente;
    
    /**
     * Constructor que inicializa el nodo con un dato y sin siguiente nodo.
     *
     * @param dato Valor entero que almacenará el nodo.
     */
    public NodoPila(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    /**
     * Constructor que inicializa el nodo con un dato y una referencia al siguiente.
     *
     * @param x Valor entero que almacenará el nodo.
     * @param sig Referencia al siguiente nodo en la pila.
     */
    public NodoPila(int x, NodoPila sig){
        dato= x;
        siguiente=sig;
    }

    /**
     * Obtiene el dato almacenado en el nodo.
     *
     * @return Valor entero del nodo.
     */
    public int getDato() {
        return dato;
    }

     /**
     * Modifica el dato almacenado en el nodo.
     *
     * @param dato Nuevo valor que se desea guardar.
     */
    public void setDato(int dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo.
     *
     * @return Siguiente nodo de la pila.
     */
    public NodoPila getSiguiente() {
        return siguiente;
    }

    /**
     * Modifica la referencia al siguiente nodo.
     *
     * @param siguiente Nodo que se establecerá como siguiente.
     */
    public void setSiguiente(NodoPila siguiente) {
        this.siguiente = siguiente;
    }
    
   
            
     
    
}
