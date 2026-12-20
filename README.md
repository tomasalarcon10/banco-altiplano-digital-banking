# Banco Altiplano: a complete digital bank (mobile app, virtual branch and back-office)

Banco Altiplano is a fictional mid-sized Colombian bank (1.2 million clients, 80 branches) whose app rated 2.1 stars because every product lived in a different system. This platform puts everything a client does at a branch into one web app: balances and pockets, movements with the 4x1000 tax, Bre-B instant transfers by key, bill payments, cards with statements, loans with payment plans and credit-bureau checks, CDTs and mutual funds, certificates, and a back-office console for advisors. All money is in COP.

![Home](docs/screenshots/home.png)

Demo video: `docs/demo.mp4`.

## What it does

7 modules, 24 entities, 16 business rules (B1-B16) and 11 entities with calculated values:

- **Clients and security**: Cliente, Dispositivo, Sesion.
- **Accounts and pockets**: Cuenta, Bolsillo, Movimiento.
- **Transfers, Bre-B and payments**: Transferencia, Comprobante, LlaveBreB, Destinatario, PagoFactura, Recarga.
- **Cards**: Tarjeta, Compra, CuotaCompra.
- **Loans**: Credito, CuotaCredito, PagoCuota.
- **Investments and certificates**: ParticipacionFondo, MovimientoFondo, Cdt, Certificado.
- **Service desk (back-office)**: Solicitud, NotaSeguimiento.

Simulated external services (deterministic, so the project runs offline):

- `breb`: Bre-B directory: given a key, returns the masked holder name and destination bank.
- `centrales-riesgo`: Credit bureau: given an ID number, returns the score and reported obligations.

Every record has a PDF sheet (OpenPDF), every change is written to an audit log, and every screen supports search and filters.

![List](docs/screenshots/list.png)

![Detail](docs/screenshots/detail.png)

## Architecture

```
frontend/  Angular 20, standalone components, Signals, httpResource + HttpClient, reactive forms,
           hash router with a 404 page, notice interceptor, Bootstrap 5 with custom styles
backend/   Java 21, Spring Boot 3.5, layered: Entity -> Repository -> Service (+ BusinessRules) -> DTO (ModelMapper) -> REST Controller
           JPA with H2 in development and a PostgreSQL profile, data.sql seed data in COP,
           Spanish error messages (messages_es.properties), OpenPDF reports
docs/      user stories, UML class diagram, business rules B1-B16, API reference, releases R1-R9, DAKI retrospective
postman/   API collection run by Newman in CI
```

Design decisions:

- **Money is `BigDecimal`**, never `double`, in entities, DTOs and rules.
- **Every write is `@Transactional`** and every entity has a `@Version` column (optimistic locking), so two users editing the same record get a clear 409 instead of a silent overwrite.
- **Business rules live in one place** (`BusinessRules.java`), each with a code that maps to a Spanish message, so the API, the tests and the wiki speak the same language.
- **The frontend is metadata-driven**: one list, detail and form component render every entity from `meta.ts`, so a new attribute is one line instead of a new screen.

## Quality

- JUnit: 11 tests (every endpoint, PDF and calculation; enumerated values; optimistic locking; business rules).
- Postman collection with tests, run by Newman in GitHub Actions.
- Vitest unit tests for the frontend logic and Playwright end-to-end tests on the demo build.
- GitHub Actions CI (`.github/workflows/ci.yml`) and a SonarQube configuration (`sonar-project.properties`).

## Run it

```bash
# backend (http://localhost:8080/api, H2 console at /h2-console)
cd backend && mvn spring-boot:run
# frontend (http://localhost:4200)
cd frontend && npm install && npm start
# frontend alone with the bundled seed data
cd frontend && npm run build:demo
```

## Development process and use of AI

I wrote the client brief (modules, entities, attributes, calculated values and business rules) and decided the architecture, applying what I learned in the Modern Software Engineering course (ISIS2211, Universidad de los Andes). I built the project with Claude (Anthropic) as a coding assistant: it helped me write a small generator that turns the specification into the layered Spring Boot code, the metadata-driven Angular screens, the seed data, the documentation and the tests, and helped write the business rules and this README. The rules, the tests and the screens were reviewed and run by me.
