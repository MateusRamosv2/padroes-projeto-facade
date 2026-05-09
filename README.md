# Padrões de Projeto - Facade

---

## Estrutura do Projeto

- **Entidade Principal (Cliente):** `LoteDados` → Representa o pacote de dados que deseja entrar no Data Lake. O cliente não precisa conhecer as regras complexas de validação, ele apenas delega a verificação chamando a fachada.
- **A Fachada (Facade):** `LoteDadosFacade` → Centraliza e orquestra a comunicação com os subsistemas complexos. Possui um método estático que agrupa as verificações de todos os validadores, fornecendo uma resposta simples (booleana) para o cliente.
- **Classe Abstrata (Subsistema Base):** `Validador` → Define a estrutura comum para todos os setores de validação. Mantém o estado (lista de lotes pendentes) e a lógica de verificação base para evitar repetição de código nas subclasses.
- **Subsistemas Concretos (Singletons):** `QualidadeDados`, `SegurancaDados` e `GovernancaDados` → Herdam de `Validador` e implementam as instâncias únicas do sistema. Eles representam a complexidade que a fachada está ocultando e encapsulando.
- **Testes:** `LoteDadosTest` → Valida com JUnit se a fachada está respondendo corretamente de acordo com o estado interno de cada subsistema concreto, testando os cenários de sucesso (sem pendências) e falhas (pendências em áreas específicas).

---

## Diagrama de Classes

Abaixo está o diagrama de classes representando a estrutura da implementação. O grande destaque arquitetural é o baixo acoplamento garantido pelo `LoteDadosFacade`. Observe que não existem linhas (dependências) diretas conectando o `LoteDados` aos setores de `QualidadeDados`, `SegurancaDados` ou `GovernancaDados`. A fachada atua como um escudo, isolando o cliente da complexidade estrutural.

<img width="854" height="624" alt="Diagrama - Facade" src="https://github.com/user-attachments/assets/c1453c18-edb8-4255-8910-8afb84529a80" />
