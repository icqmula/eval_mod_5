package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setup() {
        System.out.println("Inicializando entorno de prueba...");
    }

    @After
    public void teardown() {
        System.out.println("Finalizando prueba y cerrando entorno...");
    }
}
