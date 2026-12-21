package com.cesur.gestionalumnos.repository;

import com.cesur.gestionalumnos.model.Alumno;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class AlumnoRepository {
    private Path ruta;

    public AlumnoRepository(Path ruta) {
        this.ruta = ruta;
    }

    public void guardar(Alumno alumno) throws IOException {
        String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();

        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            writer.write(registro);
            writer.newLine();
        }
    }

    public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException {
        for (Alumno alumno : alumnos) {
            guardar(alumno);
        }
    }

    public ArrayList<Alumno> obtenerTodos() throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        if (!Files.exists(ruta)) {
            return alumnos;
        }
        try (BufferedReader lector = Files.newBufferedReader(ruta)) {
            String linea = "";

            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(";");
                if (campos.length < 3) {
                    continue;
                }
                String nombre = campos[0];
                int edad = Integer.parseInt(campos[1]);
                String ciclo = campos[2];

                Alumno alumno = new Alumno(nombre, edad, ciclo);
                alumnos.add(alumno);
            }
        }

        return alumnos;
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

    public boolean eliminarPorNombre(String nombre) throws IOException {
        boolean eliminado = false;
        ArrayList<Alumno> alumnos = obtenerTodos();
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                alumnos.remove(i);
                eliminado = true;
                break;
            }
        }
        if (eliminado) {
            sobrescribirTodos(alumnos);
        }
        return eliminado;
    }

    public void sobrescribirTodos(ArrayList<Alumno> alumnos) throws IOException {
        if (ruta.getParent() != null) {
            Files.createDirectories(ruta.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(ruta,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Alumno alumno : alumnos) {
                String registro = alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo();
                writer.write(registro);
                writer.newLine();
            }
        }
    }
}