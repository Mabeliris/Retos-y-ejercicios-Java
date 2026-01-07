package com.aluracursos.practicas;




import java.util.*;

public class Colecciones {

    /*Estás desarrollando un sistema para gestionar los nombres de los empleados de una empresa de tecnología.
El sistema debe permitir que nuevos empleados sean añadidos a una lista de nombres.

Tu tarea es crear una lista de cadenas (strings) y agregar los nombres de los empleados "Juan", "María", "Carlos"
y “Ana” a esa lista. Luego, imprime la lista para verificar si los nombres fueron añadidos correctamente.

Salida esperada:

Lista de empleados: [Juan, María, Carlos, Ana] */

    public  void coleccionMetodoCrear(){
        //Crear una lista, tipo String ya que lleva nombres
        List<String> empleados= new ArrayList<>();

        empleados.add("Juan");
        empleados.add("Maria");
        empleados.add("Carlos");
        empleados.add("Ana");

        // Imprimir la lista
        System.out.println("Lista de empleados: " + empleados);

    }

    /* Estás trabajando en el sistema de gestión de una escuela, asegurándote de que la lista de estudiantes esté
    siempre correcta. Durante una revisión en los registros, notaste que un nombre fue añadido incorrectamente:
     “Pedro”. Para evitar confusiones en la emisión de certificados y registros, necesitas corregir esta información
      de inmediato.

    Tu tarea es eliminar el nombre “Pedro” de la lista. Considera que la lista inicial contiene los siguientes nombres: Juana, Lucas, Pedro y Antonio. Salida esperada:

    Lista inicial: [Juana, Lucas, Pedro, Antonio]

    Lista después de la eliminación: [Juana, Lucas, Antonio] */

    public void coleccionMetodoEliminar(){
        List<String> estudiantes= new ArrayList<>();

        estudiantes.add("Juan");
        estudiantes.add("Lucas");
        estudiantes.add("Pedro");
        estudiantes.add("Antonio");

        // Imprimir la lista
        System.out.println("Lista de estudiantes: " + estudiantes);

        estudiantes.remove("Pedro"); //tambien se puede usar el index en vez del nombre ej para pedro seria el 2
        System.out.println("Eliminando a Pedro " + estudiantes);

    }

    /*Formas parte del equipo de tecnología de una empresa que necesita garantizar que el registro de empleados esté

    siempre actualizado. Hoy, recibiste una solicitud para mantener el control de acceso a la empresa. Para ello,
     tu código debe ser capaz de:
    Verificar cuántos empleados están registrados
    Descubrir el nombre del segundo empleado de la lista*/

    public void coleccionMetodoAcceder(){
        List<String> empleados= new ArrayList<>();

        empleados.add("Juan");
        empleados.add("María");
        empleados.add("Ana");
        empleados.add("Pedro");
        empleados.add("Antonio");


        // Imprimir la lista
        System.out.println("Lista de empleados de la empresa : " + empleados);
        int tamanoLista= empleados.size();
        //Imprimir tamaño de la lista
        System.out.println("Total de empleados: " + tamanoLista);

        //Segundo nombre de la lista
        String accederIndice= empleados.get(1);
        System.out.println("La segunda persona de la lista es: " + accederIndice);


    }

    /* Recientemente, la organización reportó un problema: eventos duplicados están apareciendo en la lista de
    registros, lo que puede generar inconsistencias en los informes y dificultar los procesos administrativos.
    Tu tarea es mostrar la lista de eventos sin valores duplicados.*/

     public void eliminarDuplicados(){
         List<String> eventos = new ArrayList<>();

         eventos.add("IA Conference");

         eventos.add("AI Summit");

         eventos.add("DevFest");

         eventos.add("Cloud Expo");

         eventos.add("IA Conference");

         eventos.add("DevFest");

         System.out.println("Eventos con duplicados :" + eventos);


         //Eliminar elementos duplicados
         Set<String> eventosUnicos = new HashSet<>(eventos);

         System.out.println("Lista de eventos sin duplicados: " + eventosUnicos);


     }

     /* Se te ha encargado desarrollar un sistema para gestionar los clientes de una librería. Para garantizar un control
     preciso de los registros, cada cliente debe tener un ID único asociado a su nombre.
     Para resolver esta tarea debes:

     Almacenar los clientes a través de una clave y un valor: (id, nombre)
     Registrar tres clientes
     Recuperar el nombre del cliente con ID igual a 2. */

    public void clientesLibreria(){
        Map<Integer,String> clientes = new HashMap<>();

        clientes.put(1, "María");
        clientes.put(2, "Marcos");
        clientes.put(3, "Ana");
        clientes.put(4, "Juana");
        clientes.put(5, "Karen");

        System.out.println("Los clientes de la libreria son: " + clientes);
        System.out.println("El nombre del cliente con ID 2 es: " + clientes.get(2));


        /*El equipo de atención necesita acceder a los datos de los clientes registrados en el sistema mediante un ID,
        y cuenta con tu ayuda para implementar este sistema de búsqueda.
        Tu tarea es:
        Verificar si un ID específico existe antes de intentar recuperar el nombre del cliente.
        Si la clave existe, puedes acceder al nombre asociado; de lo contrario, muestra un mensaje informando que el
        cliente no fue encontrado. */

        if (clientes.containsKey(5)){
            System.out.println("El nombre del cliente con ID 5 es: " + clientes.get(5));
        }else{
            System.out.println("Cliente con ID 5 no encontrado.");
        }
    }




}
