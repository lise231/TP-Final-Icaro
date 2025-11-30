Feature: Registro de Nuevo Usuario

  Como usuario
  Quiero registrarme en la tienda OpenCart
  Para poder crear una cuenta y realizar compras.

  Background:
    Given El usuario se encuentra en la página de inicio de OpenCart

    When navega a la página de "Registro"
    Then la página actual es la de "Registro"

  @solo
  Scenario Outline: Verificar el Registro de un usuario con diferentes resultados
    When registra un nuevo usuario con los siguientes datos:
      | nombre | apellido   | email   | telefono    | clave  | confirmar     |
      | <name> | <lastname> | <email> | <telephone> | <pass> | <passconfirm> |

    Then el resultado del registro es "<resultadoregistro>"

    Examples:
      | name  | lastname | email                   | telephone | pass | passconfirm | resultadoregistro   |
      | Maria | Jimenez  | rrr123@hotmail.com      | 213123123 | 1234 | 1234        | Registro Exitoso    |
      | juan  | martinez | lise_ccs231@hotmail.com | 213123123 | 1234 | 1234        | Email ya Registrado |

