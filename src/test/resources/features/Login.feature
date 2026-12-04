Feature: Login ACME Bank

  Background: Precondicion
    Given Se muestra la pagina de Login

  Scenario: Login exitoso
    When Se completa el formulario con el username "admin" y el password "12345"
    Then Se verifica que el mensaje es "Bienvenido, admin"

  Scenario: Credenciales invalidas
    When Se completa el formulario con el username "usuarioIncorrecto" y el password "0000"
    Then Se verifica que el mensaje es "Credenciales inválidas"