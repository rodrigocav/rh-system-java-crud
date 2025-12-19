# 🏢 Sistema de Gestão de RH - Java CRUD

Este é um sistema robusto de gerenciamento de recursos humanos desenvolvido em **Java**. O projeto utiliza os principais pilares da Programação Orientada a Objetos (POO) para gerenciar dados de colaboradores integrados a um banco de dados relacional.

## 🚀 Apresentação do Programa

O sistema foi desenhado para simular o cotidiano de um departamento de RH, oferecendo uma interface de linha de comando (CLI) intuitiva e segura. A aplicação permite o controle total do ciclo de vida do funcionário na empresa, desde o cadastro inicial até a manutenção de dados sensíveis e desligamentos.

### Diferenciais do Sistema:
- **Edição Inteligente:** Ao alterar um funcionário, o sistema exibe o dado atual. Basta pressionar `Enter` para manter a informação original ou digitar o novo valor para atualizar.
- **Cancelamento Flexível:** Em qualquer etapa de preenchimento de formulários, o usuário pode digitar `0` para cancelar a operação e retornar instantaneamente ao menu principal.
- **Validação de Dados:** Implementação de máscaras para CPF e tratamento de valores monetários (suporte a pontos e vírgulas).
- **Segurança de Exclusão:** Antes de remover qualquer registro, o sistema realiza uma busca completa e apresenta todos os parâmetros do funcionário para conferência visual do operador.



## 🔐 Controle de Acesso e Credenciais

O acesso é protegido por um sistema de níveis. Cada cargo visualiza um menu personalizado e possui permissões restritas no banco de dados:

| Cargo | Login | Senha | Permissões |
| :--- | :--- | :--- | :--- |
| **Gerente** | `admin.rh` | `MasterRh2024` | Acesso total (Cadastrar, Listar, Alterar, Excluir) |
| **Assistente** | `operador.rh` | `Rh@123` | Intermediário (Cadastrar e Listar) |
| **Estagiário** | `suporte.rh` | `rh2024` | Básico (Apenas Cadastrar) |



## 🛠️ Tecnologias e Arquitetura

O projeto segue o padrão **DAO (Data Access Object)**, garantindo que a lógica de negócio e o acesso aos dados fiquem separados, facilitando a manutenção.

* **Linguagem:** Java (JDK 17+)
* **Banco de Dados:** MySQL
* **Arquitetura:** DAO Pattern
* **Conectividade:** JDBC (Java Database Connectivity)



## 📂 Estrutura de Arquivos

Para facilitar a instalação e auditoria, o projeto está organizado da seguinte forma:
- `/src`: Código fonte Java dividido por pacotes (`model`, `dao`, `factory`).
- `/sql`: Pasta contendo os scripts de criação e configuração da tabela de funcionários.
- `/lib`: Driver de conexão JDBC.

## 👤 Autor

Desenvolvido por **Rodrigo de Oliveira Cavicchioli**.
Sinta-se à vontade para entrar em contato para sugestões ou melhorias!