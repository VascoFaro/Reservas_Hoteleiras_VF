# Sistema de Reservas Hoteleiras (Java Console)

Projeto académico da UC **Fundamentos da Programação**: aplicação em consola para gestão de quartos, hóspedes, utilizadores e reservas, usando **apenas Java básico**, **arrays de tamanho fixo** e **persistência em CSV**.

---

## Requisitos Técnicos

- Java (recomendado: 17+; funciona também em versões mais recentes)
- Execução em consola (IntelliJ IDEA ou terminal)
- Sem bibliotecas externas
- Sem base de dados (apenas CSV)

---

## Estrutura do Projeto (visão geral)

- `Main.java` — ponto de entrada
- `model/` — entidades (Quarto, Hospede, Reserva, User)
- `repository/` — armazenamento em arrays + operações básicas
- `service/` — regras de negócio e validações
- `menu/` — menus de interação em consola (inclui autenticação)
- `io/` — leitura/escrita de CSV

---

## Ficheiros CSV (obrigatórios e recomendados)

O programa procura os CSV no **diretório de execução** (working directory), normalmente a raiz do projeto.

### 1) `quartos.csv` (obrigatório)
Define os quartos do hotel. Sem isto, não é possível listar/quebrar quartos.

**Formato:**
id,numero,capacidade,estaOcupado

**Exemplo:**
1,101,2,false
2,102,3,false
3,103,1,false


Notas:
- Pode ter cabeçalho ou não.
- Separador pode ser `,` ou `;` (o loader aceita ambos).
- `estaOcupado` é recalculado durante a execução com base nas reservas e na data atual, mas o campo existe no CSV por compatibilidade.

### 2) `hospedes.csv` (opcional)
Se não existir, o sistema cria hóspedes à medida que são criadas contas.

**Formato:**
id,nome,documento

**Exemplo:**
1,Vasco Faro,AB12345
2,Iara Margarida,CC98765


### 3) `reservas.csv` (opcional)
Se não existir, começa sem reservas.

**Formato:**
id,idQuarto,idHospede,numeroHospedes,dataInicio,dataFim,ativa

**Exemplo:**
1,1,1,2,2026-02-10,2026-02-12,true
2,2,2,1,2026-03-01,2026-03-03,false


### 4) `users.csv` (opcional, mas recomendado)
Guarda contas de utilizador (login).

**Formato:**
id,idHospede,email,password,isAdmin

**Exemplo:**
1,1,admin@hotel.pt,1234,true
2,2,vasco@email.com,pass123,false


Notas:
- Se `users.csv` não existir (ou estiver vazio), o sistema cria automaticamente um **admin padrão** ao arrancar.

---

## Como executar

### Opção A — IntelliJ IDEA
1. Abrir o projeto no IntelliJ
2. Confirmar que os CSV (`quartos.csv`, etc.) estão na **raiz** do projeto (pasta principal)
3. Executar `Main.java` (Run)

Se tiveres problemas com ficheiros não encontrados:
- corre e confirma o *working directory* em `Run/Debug Configurations`
- o ficheiro deve estar na pasta indicada pelo `System.getProperty("user.dir")`

### Opção B — Terminal
Na pasta do projeto:

```bash
javac Main.java
java Main

-----------//-------------------
# Login
Quando o programa inicia, aparece o menu:
- 1 Login
- 2 Criar conta (hóspede)
- 0 Sair

## Login como Admin (padrão)

Se ainda não existir admin no users.csv, o sistema cria um automaticamente.

Credenciais padrão:

- Email: admin@hotel.pt

- Password: 1234

O admin tem acesso a:

- Quartos: listar todos, livres, ocupados, detalhes e reservas do quarto

- Hóspedes: listar, procurar, criar, editar

- Reservas: criar por documento, listar, editar, cancelar

- Utilizadores: listar utilizadores e listar utilizadores com reservas presentes/futuras

## Criar Conta (Hóspede)

No menu inicial:

escolher 2
- Criar conta (hóspede)

preencher:

- Nome

- Documento (único)

- Email (único)

- Password

O sistema:

- cria (ou reutiliza) o registo de hóspede pelo documento

- cria a conta de utilizador em users.csv

- a conta fica pronta para login

Depois:

- voltar ao menu inicial e fazer login com email/password.

# Reservas (regras importantes)
## Regras aplicadas pelo sistema

- O número de hóspedes deve ser entre 1 e a capacidade do quarto

- Datas no formato YYYY-MM-DD

- dataInicio <= dataFim

- Não permite sobreposição de reservas ativas no mesmo quarto

- O sistema escolhe automaticamente o menor quarto possível que sirva o nº de hóspedes e esteja disponível

- Cancelamento é lógico (ativa = false)

## Como um hóspede cria reserva

Depois do login como hóspede:

ir a Reservas

escolher Criar minha reserva

inserir:

- Número de hóspedes

- Data início

- Data fim

O hóspede não precisa de inserir documento, porque o sistema já conhece o idHospede associado à conta.

## Como o admin cria reserva

Depois do login como admin:

1. ir a Reservas

2. escolher Criar reserva (por documento do hóspede)

3. inserir:

- Documento do hóspede

- Número de hóspedes

- Data início

- Data fim

## Guardar dados (persistência)

Ao terminar o programa (opção de sair/logout e depois sair), o sistema grava automaticamente:

- hospedes.csv

- reservas.csv

- users.csv

Os quartos não são criados durante execução (são definidos pelo quartos.csv).

## Limites do Sistema (arrays fixos)

Valores típicos configurados:

- Quartos: até 200

- Hóspedes: até 1000

- Reservas: até 1000

- Utilizadores: até 1000

Se os limites forem atingidos, o sistema devolve mensagem de erro.

## Notas finais

- Passwords são guardadas em texto simples (aceitável no contexto académico de FP).

- Não existe base de dados; tudo é feito por CSV + arrays.

- O sistema foi feito para ser legível e modular, com separação por responsabilidades.
