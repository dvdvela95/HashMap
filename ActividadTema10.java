/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadtema10;

import java.util.*;


/**
 *
 * @author dvdve
 */
public class ActividadTema10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       HashMap<String, Producto> listaProductos = new HashMap<String, Producto>();

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Actualizar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1: 
                    System.out.print("Ingrese código del producto: ");
                    String codigoNuevo = sc.nextLine();
                    System.out.print("Ingrese nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Ingrese cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine(); 

                    Producto nuevoProducto = new Producto(nombre, new ArrayList<>(), precio, cantidad);

                    if (listaProductos.containsValue(nuevoProducto)) {
                        System.out.println("El producto ya existe.");
                    } else {
                        listaProductos.put(codigoNuevo, nuevoProducto);
                        System.out.println("Producto agregado correctamente.");
                    }
                    break;

                case 2: 
                    System.out.print("Ingrese nombre del producto a actualizar: ");
                    String nombreActualizar = sc.nextLine();
                    boolean encontrado = false;

                   Iterator<String> it2 = listaProductos.keySet().iterator();
                    while (it2.hasNext()) {
                        String key = it2.next();
                        Producto prod = listaProductos.get(key);
                        if (prod.getNombre().equals(nombreActualizar)) {
                            System.out.print("Nuevo precio: ");
                            double nuevoPrecio = sc.nextDouble();
                            System.out.print("Nueva cantidad: ");
                            int nuevaCantidad = sc.nextInt();
                            sc.nextLine();

                            prod.setPrecio(nuevoPrecio);
                            prod.setCantidad(nuevaCantidad);
                            System.out.println("Producto actualizado.");
                            encontrado = true;
                            break;
                        }
                    }
                    

                    if (!encontrado) {
                        System.out.println("El producto no existe.");
                    }
                    break;

                case 3: 
                    System.out.print("Ingrese nombre del producto a eliminar: ");
                    String nombreEliminar = sc.nextLine();
                    String codigoEliminar = null;

                    Iterator<String> it3 = listaProductos.keySet().iterator();
                    while (it3.hasNext()) {
                        String key = it3.next();
                        Producto prod = listaProductos.get(key);
                        if (prod.getNombre().equals(nombreEliminar)) {
                            codigoEliminar = key;
                            break;
                        }
                    }

                    if (codigoEliminar != null) {
                        listaProductos.remove(codigoEliminar);
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println("El producto no existe.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.Introduzca una opción válida");
            }

           
            System.out.println("\nLista de productos:");
       Iterator<String> itMostrar = listaProductos.keySet().iterator();
       while(itMostrar.hasNext()){
            String key=itMostrar.next();
            Producto p=listaProductos.get(key);
            System.out.println("Codigo:" +key+ "-->Nombre:" +p.getNombre()+ " Precio" + p.getPrecio() + "Cantidad" + p.getCantidad());
       }
        
        } while (opcion != 4);

        sc.close();
    }
}
    
    

