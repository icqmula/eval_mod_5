package steps;

import io.cucumber.java.en.*;

public class BusquedaSteps {

    @Given("que el usuario está en la página principal")
    public void usuario_en_pagina_principal() {
        System.out.println("Usuario navega a la página principal de TravelNow");
    }

    @When("ingresa {string} y {string} en el buscador")
    public void ingresar_ciudades(String origen, String destino) {
        System.out.println("Origen: " + origen + " - Destino: " + destino);
    }

    @Then("el sistema muestra resultados de vuelos disponibles")
    public void mostrar_resultados() {
        System.out.println("Se muestran los resultados de vuelos disponibles.");
    }
    

    @Given("que el usuario ha iniciado sesión")
    public void usuario_inicia_sesion() {
        System.out.println("El usuario ha iniciado sesión en TravelNow.");
    }

    @When("selecciona un vuelo y confirma la reserva")
    public void confirma_reserva() {
        System.out.println("El usuario selecciona un vuelo y confirma la reserva.");
    }

    @Then("el sistema muestra un mensaje de confirmación de reserva exitosa")
    public void mensaje_reserva_exitosa() {
        System.out.println("Mensaje: Reserva creada exitosamente.");
    }

    @Given("que el usuario tiene una reserva activa")
    public void usuario_con_reserva_activa() {
        System.out.println("El usuario posee una reserva activa.");
    }

    @When("solicita cancelar la reserva")
    public void solicita_cancelar_reserva() {
        System.out.println("El usuario solicita la cancelación de la reserva.");
    }

    @Then("el sistema elimina la reserva y muestra un mensaje de cancelación exitosa")
    public void mensaje_cancelacion_exitosa() {
        System.out.println("Mensaje: Reserva cancelada exitosamente.");
    }
}
