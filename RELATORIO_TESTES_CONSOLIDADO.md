
# Relatório Consolidado de Casos de Teste

Este documento detalha os casos de teste para as funcionalidades de entrada de dados do sistema, abrangendo os formulários de cadastro, login e exclusão.

---

## 1. Formulário: `AdminLogin.java`

Tela de login para o administrador do sistema.

### 1.1. Tabela de Particionamento de Equivalência

| Campo | Partição Válida | Partições Inválidas |
| :--- | :--- | :--- |
| **Name** | A string exata "popmam". | 1. String vazia.<br>2. Qualquer string diferente de "popmam". |
| **Password** | A string exata "popproject". | 1. String vazia.<br>2. Qualquer string diferente de "popproject". |

### 1.2. Análise de Valor Limite

Como os valores são fixos e exatos, a análise de valor limite tradicional não se aplica diretamente. Os testes se concentram na combinação correta e incorreta dos valores.

### 1.3. Conjunto Final de Casos de Teste

| ID | Descrição | Entradas | Passos | Saída Esperada |
| :--- | :--- | :--- | :--- | :--- |
| **CT-ADM-001** | **Sucesso:** Login com credenciais válidas. | **Nome:** "popmam"<br>**Senha:** "popproject" | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema redireciona para a tela de sucesso do administrador (`AdminSuccess`). |
| **CT-ADM-002** | **Falha:** Senha incorreta. | **Nome:** "popmam"<br>**Senha:** "senhaerrada" | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |
| **CT-ADM-003** | **Falha:** Nome de usuário incorreto. | **Nome:** "admin"<br>**Senha:** "popproject" | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |
| **CT-ADM-004** | **Falha:** Ambos os campos incorretos. | **Nome:** "admin"<br>**Senha:** "admin" | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |
| **CT-ADM-005** | **Falha:** Campos vazios. | **Nome:** ""<br>**Senha:** "" | 1. Deixar os campos vazios.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |

---

## 2. Formulário: `AccountantLogin.java`

Tela de login para contadores.

### 2.1. Tabela de Particionamento de Equivalência

| Campo | Partição Válida | Partições Inválidas |
| :--- | :--- | :--- |
| **Name** | Nome de um contador cadastrado no banco de dados. | 1. String vazia.<br>2. Nome de um contador não existente. |
| **Password** | Senha correspondente ao nome do contador informado. | 1. String vazia.<br>2. Senha que não corresponde ao nome do contador. |

### 2.2. Análise de Valor Limite

Não aplicável, pois a validação depende da existência e correspondência dos dados no banco.

### 2.3. Conjunto Final de Casos de Teste

| ID | Descrição | Entradas | Passos | Saída Esperada |
| :--- | :--- | :--- | :--- | :--- |
| **CT-ACC-L-001** | **Sucesso:** Login com credenciais válidas. | **Nome:** (Nome de contador válido)<br>**Senha:** (Senha correspondente) | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema redireciona para a tela de sucesso do contador (`AccountantSuccess`). |
| **CT-ACC-L-002** | **Falha:** Senha incorreta. | **Nome:** (Nome de contador válido)<br>**Senha:** "senhaerrada" | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |
| **CT-ACC-L-003** | **Falha:** Nome de usuário não cadastrado. | **Nome:** "naoexiste"<br>**Senha:** (Qualquer senha) | 1. Preencher os campos.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |
| **CT-ACC-L-004** | **Falha:** Campos vazios. | **Nome:** ""<br>**Senha:** "" | 1. Deixar os campos vazios.<br>2. Clicar em "Login". | O sistema exibe a mensagem "Sorry, Username or Password Error". |

---

## 3. Formulário: `AccountantForm.java`

Formulário para adicionar um novo contador.

### 3.1. Tabela de Particionamento de Equivalência

| Campo | Partição Válida | Partições Inválidas |
| :--- | :--- | :--- |
| **Name** | String com 3 a 50 caracteres alfabéticos. | 1. Vazio.<br>2. Menos de 3 caracteres.<br>3. Mais de 50 caracteres.<br>4. Contém números/símbolos. |
| **Password** | String com 8 a 20 caracteres (com complexidade). | 1. Vazio.<br>2. Menos de 8 caracteres.<br>3. Mais de 20 caracteres. |
| **Email** | Formato de e-mail válido (ex: `teste@dominio.com`). | 1. Vazio.<br>2. Formato inválido. |
| **Age** | Número inteiro entre 18 e 100. | 1. Vazio.<br>2. Não numérico.<br>3. Menor que 18.<br>4. Maior que 100. |
| **City** | String com 2 a 50 caracteres. | 1. Vazio.<br>2. Menos de 2 caracteres. |
| **Contact No** | String numérica com 10 ou 11 dígitos. | 1. Vazio.<br>2. Menos de 10 dígitos.<br>3. Mais de 11 dígitos.<br>4. Contém não numéricos. |

### 3.2. Análise de Valor Limite

