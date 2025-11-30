Feature: Autenticación y Acceso a Cuentas de Usuario
  Como usuario
  Quiero usar el menú de "Mi Cuenta"
  Para acceder a las opciones de Registro o Inicio de Sesión.

  Background:
    Given El usuario se encuentra en la página de inicio de OpenCart
    When Despliega el menú de "Mi Cuenta"

  Scenario: Verificar Redirección a la página de Registro
    And hace clic en la opción "Register"
    Then la página actual es la de "Registro"

  Scenario: Verificar Redirección a la página de Login
    And hace clic en la opción "Login"
    Then la página actual es la de "Login"





