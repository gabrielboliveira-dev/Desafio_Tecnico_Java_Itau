# Desafio Técnico: Gestão de Limites de Crédito (Itaú)

## Contexto

Este projeto é uma API RESTful focada na avaliação de perfil de clientes para concessão de crédito. O sistema deve receber o ID de um cliente, analisar sua renda e score de crédito, e calcular um limite pré-aprovado baseado em políticas de risco.

## 🚀 Requisitos Funcionais

1.  **Solicitar Análise de Crédito (`POST /credit-analysis/{customerId}`):**
    * O sistema busca o cliente no banco de dados.
    * Baseado no **Score de Crédito** (0-1000), seleciona uma **Política de Crédito**.
    * Baseado na **Renda Mensal**, aplica a política para calcular o limite.
    * Persiste o novo limite e retorna o resultado.

2.  **Políticas de Risco (Regras de Negócio):**
    * **Baixo Risco (Score > 800):** Limite = 200% da Renda.
    * **Médio Risco (Score 500-800):** Limite = 100% da Renda.
    * **Alto Risco (Score < 500):** Limite = 0 (Negado) ou 20% da Renda.

## 🛠️ Tecnologias Utilizadas

* **Java 17** / **Spring Boot 3**
* **Spring Data JPA** / **H2 Database**
* **Design Patterns:** Strategy & Factory (para isolar as regras de cálculo).
* **BigDecimal:** Para cálculos financeiros precisos.

## 🎯 Objetivos de Aprendizado (Clean Code)

* **Strategy Pattern:** Substituir condicionais complexos (`if-else` aninhados) por classes de estratégia polimórficas.
* **Domain Services:** Encapsular a lógica de seleção de política fora do Controller.
* **Imutabilidade:** Tratamento de valores monetários.
