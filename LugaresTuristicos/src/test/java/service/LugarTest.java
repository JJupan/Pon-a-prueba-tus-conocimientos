package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class LugarTest {

    @Test
    public void testLugarCreacion() {
        Lugar lugar = new Lugar("Museo Nacional", "Zona 1", "5551234");

        assertEquals("Museo Nacional", lugar.getNombre());
        assertEquals("Zona 1", lugar.getDireccion());
        assertEquals("5551234", lugar.getTelefono());
    }
}
