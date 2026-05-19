Feature: Validacion de elementos del Portal ESAN

  Scenario: Verificar que la imagen principal se muestra
    Given que el usuario abre el portal UESAN
    When se carga la imagen principal
    Then la imagen principal debe estar visible