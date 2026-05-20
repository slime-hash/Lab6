# Orders Management REST API

Spring Boot REST API for storing orders and their line items in PostgreSQL.

## Available endpoints

- `POST /api/orders` - create a new order
- `GET /api/orders` - list all saved orders
- `GET /api/orders/{id}` - fetch an order by identifier

## Example request

```json
{
  "orderNumber": "LAB-ORDER-001",
  "orderLineItemsList": [
    {
      "productName": "Notebook Stand",
      "price": 89.90,
      "quantity": 1
    },
    {
      "productName": "USB-C Hub",
      "price": 149.00,
      "quantity": 2
    }
  ]
}
```

## Project structure

- `controller` - REST endpoints
- `service` - order operations
- `mapper` - entity and DTO conversion
- `repository` - data access
- `model` / `dto` - persisted entities and API payloads

## Run with Docker Compose

If Docker Desktop is installed and running:

```bash
docker compose up --build
```

After startup:

- API: `http://localhost:8080`
- PostgreSQL: `localhost:5432`
- pgAdmin: `http://localhost:5050`
- database: `orders_db`
- username: `postgres`
- password: `postgres`
- pgAdmin login: `admin@example.com` / `admin`

Application settings are provided through `docker-compose.yml`.

### pgAdmin connection

Open `http://localhost:5050`, sign in, then add a server with these connection settings:

- Host: `postgres`
- Port: `5432`
- Maintenance DB: `orders_db`
- Username: `postgres`
- Password: `postgres`

### Stop containers

```bash
docker compose down
```

To remove the database volume too:

```bash
docker compose down -v
```
