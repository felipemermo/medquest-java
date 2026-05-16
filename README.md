# MedQuest — Sistema Gamificado de Gestão de Equipes e Treinamentos em Saúde

Projeto desenvolvido para a UC **Programação de Soluções Computacionais**.

## Descrição

O MedQuest é um sistema educacional gamificado voltado para gestão de projetos, equipes, missões e tarefas na área da saúde.  
A proposta é auxiliar professores e alunos na organização de atividades educativas, permitindo acompanhar tarefas, progresso e pontuação.

## Tecnologias utilizadas

- Java
- Programação Orientada a Objetos
- Java Swing
- Arquitetura MVC simplificada
- Git e GitHub
- Banco de dados MySQL planejado em arquivo SQL

## Funcionalidades

- Cadastro de usuários
- Cadastro de projetos/missões
- Cadastro de tarefas
- Conclusão de tarefas
- Pontuação por tarefa concluída
- Relatório simples do sistema

## Estrutura do projeto

```txt
src/
 └── medquest/
     ├── app/
     ├── controller/
     ├── model/
     └── view/
database/
 └── schema.sql
```

## Como executar pelo terminal

Abra a pasta do projeto no terminal e execute:

```bash
javac -d out src/medquest/app/*.java src/medquest/model/*.java src/medquest/controller/*.java src/medquest/view/*.java
java -cp out medquest.app.MedQuestApp
```

## Como executar no VS Code

1. Abra a pasta `medquest-java` no VS Code.
2. Instale o **Extension Pack for Java**, se ainda não tiver.
3. Abra o arquivo `src/medquest/app/MedQuestApp.java`.
4. Clique em **Run**.

## Observação sobre banco de dados

O arquivo `database/schema.sql` contém uma sugestão de modelagem para implementação futura em MySQL.
Nesta versão inicial, os dados são armazenados em memória durante a execução do sistema.
