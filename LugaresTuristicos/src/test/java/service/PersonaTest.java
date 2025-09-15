package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class PersonaTest {

    @Test
    public void testAgregarLugar() {
        Persona persona = new Persona("Juan", "Pérez");
        Lugar lugar = new Lugar("Parque Central", "Centro Histórico", "12345678");

        persona.addLugar(lugar);

        assertEquals(1, persona.getLugares().size());
        assertEquals("Parque Central", persona.getLugares().get(0).getNombre());
    }

    @Test
    public void testAsignarPerfilYFotografia() {
        Persona persona = new Persona("Ana", "López");
        Perfil perfil = new Perfil("Turista", "Visita playas y montañas");
        Fotografia foto = new Fotografia("png", "/imagenes/ana.png", 80.0);

        persona.setPerfil(perfil);
        persona.setFotografia(foto);

        assertNotNull(persona.getPerfil());
        assertNotNull(persona.getFotografia());
        assertEquals("png", persona.getFotografia().getTipoArchivo());
    }
}
