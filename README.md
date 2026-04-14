# 🏢 Corporate HR System (Sistema de Gestão de RH)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-green?style=for-the-badge)

## 🎯 Sobre o Projeto
Este é um sistema de Gestão de Recursos Humanos construído em **Java**. O foco principal deste projeto é aplicar as melhores práticas de **Programação Orientada a Objetos (POO)** e arquitetura de software limpa, criando um código escalável, de fácil manutenção e pronto para evoluir para uma API Web no futuro.

## 🧠 Arquitetura e Conceitos Aplicados
Este projeto não utiliza apenas classes simples, mas sim uma arquitetura robusta baseada em:

* **Herança e Abstração:** Criação de superclasses (`Funcionario` como abstract) para impedir a criação de cargos genéricos e garantir que todos os funcionários sigam o mesmo contrato base.
* **Polimorfismo:** Implementação de um `RelatorioPagamento` genérico que processa qualquer tipo de funcionário dinamicamente, sem necessidade de duplicação de código (Open-Closed Principle do SOLID).
* **Interfaces (Contratos):** Sistema de segurança via catraca eletrônica (`CatracaRH`) e login (`AcessoSistema`). A interface garante que tanto Funcionários (Gerente) quanto Terceirizados (AuditorExterno) possam acessar o sistema sem compartilhar a mesma árvore genealógica de herança.
* **Enums Inteligentes:** Uso de Enums (`TipoContrato`) não apenas para constantes, mas para isolar regras de negócio, como o cálculo dinâmico de salários líquidos (descontos CLT vs PJ).

## 🗺️ Mapa de Classes (Hierarquia)
* `Pessoa` (Base)
  * `Funcionario` (Abstract)
    * `Gerente` (Implementa AcessoSistema)
    * `Desenvolvedor`
  * `AuditorExterno` (Implementa AcessoSistema)

## 🚀 Próximos Passos (Roadmap)
A evolução natural deste sistema inclui:
- [ ] Conexão com Banco de Dados Relacional (PostgreSQL/MySQL).
- [ ] Refatoração para API RESTful utilizando **Spring Boot**.
- [ ] Implementação de segurança com Spring Security (JWT).
- [ ] Criação de Interface Gráfica (Front-end).

## 🛠️ Como Executar
1. Clone o repositório.
2. Abra o projeto na sua IDE (IntelliJ, Eclipse, etc).
3. Execute a classe `Main` para ver a mágica do Polimorfismo e a Catraca Eletrônica em ação no console.
