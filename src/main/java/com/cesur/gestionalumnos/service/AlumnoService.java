package com.cesur.gestionalumnos.service;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class AlumnoService {
    private AlumnoRepository repository;
    private AlumnoJsonRepository jsonRepository;

    public AlumnoService(AlumnoRepository repository, AlumnoJsonRepository jsonRepository) {
        this.repository = repository;
        this.jsonRepository = jsonRepository;
    }

    public void registrarAlumno(String nombre, int edad, String ciclo) throws IOException {
        Alumno alumno = new Alumno(nombre, edad, ciclo);
        repository.guardar(alumno);
    }

    public ArrayList<Alumno> listarAlumnos() throws IOException {
        return new ArrayList<>(repository.obtenerTodos());
    }

    public ArrayList<Alumno> buscarPorNombre(String nombre) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        ArrayList<Alumno> alumnosTotal = obtenerTodos();

        for (Alumno alumno : alumnosTotal) {
            if (alumno.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                alumnos.add(alumno);
            }
        }
        return alumnos;
    }

    public boolean eliminarAlumno(String nombre) throws IOException {
        return repository.eliminarPorNombre(nombre);
    }

    public void exportarAlumnos(Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        jsonRepository.escribir(ruta, alumnos);
    }

    public void importarAlumnos(Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
        repository.guardarTodos(alumnos);
    }

    public void importarYReemplazarAlumnos(Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);
        repository.sobrescribirTodos(alumnos);
    }

    public ArrayList<Alumno> buscarPorCiclo(String ciclo) throws IOException {
        ArrayList<Alumno> encontrados = new ArrayList<>();
        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        for (Alumno alumno : alumnos) {
            if (alumno.getCiclo().equalsIgnoreCase(ciclo)) {
                encontrados.add(alumno);
            }
        }

        return encontrados;
    }

    public boolean modificarAlumnoPorNombre(String nombreOG, String nombre, int edad, String ciclo) throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        for (Alumno alumno : alumnos) {
            if (alumno.getNombre().equalsIgnoreCase(nombreOG)) {
                alumno.setNombre(nombre);
                alumno.setEdad(edad);
                alumno.setCiclo(ciclo);
                repository.sobrescribirTodos(alumnos);
                return true;
            }
        }

        return false;
    }

    public String[] obtenerEstadisticas() throws IOException {
        ArrayList<Alumno> alumnos = repository.obtenerTodos();
        if (alumnos.isEmpty()) {
            return null;
        }

        int total = alumnos.size();
        int sumaEdades = 0;
        Alumno mayor = alumnos.get(0);
        Alumno menor = alumnos.get(0);

        for (Alumno alumno : alumnos) {
            sumaEdades += alumno.getEdad();
            if (alumno.getEdad() > mayor.getEdad()) {
                mayor = alumno;
            }
            if (alumno.getEdad() < menor.getEdad()) {
                menor = alumno;
            }
        }

        double media = (double) sumaEdades / total;
        String[] datos = new String[4];
        datos[0] = String.valueOf(total);
        datos[1] = String.valueOf(media);
        datos[2] = mayor.toString();
        datos[3] = menor.toString();
        return datos;
    }

    public boolean exportarPorCiclo(String ciclo, Path ruta) throws IOException {
        ArrayList<Alumno> alumnos = buscarPorCiclo(ciclo);
        if (alumnos.isEmpty()) {
            return false;
        }
        jsonRepository.escribir(ruta, alumnos);
        return true;
    }
}