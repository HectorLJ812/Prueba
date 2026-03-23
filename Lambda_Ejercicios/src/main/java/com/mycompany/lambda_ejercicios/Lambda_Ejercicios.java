/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lambda_ejercicios;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Lambda_Ejercicios {

    public static void main(String[] args) {
        List <Integer> notas = Arrays.asList(85, 90, 78, 92, 88);
        
        
        
        //Ejercicio #1
        notas.forEach(n -> System.out.println("Nota: "+ n));
        double promedio = notas.stream()

                .mapToDouble( n-> n)
                .average()
                .orElse(0);
                
                
                
               
                System.out.println("Promedio: "+ promedio);
               
                
         //Mayor a 85
        notas.stream()
        .filter(n -> n > 85)
        .forEach(n -> System.out.println("Mayor a 85:"+ n));
  
        
        List<Integer> numeros = Arrays.asList(10, 75, 30, 90, 55, 40, 80);
        
        List<Integer> resultado = numeros.stream()
        .filter(n-> n> 50)
        .map(n-> n * 2)
        .sorted()
        .collect(Collectors.toList());
        
        System.out.println("Numeros mayores a 50: "+ resultado);
                
        
        
        
        
        
        
        
        
        //Ejercicio #2
        //Hacer una lista de alumno con notas, que filtre las notas mayores o iguales a 70
        //luego escribir todos los nombres de los alumnos y devolverlos en una lista nueva.
        List<Alumno> alumnos = Arrays.asList(
          new Alumno ("ana", 85),
          new Alumno ("Carlos", 60),
          new Alumno ("Beatriz", 75),
          new Alumno ("David", 90),
          new Alumno ("Elena", 68));

//solucion
List<String> resultado2 = alumnos.stream()
        .filter(n -> n.getNota()>= 70)
        .map(n-> n.getNombre().toUpperCase())
        .sorted()
        .collect(Collectors.toList());

        System.out.println("Alumnos aprobados: "+ resultado2);

//forEach( n-> System.out.println("Mayor a 50: " + n));



//ejercicio #3
List<Estudiante> estudiantes = List.of(
 new Estudiante("Ana", 85),
 new Estudiante("Luis", 60),
 new Estudiante("Maria", 92),
 new Estudiante("Pedro", 45),
 new Estudiante("Sofia", 78));

        //solucion
        estudiantes.stream()
        .filter(e-> e.getNota()>= 70)
        .sorted((a,b) -> Integer.compare(a.getNota(), b.getNota()))
        .forEach(e-> System.out.println(e.getNombre()+ ": "+ e.getNota()));
        
       

     
//ejercicio #5

record Venta(String producto, int cantidad, double precio){
double total() {return cantidad * precio;}
}
   
        
   List<Venta> ventas = List.of(
   new Venta ("Laptop", 2, 800),
   new Venta ("Mouse", 10, 25.0),
   new Venta ("Teclado", 1, 350.0),
   new Venta("Monitor", 5, 120));
   
   //solucion
   ventas.stream()
    .map(v-> v.producto() +" $"+ v.total())
    .forEach(System.out::println);
   
   
   double sumaT = ventas.stream()
       .filter(n-> n.total()>= 500)
       .mapToDouble(Venta::total)
       .sum();
   
   
   //ejercicio #6
    record Producto(String nombre, double precio, int stock, String categoria) {}
    List<Producto> productos = List.of(
 new Producto("Laptop", 1200.0, 5, "Electronica"),
 new Producto("Mouse", 25.0, 100, "Accesorios"),
 new Producto("Monitor", 350.0, 0, "Electronica"),
 new Producto("Teclado", 45.0, 50, "Accesorios"),
 new Producto("Auriculares", 80.0, 30, "Accesorios"),
 new Producto("Tablet", 600.0, 8, "Electronica"),
 new Producto("Cable USB", 10.0, 200, "Accesorios"),
 new Producto("Impresora", 450.0, 0, "Electronica"));
    
    List<Producto> disponibles = productos.stream()
       .filter(n-> n.stock()>0)
       .filter(p-> p.precio()<500)
       .collect(Collectors.toList());
    
    Map<String, List<Producto>> porCat = disponibles.stream()
            .collect(Collectors.groupingBy(Producto::categoria));
            System.out.println("" + porCat);
            
           
    
    Optional<Producto> masCaro = productos.stream()
            .max(Comparator.comparingDouble(Producto::precio));
    
    masCaro.ifPresent(p-> System.out.println("Mas caro: "+ p.nombre()+ "$ "+ p.precio()));


    }
       
    
    




    
   
   
}



    
  

