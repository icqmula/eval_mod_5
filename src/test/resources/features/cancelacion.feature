@Cancelacion
Feature: Cancelación de reservas en TravelNow

  Como usuario de TravelNow
  Quiero cancelar una reserva existente
  Para poder modificar o eliminar mi itinerario

  Scenario: Cancelar una reserva existente
    Given que el usuario tiene una reserva activa
    When solicita cancelar la reserva
    Then el sistema elimina la reserva y muestra un mensaje de cancelación exitosa
