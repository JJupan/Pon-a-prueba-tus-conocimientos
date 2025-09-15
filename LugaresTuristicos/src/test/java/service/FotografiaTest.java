package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class FotografiaTest {

    @Test
    public void testValidarTamanioCorrecto() {
        Fotografia foto = new Fotografia("jpg", "/imagenes/foto.jpg", 95.0);
        assertTrue(foto.validarTamanio());
    }

    @Test
    public void testValidarTamanioInvalido() {
        Fotografia foto = new Fotografia("jpg", "/imagenes/foto.jpg", 150.0);
        assertFalse(foto.validarTamanio());
    }
}
