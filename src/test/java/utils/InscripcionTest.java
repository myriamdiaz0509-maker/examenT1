package utils;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class InscripcionTest {

    @Test
    void testRegistroCorrecto() {
        String resultado = Inscripcion.registrar(
                "E1234", "Juan", "987654321", "juan@gmail.com", LocalDate.now());
        assertEquals("La inscripción ha sido registrada correctamente", resultado);
    }

    @Test
    void testCodigoInvalido() {
        String resultado = Inscripcion.registrar(
                "1234", "Juan", "987654321", "juan@gmail.com", LocalDate.now());
        assertEquals("Ingrese un código de inscripción válido", resultado);
    }

    @Test
    void testNombreInvalido() {
        String resultado = Inscripcion.registrar(
                "E1234", "J1", "987654321", "juan@gmail.com", LocalDate.now());
        assertEquals("El nombre del participante debe tener al menos cuatro caracteres alfabéticos", resultado);
    }

    @Test
    void testTelefonoInvalido() {
        String resultado = Inscripcion.registrar(
                "E1234", "Juan", "123", "juan@gmail.com", LocalDate.now());
        assertEquals("Ingrese un número de teléfono válido", resultado);
    }

    @Test
    void testCorreoInvalido() {
        String resultado = Inscripcion.registrar(
                "E1234", "Juan", "987654321", "juan", LocalDate.now());
        assertEquals("Ingrese un correo electrónico válido", resultado);
    }

    @Test
    void testFechaInvalida() {
        String resultado = Inscripcion.registrar(
                "E1234", "Juan", "987654321", "juan@gmail.com", LocalDate.now().minusDays(1));
        assertEquals("Ingrese una fecha de evento válida", resultado);
    }
}