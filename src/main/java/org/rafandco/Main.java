package org.rafandco;

import org.rafandco.dao.TareaDAO;
import org.rafandco.db.Definition;
import org.rafandco.db.SingletonConnection;
import org.rafandco.model.Tarea;

import java.awt.*;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {
        Definition definition = new Definition(SingletonConnection.getConnection());
        definition.creaTable();

        System.out.println("¡Bienvenido a la aplicación de gestión de tareas!");
        System.out.println("1. Crear nueva tarea");
        System.out.println("2. Listar todas las tareas");
        System.out.println("3. Buscar tarea por ID");
        System.out.println("4. Marcar tarea como completada");
        System.out.println("5. Eliminar tarea");
        System.out.println("6. Salir");
        System.out.println();
        System.out.println("Seleccione una opción:");
        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt();

        do {
        switch (opcion) {
            case 1:
                System.out.println("Ingrese el título de la tarea:");
                scanner.nextLine();
                String titulo = scanner.nextLine();
                System.out.println("Ingrese la descripción de la tarea:");
                String descripcion = scanner.nextLine();
                Tarea nuevaTarea = new Tarea(titulo, descripcion, LocalDate.now(), false);
                TareaDAO tareaDAO = new TareaDAO();
                tareaDAO.insertar(nuevaTarea);
                System.out.println("Tarea creada con éxito.");
                break;
            case 2:
                TareaDAO tareaDAOListar = new TareaDAO();
                List<Tarea> tareas = tareaDAOListar.listarTodas();
                if (tareas.isEmpty()) {
                    System.out.println("No hay tareas para mostrar.");
                } else {
                    System.out.println("Listado de todas las tareas:");
                    for (Tarea t : tareas) {
                        System.out.println(t.toString());
                    }
                }
                break;
            case 3:
                System.out.println("Ingrese el ID de la tarea a buscar:");
                int idBuscar = scanner.nextInt();
                TareaDAO tareaDAOBuscar = new TareaDAO();
                Tarea tareaEncontrada = tareaDAOBuscar.buscarPorId(idBuscar);
                if (tareaEncontrada != null) {
                    System.out.println("Tarea encontrada: " + tareaEncontrada);
                } else {
                    System.out.println("No se encontró ninguna tarea con el ID: " + idBuscar);
                }

                break;
            case 4:
                System.out.println("Ingrese el ID de la tarea a marcar como completada:");
                int idCompletar = scanner.nextInt();
                TareaDAO tareaDAOCompletar = new TareaDAO();
                Tarea tareaACompletar = tareaDAOCompletar.buscarPorId(idCompletar);
                if (tareaACompletar != null) {
                    tareaACompletar.setCompletada(true);
                    tareaDAOCompletar.actualizar(tareaACompletar);
                    System.out.println("Tarea " + idCompletar + " marcada como completada.");
                } else {
                    System.out.println("No se encontró ninguna tarea con el ID: " + idCompletar);
                }
                break;
            case 5:
                System.out.println("Ingrese el ID de la tarea a eliminar:");
                int idEliminar = scanner.nextInt();
                TareaDAO tareaDAOEliminar = new TareaDAO();
                tareaDAOEliminar.eliminar(idEliminar);
                System.out.println("Tarea " + idEliminar + " eliminada.");
                break;
            case 6:
                System.out.println("Saliendo de la aplicación.");
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
        }
    }
        while (opcion != 6);
    }
}
