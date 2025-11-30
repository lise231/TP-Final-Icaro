Feature: Ver detalle de producto para agregarlo al carrito
  Como usuario
  Quiero ver el detalle del producto
  Para poder agregarlos al carrito

  Background:
    Given El usuario se encuentra en la página de inicio de OpenCart
    And El usuario ha iniciado sesión con email "lise_ccs231@hotmail.com" y password "icaro"
    When el usuario navega a la categoría "Cámaras"

  Scenario: Verifica que se agregue el producto al carro de compras
    Given  el usuario se encuentra en el detalle del producto
    Then selecciona el color
    And hace clic en el carro de compras
    Then se agrega el producto al carro de compras

