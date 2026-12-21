# FinGuard — Financial Transaction Monitoring

A Java-based backend system for importing, processing, and
monitoring financial transactions, with a focus on data processing,
automation, and fraud detection.

## Features

- REST API for transaction management
- Transaction filtering, pagination, and sorting
- CSV data import
- Batch processing (1,000 records per batch)
- Duplicate prevention
- Import statistics and execution time tracking
- Data validation and exception handling
- Automated unit testing

## Tech Stack

- Java, Spring Boot
- Spring Data JPA, Hibernate
- PostgreSQL
- Apache Commons CSV
- Docker Compose
- Maven, Lombok
- JUnit 5, Mockito, MockMvc

## Dataset

The project uses the PaySim synthetic financial transaction dataset.

**Download dataset:** [Fraud Detection Dynamics](https://www.kaggle.com/datasets/rohit265/fraud-detection-dynamics-financial-transaction)

- Total transactions: 6,362,620
- Fraudulent transactions: 8,213
- Fraud rate: 0.129%
- Transaction types: CASH_IN, CASH_OUT, DEBIT, PAYMENT, TRANSFER

## Architecture

```mermaid
flowchart LR
    A[REST API] --> B[Service Layer]
    C[CSV Dataset] --> D[Import Service]
    D --> E[Mapper]
    E --> F[Repository]
    B --> F
    F --> G[(PostgreSQL)]
```

## REST API

Base URL: `http://localhost:8000/api/v1`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /transactions | Create transaction |
| GET | /transactions | Get all transactions |
| GET | /transactions/{id} | Get by ID |
| GET | /transactions/type | Filter by type |
| GET | /transactions/amount | Filter by amount |
| GET | /transactions/fraud | Filter by fraud status |
| GET | /transactions/fraud/count | Count by fraud status |
| POST | /import/csv | Import CSV data |

## Getting Started

1. Clone the repository.
2. Start PostgreSQL:

```bash
docker compose up -d
```

3. Download the dataset and place `transferDataSet.csv`
   in the project root.
4. Run the application:

```bash
./mvnw spring-boot:run
```

5. Import transactions:

```bash
curl -X POST \
"http://localhost:8000/api/v1/import/csv?limit=3500"
```

## Import Response Example

```json
{
    "filename": "./transferDataSet.csv",
    "totalRecords": 3500,
    "importedRecords": 1000,
    "failedRecords": 0,
    "skippedRecords": 2500,
    "durationMs": 1002,
    "status": "COMPLETED"
}
```

## Testing

Unit tests cover transaction mapping, service logic,
filtering, pagination, and exception handling.

```bash
./mvnw test
```


## Project Status

Under active development.