| Campo | Valores Limite |
| :--- | :--- |
| **Name** | Comprimento: 2, 3, 50, 51. |
| **Password** | Comprimento: 7, 8, 20, 21. |
| **Age** | Valores: 17, 18, 100, 101. |
| **Contact No** | Comprimento: 9, 10, 11, 12. |

### 3.3. Conjunto Final de Casos de Teste

| ID | Descrição | Entradas | Passos | Saída Esperada |
| :--- | :--- | :--- | :--- | :--- |
| **CT-ACC-F-001** | **Sucesso:** Cadastrar com dados válidos. | **Nome:** "Carlos Silva", **Senha:** "Senha@123", **Email:** "carlos@teste.com", **Idade:** "30", **Cidade:** "São Paulo", **Contato:** "11987654321" | 1. Preencher todos os campos.<br>2. Clicar em "Add Accountant". | Mensagem "Accountant added successfully!". |
| **CT-ACC-F-002** | **Falha:** Nome com menos de 3 caracteres. | **Nome:** "Al", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Accountant". | Mensagem "Sorry, unable to save!". |
| **CT-ACC-F-003** | **Falha:** Idade menor que 18. | **Idade:** "17", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Accountant". | Mensagem "Sorry, unable to save!". |
| **CT-ACC-F-004** | **Falha:** Campo obrigatório vazio. | **Nome:** "", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Accountant". | Mensagem "Sorry, unable to save!". |

---

## 4. Formulário: `Userform.java`

Formulário para adicionar uma nova conta de usuário/aluno.

### 4.1. Tabela de Particionamento de Equivalência

| Campo | Partição Válida | Partições Inválidas |
| :--- | :--- | :--- |
| **Account Number** | String numérica única (ex: ID). | 1. Vazio.<br>2. Número já existente.<br>3. Contém não numéricos. |
| **Name** | String com 3 a 50 caracteres. | 1. Vazio.<br>2. Menos de 3 caracteres. |
| **Age** | Número inteiro entre 16 e 100. | 1. Vazio.<br>2. Não numérico.<br>3. Fora do intervalo. |
| **State of belonging** | String com 2 a 50 caracteres. | 1. Vazio.<br>2. Menos de 2 caracteres. |
| **Salary/Rank** | Valor numérico positivo. | 1. Vazio.<br>2. Valor negativo.<br>3. Não numérico. |

### 4.2. Análise de Valor Limite

| Campo | Valores Limite |
| :--- | :--- |
| **Name** | Comprimento: 2, 3, 50, 51. |
| **Age** | Valores: 15, 16, 100, 101. |
| **Salary/Rank** | Valores: -1, 0, 1. |

### 4.3. Conjunto Final de Casos de Teste

| ID | Descrição | Entradas | Passos | Saída Esperada |
| :--- | :--- | :--- | :--- | :--- |
| **CT-USR-001** | **Sucesso:** Cadastrar com dados válidos. | **No Conta:** "12345", **Nome:** "Beatriz Costa", **Idade:** "25", **Estado:** "Rio de Janeiro", **Salário:** "5000" | 1. Preencher todos os campos.<br>2. Clicar em "Add Account". | Mensagem "Account added successfully!". |
| **CT-USR-002** | **Falha:** Campo obrigatório vazio. | **Nome:** "", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Account". | Mensagem "Sorry, unable to save!". |
| **CT-USR-003** | **Falha:** Idade fora do limite. | **Idade:** "15", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Account". | Mensagem "Sorry, unable to save!". |
| **CT-USR-004** | **Falha:** Salário com valor não numérico. | **Salário:** "abc", **Outros:** Válidos. | 1. Preencher os campos.<br>2. Clicar em "Add Account". | O sistema deve tratar a exceção e exibir "Sorry, unable to save!". |

---

## 5. Formulário: `DeleteAccountant.java`

Formulário para excluir um contador.

### 5.1. Tabela de Particionamento de Equivalência

| Campo | Partição Válida | Partições Inválidas |
| :--- | :--- | :--- |
| **Enter name** | Nome de um contador existente no banco de dados. | 1. String vazia.<br>2. Nome de um contador que não existe. |

### 5.2. Análise de Valor Limite

Não aplicável. A validação depende da existência do dado no banco.

### 5.3. Conjunto Final de Casos de Teste

| ID | Descrição | Entradas | Passos | Saída Esperada |
| :--- | :--- | :--- | :--- | :--- |
| **CT-DEL-001** | **Sucesso:** Excluir contador existente. | **Nome:** (Nome de contador válido) | 1. Preencher o campo.<br>2. Clicar em "Delete". | Mensagem "Record deleted successfully!". |
| **CT-DEL-002** | **Falha:** Tentar excluir contador inexistente. | **Nome:** "naoexiste" | 1. Preencher o campo.<br>2. Clicar em "Delete". | Mensagem "Unable to delete given id!". |
| **CT-DEL-003** | **Falha:** Campo de nome vazio. | **Nome:** "" | 1. Deixar o campo vazio.<br>2. Clicar em "Delete". | Mensagem "Id can't be blank". |
