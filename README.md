# Email Service com Spring Boot + AWS SES

Este projeto foi desenvolvido com o objetivo de estudar e praticar a construção de APIs REST utilizando **Spring Boot**, integrando com serviços externos — neste caso, o **Amazon Simple Email Service (SES)**.

---

## Objetivo

Criar uma API capaz de receber requisições HTTP para envio de emails, aplicando boas práticas de arquitetura e integração com serviços externos.

---

## Conceitos estudados

Durante o desenvolvimento deste projeto, foram praticados os seguintes conceitos:

* Criação de APIs REST com Spring Boot
* Injeção de dependência
* Configuração de Beans com Spring (`@Configuration`, `@Bean`)
* Arquitetura em camadas (Controller, Application, Core, Infra)
* Uso de interfaces para desacoplamento (Gateway pattern)
* Integração com serviços externos (AWS SES)
* Tratamento de exceções
* Uso do Maven para gerenciamento de dependências
* Consumo de APIs via HTTP (testes com Insomnia/HTTPie)

---

## Arquitetura do projeto

O projeto foi organizado em camadas para separar responsabilidades:

* **controllers** → Entrada HTTP (API REST)
* **application** → Orquestração do caso de uso
* **core** → Regras de negócio e contratos
* **adapters** → Interfaces (Gateways)
* **infra** → Implementações concretas (AWS SES)

---

## Fluxo da aplicação

1. Cliente envia requisição HTTP (POST `/api/email`)
2. Controller recebe os dados
3. Service executa o caso de uso
4. Gateway abstrai o envio
5. Implementação concreta envia email via AWS SES

---

## Tecnologias utilizadas

* Java 17
* Spring Boot
* Maven
* AWS SDK v2
* Amazon SES
* Insomnia / HTTPie (para testes)

---

## Endpoint

### Enviar email

**POST** `/api/email`

#### Body:

```json
{
  "to": "destinatario@email.com",
  "subject": "Assunto",
  "body": "Conteúdo do email"
}
```

#### Respostas:

* `200 OK` → Email enviado com sucesso
* `500 Internal Server Error` → Falha no envio

---

## Configuração de ambiente

Este projeto utiliza credenciais da AWS, que **não devem ser expostas no código**.

As configurações devem ser feitas via arquivo externo ou variáveis de ambiente.

Exemplo (`application.properties` local):

```properties
aws.access-key-id=SEU_ACCESS_KEY
aws.secret-access-key=SEU_SECRET_KEY
aws.region=us-east-1
aws.ses.from-email=seu-email-verificado@exemplo.com
```

---

## Segurança

* Nunca versionar credenciais no repositório
* Utilizar `.gitignore` para evitar envio de arquivos sensíveis
* Preferir variáveis de ambiente em ambientes reais

---

## 🧪 Observações sobre o AWS SES

* O email remetente precisa estar **verificado**
* Em contas sandbox, o destinatário também precisa estar verificado
* A verificação é específica por região

---

## 📚 Aprendizados principais

Este projeto permitiu entender na prática:

* Como estruturar uma aplicação backend
* Como desacoplar regras de negócio da infraestrutura
* Como integrar serviços externos de forma organizada
* Diferença entre erro de código e erro de serviço externo

---
<img width="809" height="244" alt="{EA00C169-FAD0-4A6F-8852-9DD52E9B5B2C}" src="https://github.com/user-attachments/assets/c307b153-905f-4e0b-9b3d-db557f9ac558" />

<img width="878" height="301" alt="{5A3B5F48-C831-4180-9119-039DFD3AD8A0}" src="https://github.com/user-attachments/assets/8e05c108-65fb-469a-8324-2a1da4260dae" />

