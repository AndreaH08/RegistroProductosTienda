/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroproductostienda;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class RegistroProductosTienda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear colecciones
        HashMap <String, Double> productos = new HashMap<>();
        
        //Diccionario: nombre de productos -> precio
        ArrayList <String> listaDeProductos = new ArrayList<>();
        
        //Lista: Orden registro de productos 
        HashSet <String> codigosUnicos = new HashSet<>();
        
        //Conjuntos: evitar repetir códigos 
        Scanner sc = new Scanner(System.in);
        
        //Ingresar datos 
        System.out.println("=== Registro de productos de la tienda ===");
        String continuar = "";
        
        do {
            
            System.out.print("Ingrese código único del producto: ");
            String codigo = sc.nextLine();
            
            if 
                (codigosUnicos.contains(codigo)) {
                System.out.println("Error: el código del producto ya existe.\n");
                continue;
            }
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = sc.nextLine();
            System.out.print("Ingrese el precio del producto: ");
            
            double precio = sc.nextDouble();
            sc.nextLine();
            
            //Guardar en coleccion 
            productos.put(nombre, precio);
            listaDeProductos.add(nombre);
            codigosUnicos.add(codigo);
            
            System.out.print("Producto exitosamente registrado!\n");
            System.out.print("¿Desea agregar otro producto? (si/no): ");
            continuar = sc.nextLine(); 
        } while
        (continuar.equalsIgnoreCase("Si")); 
        
        //Mostrar informacion almacenada
        System.out.println("\n=== Lista de los productos registrados ===");
        
        for (int i = 0; i < listaDeProductos.size(); i++){
            String nombre = listaDeProductos.get(i);
            double precio = productos.get(nombre);
            System.out.println((i + 1) + ". producto: " + nombre + " | Precio: $" + precio);      
        } 
        //Buscar producto
        System.out.print("\nIngrese nombre del productos a buscar: ");
        String nombreBuscar = sc.nextLine();
        if 
                (productos.containsKey(nombreBuscar)) { 
                    System.out.println("Producto encontrado -> Nombre: " + nombreBuscar + "| Precio: $" + productos.get (nombreBuscar));
                    
                } else {
            System.out.println("Producto no registrado en la tienda. ");
        }           
        //Eliminar producto
        System.out.print("\n¿Desea eliminar un producto? (si/no): ");
        String eliminarOpción = sc.nextLine();
                if
              (eliminarOpción.equalsIgnoreCase("si")) {
               System.out.print("Ingrese nombre del producto a eliminar: ");
               String nombreEliminar = sc.nextLine();
                if
               (productos.containsKey(nombreEliminar)) {
                productos.remove(nombreEliminar);
                listaDeProductos.remove(nombreEliminar);
                
        //Para eliminar el código, se requiere almacenarlo en un diccionario adicional
        System.out.println("Productos correctamente eliminado. ");
        
       } else {
          System.out.println("Producto en el registro no existe. ");
          
          }     
      }
                
        //Mostrar lista actualizada
        System.out.println("\n=== Lista de productos actualizada ===");
        if (listaDeProductos.isEmpty()) {
            System.out.println("\n=== Lista actualizada de productos ===");
            if (listaDeProductos.isEmpty()) {
                System.out.println("No hay productos registrados. ");
                
            } else {
                for (String nombre : listaDeProductos) {
                    System.out.println("- producto: " + nombre + " | Precio: $" + productos.get(nombre));
                }
            }
            sc.close();
        }
    }
    
}


