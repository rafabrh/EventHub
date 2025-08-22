EventHub Console — Projeto Acadêmico ]

Este repositório contém um **projeto acadêmico em Java 17 com Spring Boot 3**, desenvolvido para fins de estudo e prática de conceitos fundamentais de programação orientada a objetos, arquitetura em camadas e boas práticas de desenvolvimento.  

A proposta foi criar um **sistema de cadastro e gerenciamento de eventos** rodando em **modo console**, mas estruturado com o ecossistema do Spring Boot (injeção de dependências, validações e organização de pacotes).  

---

Objetivos do Projeto
- Exercitar a utilização de **Java moderno (17)** aliado ao **Spring Boot** fora do contexto web.
- Demonstrar organização de código em pacotes: `config`, `domain`, `repository`, `service`, `ui`, `util` e `persistence`.
- Praticar conceitos de **CRUD**, validação de dados e persistência em arquivo.
- Simular um sistema real, mas de forma simples e acessível, para consolidar conhecimentos.

---

Tecnologias Utilizadas
- **Java 17**  
- **Spring Boot 3.3.x**  
- **Maven**  
- **Lombok** (para reduzir boilerplate)  
- **Jakarta Validation** (para validações de entidades)  

---

Funcionalidades
- Cadastro e listagem de **usuários**
- Seleção de **usuário ativo**
- Cadastro e listagem de **eventos** (ordenados por data/hora)
- Filtro por **categorias** (FESTA, ESPORTE, SHOW, etc.)
- Identificação de eventos **em andamento**, **próximos** e **já realizados**
- Confirmação e cancelamento de presença em eventos
- Persistência automática em arquivo (`events.data`)  

---

Execução
Clone o projeto e rode com Maven:

bash
git clone https://github.com/SEU-USUARIO/eventhub-console-spring.git
cd eventhub-console-spring
mvn spring-boot:run

Ao iniciar, será exibido o menu interativo no console:
===== EventHub (Console) =====
Usuário ativo: null
1) Cadastrar usuário
2) Listar usuários
3) Selecionar usuário ativo
4) Cadastrar evento
5) Listar eventos (ordenados)
6) Listar eventos por categoria
7) Em andamento / Próximos / Passados
8) Confirmar presença (user ativo)
9) Meus eventos confirmados
10) Cancelar presença
11) Excluir evento
0) Sair

Observações:
Este projeto não tem fins comerciais.
Foi desenvolvido como parte de estudos acadêmicos, mas busca seguir boas práticas de engenharia de software.
A arquitetura foi pensada para ser facilmente extensível: seria possível, por exemplo, expor os mesmos serviços em uma API REST sem grandes mudanças.

Autor: Rafael Alvarenga Braghittoni
Ano: 2025.

