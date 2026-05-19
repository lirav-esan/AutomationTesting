Feature: Validacion del Portal ESAN

  Scenario: Verificar el tìtulo principal de la pagina web de ESAN
    Given que el usuario navega al portal UESAN
    When la pagina web carga por completo
    Then el titulo de la pestaña debe ser "ESAN Graduate School of Business - ESAN"