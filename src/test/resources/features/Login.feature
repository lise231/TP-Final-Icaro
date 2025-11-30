Feature: Autenticación de Usuario

  Como usuario
  Quiero iniciar sesión en la tienda OpenCart
  Para poder acceder a mi cuenta y realizar compras.

  Background:
    Given El usuario se encuentra en la página de inicio de OpenCart
    When navega a la página de "Login"


  Scenario Outline: Verificar el proceso de Inicio de Sesión con diferentes credenciales

    When inicie sesion con email "<email>" y password "<pass>"
    Then Se muestra el resultado de inicio de sesion "<resultadoSesion>"

    Examples:
      | email                   | pass     | resultadoSesion       |
      | lise_ccs231@hotmail.com | icaro    | Acceso exitoso        |
      | lise_ccs231@hotmail.com | icaro123 | Error de Credenciales |
