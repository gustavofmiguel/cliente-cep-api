# 💻 Padrões de projeto com Spring Boot

Projeto Spring Boot aplicando padrões de projeto **Singleton**, **Strategy** e **Facade** com integração à API ViaCEP via OpenFeign para gerenciamento de clientes e endereços.

</div>

---

## 📌 Sobre o Projeto

Este projeto foi desenvolvido como parte do bootcamp da **DIO (Digital Innovation One)** e tem como objetivo aplicar na prática os principais **padrões de projeto (Design Patterns)** no ecossistema Spring Boot.

A aplicação expõe uma API REST para cadastro de clientes, consultando automaticamente os dados de endereço a partir do **CEP informado** via integração com a [API ViaCEP](https://viacep.com.br/).

---

## 🎯 Padrões de Projeto Aplicados

| Padrão | Onde é aplicado |
|--------|----------------|
| **Singleton** | Gerenciamento de beans pelo container Spring (`@Service`, `@Repository`) |
| **Strategy** | Interface `ClienteService` com implementação em `ClienteServiceImpl` |
| **Facade** | `ClienteServiceImpl` orquestra repositórios JPA e a API externa (ViaCEP) em um único ponto |

---

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 4.0.6**
- **Spring Data JPA** — persistência com repositórios
- **Spring Cloud OpenFeign** — cliente HTTP declarativo para a API ViaCEP
- **H2 Database** — banco em memória para desenvolvimento
- **SpringDoc OpenAPI** — documentação automática via Swagger UI

---

## ⚙️ Como executar

### Pré-requisitos

- Java 21+
- Maven 3.8+

### Rodando o projeto

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/lab-padroes-projeto-spring.git

# Entre na pasta
cd lab-padroes-projeto-spring

# Execute
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

A documentação Swagger estará disponível em:
```
http://localhost:8080/swagger-ui.html
```

---

## 📡 Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/clientes` | Lista todos os clientes |
| `GET` | `/clientes/{id}` | Busca cliente por ID |
| `POST` | `/clientes` | Cadastra novo cliente |
| `PUT` | `/clientes/{id}` | Atualiza cliente existente |
| `DELETE` | `/clientes/{id}` | Remove um cliente |

### Exemplo de requisição — `POST /clientes`

```json
{
  "nome": "Gustavo",
  "endereco": {
    "cep": "13848000"
  }
}
```

### Resposta

```json
{
  "id": 1,
  "nome": "Gustavo",
  "endereco": {
    "cep": "13848-000",
    "logradouro": "Rua Example",
    "bairro": "Centro",
    "localidade": "Mogi Guaçu",
    "uf": "SP",
    "ibge": "3530706",
    "ddd": "19"
  }
}
```

> O endereço é preenchido automaticamente pelo CEP via **ViaCEP**. Se o endereço já estiver na base, não é feita uma nova consulta à API externa.

---

## 🗂️ Estrutura do Projeto

```
src/main/java/dio/gustavo/padroes_projeto_spring/
│
├── controller/
│   └── ClienteRestController.java   # Camada REST
│
├── model/
│   ├── Cliente.java                 # Entidade Cliente
│   ├── ClienteRepository.java       # Repository JPA
│   ├── Endereco.java                # Entidade Endereço
│   └── EnderecoRepository.java      # Repository JPA
│
├── service/
│   ├── ClienteService.java          # Interface (Strategy)
│   ├── ViaCepService.java           # Feign Client (ViaCEP)
│   └── impl/
│       └── ClienteServiceImpl.java  # Implementação (Facade + Singleton)
│
└── Application.java                 # Entry point
```
