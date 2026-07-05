#  Cadastro de Clientes
 
Sistema de cadastro de clientes desenvolvido em Java com interface gráfica via Swing, utilizando o padrão de projeto **DAO (Data Access Object)** para separação de responsabilidades.
 
---
 
##  Funcionalidades
 
-  Cadastrar novo cliente
-  Consultar cliente por CPF
-  Alterar dados de cliente existente
-  Excluir cliente
-  Listar todos os clientes cadastrados
---
 
##  Tecnologias Utilizadas
 
| Tecnologia | Versão |
|---|---|
| Java | 17 |
| javax.swing | (nativo do Java) |
| IntelliJ IDEA | Community |
 
---
 
##  Estrutura do Projeto
 
```
src/
└── br/
    └── com/
        └── fideles/
            ├── dao/
            │   ├── App.java            # Classe principal (main)
            │   ├── IClienteDAO.java    # Interface DAO
            │   └── ClienteMapDAO.java  # Implementação com HashMap
            └── domain/
                └── Cliente.java        # Entidade Cliente
```
 
---
 
##  Arquitetura
 
O projeto utiliza o padrão **DAO** para isolar a lógica de acesso a dados da lógica de negócio.
 
```
App.java  →  IClienteDAO  →  ClienteMapDAO
                                  ↓
                              HashMap<Long, Cliente>
```
 
- **`IClienteDAO`** — interface com os métodos de acesso a dados
- **`ClienteMapDAO`** — implementação que armazena os dados em memória usando `HashMap`
- **`Cliente`** — entidade que representa os dados do cliente
- **`App`** — ponto de entrada da aplicação com interface gráfica Swing
---
 
##  Como Executar
 
### Pré-requisitos
 
- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/)
### Passos
 
1. Clone o repositório
```bash
git clone https://github.com/matheusfideles-stack/CadastarCliente.git
```
 
2. Abra o projeto no IntelliJ IDEA
```
File → Open → selecione a pasta do projeto
```
 
3. Marque a pasta `src` como Sources Root
```
Botão direito em src → Mark Directory as → Sources Root
```
 
4. Execute a classe principal
```
Botão direito em App.java → Run 'App.main()'
```
 
---
 
## 👤 Dados do Cliente
 
| Campo | Tipo | Descrição |
|---|---|---|
| Nome | String | Nome completo |
| CPF | Long | Usado como chave única |
| Telefone | Long | Número de telefone |
| Endereço | String | Logradouro |
| Número | Integer | Número do endereço |
| Cidade | String | Cidade |
| Estado | String | Estado (UF) |
 
---
 
##  Exemplo de Uso
 
Ao cadastrar, os dados devem ser digitados separados por vírgula:
 
```
João Silva, 12345678900, 34991234567, Rua das Flores, 42, Uberaba, MG
```
 
---
 
 
##  Autor
 
Feito por **Matheus Fideles**
 
 
---
 
## 📜 Licença
 
Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
