# Aggregazioni multiple

Applicazione web client-server che mostra le ore lavorate dagli impiegati sui progetti e permette di aggregarle
su uno o più campi (progetto, impiegato, data). L'ordine in cui vengono scelti i campi determina l'ordine di
colonne e righe del risultato.

## Struttura

```
apuglia-task/
├── backend/    Spring Boot 3 (Java 17) - API REST
└── frontend/   Vue 3 (Composition API) + Quasar - interfaccia web
```

## Avvio

**Backend** (porta 8090):

```bash
cd backend
./mvnw spring-boot:run
```

**Frontend** (porta 9000, in un altro terminale):

```bash
cd frontend
npm install
npm run dev
```

Poi aprire http://localhost:9000.

**Test del backend:**

```bash
cd backend
./mvnw test
```
