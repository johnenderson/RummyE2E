# language: pt
Funcionalidade: Reservar uma sala

  Como um Cliente,
  Eu quero reservar uma sala
  Para que eu possa fazer uma reunião

  Cenário: Reservar uma sala disponível
    Dado que a sala "Sala América do Sul" existe
    E que a sala não possui reservas para hoje
    Quando eu reservar a sala por uma hora a partir de agora
    Então a sala deve ser reservada com sucesso

  Cenário: Conflito quando uma sala já está reservada
    Dado que a sala "Sala Europa" existe
    E que a sala não possui reservas para hoje
    E que um usuário reserva a sala para uma hora a partir de agora
    Quando eu reservar a sala por uma hora a partir de agora
    Então a reserva deve entrar em conflito


