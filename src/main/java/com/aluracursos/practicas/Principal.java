package com.aluracursos.practicas;

public class Principal {

    private Colecciones colecciones= new Colecciones();
    private  Streams streams= new Streams();

  public void  mostrarColecciones(){
    colecciones.coleccionMetodoCrear();
    colecciones.coleccionMetodoEliminar();
    colecciones.coleccionMetodoAcceder();
    colecciones.eliminarDuplicados();
    colecciones.clientesLibreria();
  }

  public void mostrarStreams(){
    streams.filtrar();
    streams.calculosNumeros();
    streams.calculoNotasCurso();
  }


}
