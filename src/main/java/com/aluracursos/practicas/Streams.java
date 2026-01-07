package com.aluracursos.practicas;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Streams {

    /* Imagina que el equipo de Recursos Humanos necesita generar reportes específicos con listas de empleados cuyos
     nombres tengan un determinado número de caracteres o menos, para facilitar segmentaciones internas. Para eso,
     debes ayudarlos desarrollando un programa capaz de:

      Crear una lista con los nombres de los empleados.
      Filtrar solo los nombres que tengan menos de 5 caracteres o exactamente 5.
      Crear una lista con los nombres filtrados.
      Mostrar la lista filtrada en la consola. */

    public void filtrar(){

        List<String> funcionarios = List.of("Ana", "Bruno", "Carlos", "Amanda", "Alice", "Daniel", "Caroline");
        System.out.println(funcionarios);
        List<String> funcionariosMenosLetras= funcionarios.stream()
                .filter(e->e.length()<=5)
                .collect(Collectors.toList());

        System.out.println(funcionariosMenosLetras);
    }

    public void calculosNumeros(){
        List<Integer> numeros = List.of(2, 3, 5, 7, 11);

        List<Integer> calculo = numeros.stream()
                .map(n->n*n)
                .toList();
        System.out.println(calculo);

        List<Double> preciosProductos = List.of(29.99, 49.50, 15.75, 99.99);
        double totalGastado = preciosProductos.stream()
                .reduce(0.0, Double::sum);

        System.out.println(" valor antes del impuesto " + totalGastado);
        double totalConImpuesto= totalGastado + totalGastado * 0.08;
        String valorFormateado = String.format("%.2f", totalConImpuesto);
        System.out.println("Valor total con impuesto de 8%: " + valorFormateado);
    }

    /*Deseas analizar las notas de los estudiantes en una asignatura para entender mejor el desempeño del grupo.
    Además de la media, también deseas conocer la nota más baja y la más alta para tener un panorama completo.
    Para ello, debes crear un programa que sea capaz de:
     Crear una lista que contenga las notas de los estudiantes.
     Utilizar ‘reduce()’ para calcular la suma total de las notas.
     Calcular la media de las notas.
     Determinar la nota más baja y la más alta de la lista. Consejo: usa las funciones ‘max’ y ‘min’ de la clase ‘Stream’.
     Mostrar los resultados en consola. */

    public void calculoNotasCurso(){
        List<Double> notas = List.of(7.5, 8.0, 6.5, 9.0, 10.0);
        double calculoNotas =notas.stream()
                .reduce(0.0, Double::sum);

        System.out.println("La media de las notas es:" + calculoNotas / notas.size());

        Optional<Double> minimo= notas.stream()
                .min(Double::compare);

        Optional<Double> maximo = notas.stream()
                .max(Double::compare);

        System.out.println("La nota más baja fue: " + minimo.get());
        System.out.println("La nota más alta fue: " + maximo.get());












    }
}
