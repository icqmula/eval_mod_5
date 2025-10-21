@Reserva
Feature: Creación de reservas en TravelNow

  Como usuario registrado en TravelNow
  Quiero crear una reserva de vuelo
  Para confirmar mi itinerario

  Scenario: Crear una reserva exitosa
    Given que el usuario ha iniciado sesión
    When selecciona un vuelo y confirma la reserva
    Then el sistema muestra un mensaje de confirmación de reserva exitosa
