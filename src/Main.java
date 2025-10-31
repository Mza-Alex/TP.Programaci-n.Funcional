import CasoPractico1.Alumno;
import CasoPractico2.Producto;
import CasoPractico3.Libro;
import CasoPractico4.Empleado;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        System.out.println("Caso Práctico 1:");

        List<Alumno> listaAlumnos = Arrays.asList(
        Alumno.builder()
                        .nombre("Alberto")
                        .nota(4)
                        .curso("Arquitectura de Computadoras")
                        .build(),
        Alumno.builder()
                .nombre("Braian")
                .nota(7)
                .curso("Física 1")
                .build(),
        Alumno.builder()
                .nombre("Cornelio")
                .nota(9)
                .curso("Física 1")
                .build(),
        Alumno.builder()
                .nombre("Daniel")
                .nota(5)
                .curso("Física 1")
                .build(),
        Alumno.builder()
                .nombre("Esteban")
                .nota(9)
                .curso("Ingles 1")
                .build()
        );
        System.out.println("Alumnos aprobados:");
        listaAlumnos.stream()
                .filter(alumno -> alumno.getNota()>=7)
                .map(alumno -> alumno.getNombre().toUpperCase())
                .forEach(System.out::println);
        System.out.println("Promedio de las notas de los alumnos:\n");
        OptionalDouble promedioNotas = listaAlumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average();
        promedioNotas.ifPresent(promedioCurso -> System.out.println("Promedio del curso: " + promedioCurso + "\n"));

        Map<String, List<Alumno>> alumnosPorCurso = listaAlumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println(alumnosPorCurso);

        System.out.println("Alumnos con notas más altas \n");
        listaAlumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Caso Práctico 2:\n");

        List<Producto> listaProductos = Arrays.asList(
            Producto.builder().
                    nombre("Sprite")
                    .categoria("Bebidas")
                    .precio(1700)
                    .stock(150)
                    .build(),
            Producto.builder()
                    .nombre("Cofler Block")
                    .categoria("Dulce")
                    .precio(1300)
                    .stock(100)
                    .build(),
            Producto.builder()
                    .nombre("Alfajor Guaymallén")
                    .categoria("Dulce")
                    .precio(600)
                    .stock(125)
                    .build(),
            Producto.builder()
                    .nombre("Auriculares Samsung")
                    .categoria("Electrónica")
                    .precio(7000)
                    .stock(5)
                    .build(),
            Producto.builder()
                    .nombre("Quilmes")
                    .categoria("Licorería")
                    .precio(3500)
                    .stock(50)
                    .build()
        );
        listaProductos.stream()
                .filter(producto -> producto.getPrecio() > 100)
                .sorted(Comparator.comparing(Producto::getPrecio).reversed())
                .forEach(System.out::println);
        System.out.println("\n");
        Map<String, Integer> prodPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)));
        System.out.println(prodPorCategoria);

        System.out.println("\n");
        String productosFormateados = listaProductos.stream()
                .map(p -> p.getNombre() + ": " + p.getPrecio())
                .collect(Collectors.joining(";"));
        System.out.println(productosFormateados);

        System.out.println("\n");
        Double precioPromedio = listaProductos.stream()
                .collect(Collectors.averagingDouble(Producto::getPrecio));
        Map<String, Double> precioPromedioPorCategoria = listaProductos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("Precio promedio de todos los productos: " + precioPromedio);
        System.out.println("Precio promedio por categoría");
        System.out.println("\t" + precioPromedioPorCategoria + "\n");

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Caso Práctico 3:\n");

        List<Libro> listaLibros = Arrays.asList(
                Libro.builder()
                        .titulo("Física Universitaria 13va edición")
                        .autor("Sears y Semansky")
                        .paginas(390)
                        .precio(50000)
                        .build(),
                Libro.builder()
                        .titulo("El señor de los Anillos")
                        .autor("J.K. Rowling")
                        .paginas(280)
                        .precio(40000)
                        .build(),
                Libro.builder()
                        .titulo("Juego de Tronos")
                        .autor("George R.R. Martin")
                        .paginas(301)
                        .precio(65000)
                        .build(),
                Libro.builder()
                        .titulo("El código Da Vinci")
                        .autor("Dan Brown")
                        .paginas(250)
                        .precio(53000)
                        .build(),
                Libro.builder()
                        .titulo("El Arte de la Guerra")
                        .autor("Sun Tzu")
                        .paginas(110)
                        .precio(35000)
                        .build()
        );

        listaLibros.stream()
                .filter(libro -> libro.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .forEach(System.out::println);
        System.out.println("\n");

        OptionalDouble promedioPaginas = listaLibros.stream()
                .mapToDouble(Libro::getPaginas)
                .average();
        promedioPaginas.ifPresent(promedioPag -> System.out.println("Promedio de páginas: "
                + promedioPag + "\n"));

        System.out.println("\n");

        Map<String, Long> librosPorAutor = listaLibros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println(librosPorAutor);

        Optional<Libro> libroMasCaro = listaLibros.stream()
                .max(Comparator.comparing(Libro::getPrecio));
        System.out.println("\nLibro más caro: ");
        System.out.println(libroMasCaro + "\n");

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Caso Práctico 4:\n");

        List<Empleado> listaEmpleados = Arrays.asList(
                Empleado.builder()
                        .nombre("Fernando Fernandez")
                        .departamento("Asuntos Internos")
                        .salario(1500)
                        .edad(25)
                        .build(),
                Empleado.builder()
                        .nombre("Gabriel Gomez")
                        .departamento("Supervisor")
                        .salario(2700)
                        .edad(52)
                        .build(),
                Empleado.builder()
                        .nombre("Hector Hernandez")
                        .departamento("Logística")
                        .salario(1900)
                        .edad(37)
                        .build(),
                Empleado.builder()
                        .nombre("Ivan Ibarra")
                        .departamento("Ingeniería")
                        .salario(4200)
                        .edad(45)
                        .build(),
                Empleado.builder()
                        .nombre("José Jimenez")
                        .departamento("Seguridad")
                        .salario(2600)
                        .edad(39)
                        .build(),
                Empleado.builder()
                        .nombre("Karen Kola")
                        .departamento("Asuntos Internos")
                        .salario(1500)
                        .edad(25)
                        .build()
        );
        listaEmpleados.stream()
                .filter(empleado -> empleado.getSalario() > 2000)
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .forEach(System.out::println);
        OptionalDouble salarioPromedio = listaEmpleados.stream()
                .mapToInt(Empleado::getSalario)
                .average();
        System.out.println("Promedio de Salarios: " + salarioPromedio + "\n");

        Map<String,Double> salarioPorDepartamento = listaEmpleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println(salarioPorDepartamento);
        List<String> empleadosMasJovenes = listaEmpleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
        empleadosMasJovenes.forEach(System.out::println);
    }
}