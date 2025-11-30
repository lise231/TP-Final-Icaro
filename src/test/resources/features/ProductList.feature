Feature: Gestión de Productos por Categoría

  Como usuario autenticado
  Quiero ver el listado de productos de una categoría y gestionar acciones (Favoritos/Carrito)
  Para poder interactuar con ellos.

  Background:
    Given El usuario se encuentra en la página de inicio de OpenCart
    And El usuario ha iniciado sesión con email "lise_ccs231@hotmail.com" y password "icaro"
    When el usuario navega a la categoría "Cámaras"


  Scenario: Verificación de visibilidad de productos de categoria camara
    Then los siguientes productos se encuentran visibles en el listado:
      | producto     |
      | Canon EOS 5D |
      | Nikon D300   |


  Scenario Outline: Verifica que al agregar al carrito se muestre el detalle de producto
    When el usuario hace clic en agregar al carrito
    Then se muestra la página de detalle del producto "<producto>"

    Examples:
      | producto     |
      | Canon EOS 5D |

  @solo
  Scenario: Verifica que se agregue el producto a favoritos
    When el usuario hace clic en agregar a favorito
    Then se agrega el producto a la lista de favoritos

