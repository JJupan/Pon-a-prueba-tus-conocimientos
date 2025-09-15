package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class PerfilTest {

    @Test
    public void testPerfilCreacion() {
        Perfil perfil = new Perfil("Guía", "Especialista en historia");

        assertEquals("Guía", perfil.getTipo());
        assertEquals("Especialista en historia", perfil.getDescripcion());
    }
}
