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

## API

`GET /api/activities?groupBy=project,employee`

- `groupBy` (facoltativo): campi di aggregazione separati da virgola, nell'ordine desiderato.
  Valori ammessi: `project`, `employee`, `date`. Senza `groupBy` le attività vengono restituite senza aggregazione.
- Un valore non valido restituisce `400 Bad Request`.

Esempio di risposta:

```json
{
  "columns": ["project", "hours"],
  "rows": [
    { "project": { "id": 1, "name": "Mars Rover" }, "hours": 11 },
    { "project": { "id": 2, "name": "Manhattan" }, "hours": 9 }
  ]
}
```

## Scelte implementative

- **Database simulato:** come consentito dalla traccia, le attività sono una variabile in memoria
  (`ActivitiesData.ACTIVITIES`), usata direttamente dal service.
- **Aggregazione** (`ActivitiesServiceImpl`): le attività vengono raggruppate per il primo campo scelto, poi, dentro
  ogni gruppo, per il secondo, e così via; le ore vengono sommate. I gruppi mantengono l'ordine di prima apparizione
  nei dati, come negli esempi della traccia.
- **Date:** le date arrivano in UTC (es. `2021-08-26T22:00:00.000Z`). Il giorno viene calcolato nel fuso
  `Europe/Rome` (configurabile in `application.yaml`), per cui quella attività appartiene al 27 agosto 2021.
- **Frontend:** la pagina mostra all'avvio i dati non aggregati. Ogni clic su un campo lo aggiunge in coda alla
  selezione (o lo rimuove) e il risultato viene richiesto di nuovo al backend.
