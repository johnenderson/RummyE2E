# language: pt
Funcionalidade: Cancelar uma reserva de sala

  Como um Cliente,
  Eu quero cancelar a reserva de uma sala,
  Para que eu possa reagendar minha agenda quando algo ocorrer

  Cenário: Cancelar a reserva de uma sala já reservada
    Dado que a sala "Sala América do Norte" existe
    E que a sala não possui reservas para hoje
    E eu reservar a sala por uma hora a partir de agora
    E que eu obtenha o número da reserva
    Quando eu tento cancelar a reserva da sala
    Então a sala deve ser cancelada com sucesso

  Cenário: Cancelar a reserva de uma sala após o horário de início
    Dado que a sala "Sala África" existe
    E que a sala não possui reservas para hoje
    E que eu reservo a sala para agora
    E que eu obtenha o número da reserva
    E que o horário da reserva já tenha passado
    Quando eu tento cancelar a reserva da sala
    Então a sala não pode ser cancelada
