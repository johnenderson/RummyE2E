Feature: List Rooms

  As a customer,
  I want to know all the rooms available,
  so that I can Book them.

  Scenario Outline: List all rooms
    When I list all the rooms
    Then I detect that the room "<name>" exists

    Examples:
      | name                  |
      | Sala América do Sul   |
      | Sala Europa           |
      | Sala América do Norte |
      | Sala África           |
