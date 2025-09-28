/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap.java2;
import java.util.HashMap;
/**
 *
 * @author Jairo Mamallacta
 */
public class TareaHashMapJava2 {

    public static void main(String[] args) {
         HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("Nombre", "Jairo Mamallacta");
        informacionPersonal.put("Edad", 30);
        informacionPersonal.put("Ciudad", "Puyo");
        
        informacionPersonal.put("Ciudad", "Arajuno");
        informacionPersonal.put("Profesion", "Ingeniero en programacion");
        if (!informacionPersonal.containsKey("Telefono")) {
            informacionPersonal.putIfAbsent("Telefono", "0991842412");
        }
        
        informacionPersonal.remove("Edad");
        System.out.println("Datos personales");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + ": " + informacionPersonal.get(clave));
        }
    }
}  

