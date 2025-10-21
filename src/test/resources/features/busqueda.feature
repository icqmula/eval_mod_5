@Busqueda @SmokeTest
Feature: Búsqueda de vuelos en TravelNow

  Como usuario de la plataforma TravelNow
  Quiero buscar vuelos entre distintas ciudades
  Para encontrar la mejor opción de viaje

  Scenario Outline: Buscar vuelos con distintos orígenes y destinos
    Given que el usuario está en la página principal
    When ingresa "<origen>" y "<destino>" en el buscador
    Then el sistema muestra resultados de vuelos disponibles

    Examples:
      | origen | destino |
      | Santiago | Lima |
      | Buenos Aires | Madrid |
      | Bogotá | Miami |
