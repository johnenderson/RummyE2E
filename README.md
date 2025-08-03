# RummyE2E - Testes E2E para Microserviço de Reserva de Salas

Este projeto é uma aplicação Spring Boot com testes end-to-end utilizando Cucumber.

## Estrutura do Projeto

- `src/main/java`: Código fonte principal (Spring Boot)
- `src/main/resources`: Arquivos de configuração e recursos estáticos
- `src/test/java`: Testes automatizados (Cucumber, JUnit)
- `src/test/resources/features`: Cenários de teste em Gherkin
- `pom.xml`: Gerenciamento de dependências Maven

## Como executar

1. **Pré-requisitos**
    - Java 21+
    - Maven 3.8+
    - Docker (opcional, para banco de dados)

2. **Build do projeto**
   ```sh
   ./mvnw clean install

3. **Executar a aplicação**
   ```sh
   ./mvnw spring-boot:run
   ```
4. **Executar os testes**
   ```sh
   ./mvnw test
   ``` 

## Testes E2E

Os cenários de teste estão em `src/test/resources/features`.

Exemplo de funcionalidades testadas:

- Reserva de sala disponível
- Conflito de reserva

## Contribuição

1. Fork este repositório
2. Crie uma branch (git checkout -b feature/nova-feature)
3. Commit suas alterações (git commit -am 'Adiciona nova feature')
4. Push para a branch (git push origin feature/nova-feature)
5. Abra um Pull Request
