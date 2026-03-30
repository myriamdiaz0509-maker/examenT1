package utils;

import java.time.LocalDate;

public class Inscripcion {

    public static String registrar(String codigo, String nombre, String telefono, String correo, LocalDate fecha) {

        if (codigo == null || nombre == null || telefono == null || correo == null || fecha == null ||
                codigo.isEmpty() || nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            return "Debe ingresar todos los datos requeridos";
        }

        if (!codigo.matches("E\\d{4}")) {
            return "Ingrese un código de inscripción válido";
        }

        if (!nombre.matches("[a-zA-Z]{4,}")) {
            return "El nombre del participante debe tener al menos cuatro caracteres alfabéticos";
        }

        if (!telefono.matches("\\d{9}")) {
            return "Ingrese un número de teléfono válido";
        }

        if (!correo.contains("@") || correo.length() < 8) {
            return "Ingrese un correo electrónico válido";
        }

        if (fecha.isBefore(LocalDate.now())) {
            return "Ingrese una fecha de evento válida";
        }

        return "La inscripción ha sido registrada correctamente";
    }
}