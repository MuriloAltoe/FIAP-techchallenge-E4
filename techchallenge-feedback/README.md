
# 🎓 Tech Challenge - Fase 4  
## Plataforma de Feedback - FIAP Cloud Computing  

### 🧠 Objetivo  
Aplicação em **Java + Quarkus**, hospedada no **Google Cloud App Engine**, com **Cloud SQL**, **Cloud Functions** e **Cloud Scheduler**, permitindo que alunos enviem feedbacks e administradores recebam relatórios automáticos e alertas de urgência.

---

## ☁️ Arquitetura da Solução

```
Usuário
↓
App Engine (API Quarkus)
↓
Cloud SQL (PostgreSQL)
↓
┌──────────────────┐
│  Cloud Functions                      │
│  ├── notificarUrgente             │ → notifica admins se feedback é urgente
│  └── gerarRelatorioSemanal   │ → executada semanalmente via Scheduler
└──────────────────┘
```

**Serviços Google Cloud utilizados:**
| Serviço | Função |
|----------|--------|
| App Engine | Hospeda a API Quarkus |
| Cloud SQL (Postgres) | Armazena feedbacks |
| Cloud Functions | Executa lógicas serverless |
| Cloud Scheduler | Agenda relatório semanal |
| Cloud Logging | Registra logs e métricas |

---

## ⚙️ Configuração Local (Dev)
**Banco local:** H2 (memória)  
**Comando:**
```bash
./mvnw quarkus:dev
````

A aplicação ficará disponível em:
👉 [http://localhost:8080/feedback](http://localhost:8080/feedback)

---

## 🚀 Deploy na Nuvem (Prod)

### 1️⃣ Build do projeto

```bash
./mvnw clean package -Dquarkus.package.type=uber-jar
```

### 2️⃣ Deploy no App Engine

```bash
gcloud app deploy
```

### 3️⃣ Deploy das Cloud Functions

```bash
# Notificação de feedback urgente
gcloud functions deploy notificarUrgente \
  --runtime=nodejs20 \
  --trigger-http \
  --region=southamerica-east1 \
  --allow-unauthenticated

# Relatório semanal automático
gcloud functions deploy gerarRelatorioSemanal \
  --runtime=nodejs20 \
  --trigger-http \
  --region=southamerica-east1 \
  --allow-unauthenticated
```

### 4️⃣ Agendar a execução semanal (Cloud Scheduler)

```bash
gcloud scheduler jobs create http relatorio-semanal \
  --schedule="0 9 * * 1" \
  --uri="https://southamerica-east1-fiap-477223.cloudfunctions.net/gerarRelatorioSemanal" \
  --http-method=GET \
  --time-zone="America/Sao_Paulo"
```

---

## 🔐 Governança de Acesso

| Usuário | Senha      | Permissões                                      |
| ------- | ---------- | ----------------------------------------------- |
| `admin` | `admin123` | Pode acessar relatórios e feedbacks             |
| `aluno` | `aluno123` | Pode enviar feedback e consultar notas pessoais |

> **Autenticação:** HTTP Basic Auth

---

## 🧩 Endpoints Principais

| Método | Endpoint                              | Descrição                  | Autorização |
| ------ | ------------------------------------- | -------------------------- | ----------- |
| `POST` | `/feedback`                           | Envia novo feedback        | aluno/admin |
| `GET`  | `/feedback`                           | Lista todos os feedbacks   | admin       |
| `GET`  | `/feedback/relatorio/media`           | Média geral das notas      | admin       |
| `GET`  | `/feedback/relatorio/aluno/{idAluno}` | Média por aluno            | aluno/admin |
| `GET`  | `/feedback/relatorio/recorrente`      | Comentário mais recorrente | admin       |

---

## 🧾 Funções Serverless

### 🔔 `notificarUrgente`

* URL:
  `https://southamerica-east1-fiap-477223.cloudfunctions.net/notificarUrgente`
* Chamado automaticamente quando um feedback urgente é criado.

### 📊 `gerarRelatorioSemanal`

* URL:
  `https://southamerica-east1-fiap-477223.cloudfunctions.net/gerarRelatorioSemanal`
* Executado semanalmente via Cloud Scheduler (toda segunda às 09h).

---

## 📊 Monitoramento

Ativo via **Cloud Logging** e **Cloud Monitoring**:

* Logs das Cloud Functions visíveis em *Google Cloud Console → Operations → Logging*.
* Logs da API disponíveis em *App Engine → Logs*.

---

## 👨‍💻 Desenvolvido com

* **Java 17 + Quarkus 3.29**
* **Google Cloud App Engine**
* **Google Cloud SQL**
* **Google Cloud Functions**
* **Cloud Scheduler + Logging**