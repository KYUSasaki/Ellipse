# Ellipse

Sistema em português para RPG de mesa. A ideia é tirar a parte chata: montar fichas de personagem em minutos, em vez de horas, para sobrar tempo para jogar, desenvolver a história e passar itens entre personagens.

> **Status: em desenvolvimento.** Este é um projeto pessoal. A base de contas e as telas de acesso estão prontas; as funções de ficha e de mesa de sessão ainda estão no roteiro.

## O que já existe

- Cadastro de usuário, com validação de e-mail e de confirmação de senha.
- Verificação do e-mail por código de 6 dígitos enviado por e-mail.
- Login, redefinição e troca de senha.
- Senhas guardadas com hash BCrypt; consultas ao banco com `PreparedStatement`.
- Tela de mesas do mestre, listando as mesas do usuário.
- Interface desktop em Java Swing, com telas de carregamento e componentes próprios.

## Roteiro (ainda não implementado)

- [ ] Criador automático de fichas de personagem.
- [ ] Mesa para conduzir sessões e desenvolver a história.
- [ ] Transferência de itens entre personagens.

## Tecnologias

Java 21 · Swing (SwingX) · PostgreSQL · JDBC · jBCrypt · Jakarta Mail · Maven

## Como rodar

Requisitos: JDK 21, Maven e um PostgreSQL acessível.

1. Crie o banco e as tabelas com `schema.sql` (esquema inferido das consultas do código).
2. Copie `.env.example`, preencha com os seus valores e defina as variáveis no sistema ou na configuração de execução da sua IDE. O código lê `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASS`, `SMTP_USER` e `SMTP_PASS`.
3. Compile e execute:

```bash
mvn package
mvn exec:java -Dexec.mainClass=Manager.GerenciarClasses
```

Ou abra o projeto na IntelliJ e rode a classe `Manager.GerenciarClasses`.

## Segurança

Nenhuma credencial fica no repositório: banco e SMTP vêm de variáveis de ambiente, e o `.env` está no `.gitignore`. Para o e-mail, use uma senha de app do Google.

## Estrutura

- `Graphics/`: componentes visuais reutilizáveis (botões, caixas de texto, painéis).
- `Pages/`: telas (login, cadastro, código, mesas, redefinir e trocar senha).
- `Manager/`: regras de negócio, acesso ao banco, validações e envio de e-mail.
