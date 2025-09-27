/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;

/**
 *
 * @author JOEL REINOSO
 */

import java.util.HashMap;

public class TareaHashMap {

    public static void main(String[] args) {
        //Creacion del HasMap clave:valor 
        HashMap<String, String> informacionPersonal = new HashMap<>();
        informacionPersonal.put("Nombre", "Joel");
        informacionPersonal.put("Edad", "28");
        informacionPersonal.put("Ciudad", "Quito");
        // informacionPersonal.put("telefono", "000000000"); //creacion de clave telefono para ejemplo

        // Actualizacion valor clave Ciudad y creacion de clave Profesion
        informacionPersonal.put("Ciudad", "Ibarra"); 
        informacionPersonal.put("Profesion", "Estudiante"); 

        // verificacion de clave "telefono" con containsKey
        if (!informacionPersonal.containsKey("telefono")) {
            //no es necesario agregar mediante putifAbsent ya que se utiliza el contansKey 
            informacionPersonal.put("telefono", "0123456789"); // Número ficticio
        }

        // Eliminicacion de clave Edad
        informacionPersonal.remove("Edad");

        // Impresion de resultados 
        System.out.println("Contenido final del HashMap:");
        // se utiliza el for y keySet para recorrer todas las claves 
        for (String clave : informacionPersonal.keySet()) {
        // el .get(clave) se utiliza para imprimir los valores de cada clave 
            System.out.println(clave + ": " + informacionPersonal.get(clave));
        }
    }
 
}
