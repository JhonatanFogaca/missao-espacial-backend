# 🚀 Missão Espacial

Projeto escolar de aplicação web fullstack com tema espacial. O backend é uma API REST em Java com Spring Boot, que se integra às APIs públicas da NASA. O frontend será desenvolvido em React + TypeScript + TailwindCSS.

---

## 📋 Sobre o Projeto

O sistema simula o controle de uma missão espacial, permitindo cadastrar foguetes e satélites, realizar lançamentos, monitorar o status da missão e exibir dados reais da NASA como a imagem astronômica do dia (APOD) e informações de satélites em órbita via Satellite Situation Center (SSC).

---

## 🛠️ Tecnologias

### Backend
- Java 21
- Spring Boot 3.4.5
- Lombok
- Maven

### Frontend *(em desenvolvimento)*
- React + TypeScript
- TailwindCSS
- Vite

### APIs Externas
- [NASA APOD](https://api.nasa.gov) — Astronomy Picture of the Day
- [NASA SSC](https://sscweb.gsfc.nasa.gov) — Satellite Situation Center

---

## 📁 Estrutura do Projeto

```
src/main/java/com/missaoespacial/
│
├── MissaoespacialApplication.java   ← ponto de entrada da aplicação
│
├── model/
│   ├── Foguete.java
│   ├── Satelite.java
│   ├── CC.java                      ← Centro de Comando
│   └── MissaoEspacial.java
│
├── dto/
│   ├── FogueteRequest.java
│   ├── SateliteRequest.java
│   ├── MissaoRequest.java
│   └── MensagemRequest.java
│
├── service/
│   ├── FogueteService.java
│   ├── SateliteService.java
│   └── MissaoService.java
│
├── controller/
│   ├── FogueteController.java
│   ├── SateliteController.java
│   ├── MissaoController.java
│   └── NasaController.java
│
├── client/
│   ├── NasaApodClient.java
│   └── NasaSscClient.java
│
└── config/
    └── AppConfig.java
```

---

## ⚙️ Como Rodar o Backend

### Pré-requisitos
- Java 21+
- Maven

### Configuração

Antes de rodar, abra o arquivo `src/main/resources/application.properties` e substitua a chave da NASA:

```properties
spring.application.name=missaoespacial
server.port=8080
nasa.api.key=SUA_CHAVE_AQUI
```

> Obtenha sua chave gratuita em [api.nasa.gov](https://api.nasa.gov). Enquanto não tiver a chave, `DEMO_KEY` funciona com limite reduzido de requisições.

### Iniciando

```bash
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

---

## 🌐 Endpoints da API

### Foguetes

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/api/foguetes` | Lista todos os foguetes |
| `POST` | `/api/foguetes` | Cadastra um novo foguete |
| `POST` | `/api/foguetes/{nome}/abastecer` | Abastece um foguete |

**Exemplo de body para cadastrar foguete:**
```json
{
  "nome": "Falcon Cascavel",
  "combustivelRestante": 80,
  "cargaMaxima": 20000
}
```

---

### Satélites

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/api/satelites` | Lista todos os satélites |
| `POST` | `/api/satelites` | Cadastra um novo satélite |
| `POST` | `/api/satelites/{nome}/paineis` | Ativa os painéis solares |
| `POST` | `/api/satelites/{nome}/abrir` | Abre o satélite |
| `POST` | `/api/satelites/{nome}/mensagem` | Envia dados do satélite |

**Exemplo de body para cadastrar satélite:**
```json
{
  "nome": "Sentinel-1",
  "massa": 850,
  "orbitaAlvo": "LEO"
}
```

---

### Missão

| Método | URL | Descrição |
|--------|-----|-----------|
| `POST` | `/api/missao/lancar` | Lança um foguete com um satélite |
| `GET` | `/api/missao/status` | Retorna o status geral da missão |

**Exemplo de body para lançar:**
```json
{
  "nomeFoguete": "Falcon Cascavel",
  "nomeSatelite": "Sentinel-1"
}
```

---

### NASA

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/api/nasa/apod` | Imagem astronômica do dia |
| `GET` | `/api/nasa/ssc/satelites` | Satélites reais da NASA (SSC) |
| `GET` | `/api/nasa/ssc/satelites/{id}/localizacao` | Localização de um satélite |

---

## 🏗️ Arquitetura em Camadas

O projeto segue o padrão de arquitetura em camadas do Spring Boot:

| Camada | Responsabilidade |
|--------|-----------------|
| **Controller** | Recebe e responde às requisições HTTP |
| **Service** | Contém as regras de negócio |
| **Model** | Representa as entidades do sistema |
| **DTO** | Define o formato dos dados que entram e saem da API |
| **Client** | Realiza chamadas às APIs externas (NASA) |
| **Config** | Configurações gerais (CORS, RestTemplate) |

---

## 🔧 Histórico de Correções

### Bugs corrigidos nas classes originais

**`Foguete.java`**
- Construtor `foguete()` renomeado para `Foguete()` (Java é case-sensitive)
- Campo `sateliteCarregado` declarado — estava sendo usado mas nunca definido
- `package` adicionado

**`Satelite.java`**
- String `"Aberto - Em funcionamento!"` padronizada (removido o `!` para bater com a comparação em `EnviarDados`)
- Operador `||` corrigido para `&&` no método `EnviarDados()`
- `printf` com `".1f%%"` corrigido para `"%.1f%%"`
- `package` adicionado

**`CC.java`** e **`MissaoEspacial.java`**
- `package` adicionado em ambas

**`pom.xml`**
- Versão do Spring Boot corrigida de `4.0.6` para `3.4.5`
- Dependência `spring-boot-starter-webmvc` substituída por `spring-boot-starter-web`

---

## 📌 Próximos Passos

- [ ] Testes unitários com JUnit 5 e Mockito
- [ ] Desenvolvimento do frontend (React + TypeScript + TailwindCSS)
- [ ] Integração completa frontend ↔ backend