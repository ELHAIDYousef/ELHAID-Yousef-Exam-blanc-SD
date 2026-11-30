# ELHAID-Yousef-Exam-blanc-SD

Order management system built with microservices, CQRS and Event Sourcing (Axon Framework, Axon Server, MySQL, Kafka, Spring Cloud, Angular).

## Technical architecture

```mermaid
flowchart TD
  NG[Angular :4200] --> GW[Gateway :8888]
  NG --> KC[Keycloak :8080]
  GW --> CS[customer-service :8081<br/>commands + query]
  GW --> IS[inventory-service :8082<br/>commands + query]
  GW --> OS[order-service :8083<br/>commands + query]
  GW --> AS[analytics-service :8084<br/>Kafka Streams]
  OS -- OpenFeign --> CS
  OS -- OpenFeign --> IS
  CS <--> AX[Axon Server<br/>event store + buses]
  IS <--> AX
  OS <--> AX
  OS -- OrderEvent JSON --> KF[Kafka topic orders]
  KF --> AS
  CS --> DB1[(MySQL customers_db)]
  IS --> DB2[(MySQL inventory_db)]
  OS --> DB3[(MySQL orders_db)]
  EU[Eureka :8761] -.- GW
  CF[Config :9999] -.- GW
```

- Write side: Axon Server event store. Read side: MySQL projections, one database per service.
- Each service owns its commands, events and queries (no shared module).
- Cross-service checks (customer exists, product available, stock decrease) use OpenFeign.
- When an order is activated, order-service sends an `OrderEvent` to Kafka. analytics-service counts orders and sums totals per 5-second window.

## Global class diagram

```mermaid
classDiagram
  class Customer {
    +String id
    +String name
    +String address
    +String email
    +String phone
  }
  class Category {
    +String id
    +String name
    +String description
  }
  class Product {
    +String id
    +String name
    +double price
    +int stockQuantity
    +ProductState state
  }
  class Order {
    +String id
    +Date orderDate
    +Date deliveryDate
    +String deliveryAddress
    +OrderStatus status
  }
  class OrderLine {
    +String id
    +int quantity
    +double unitPrice
    +double discount
  }
  class ProductState {
    <<enumeration>>
    AVAILABLE
    OUT_OF_STOCK
    IN_PRODUCTION
    DISCONTINUED
  }
  class OrderStatus {
    <<enumeration>>
    CREATED
    ACTIVATED
    CANCELLED
    IN_PREPARATION
    SHIPPED
    DELIVERED
  }
  Category "1" --> "*" Product
  Customer "1" <-- "*" Order
  Order "1" *-- "*" OrderLine
  OrderLine "*" --> "1" Product
  Product --> ProductState
  Order --> OrderStatus
```

## Commands, events and queries

| Service | Command | Event | Rules |
|---|---|---|---|
| customer | CreateCustomerCommand | CustomerCreatedEvent | name and email required |
| customer | UpdateCustomerCommand | CustomerUpdatedEvent | name and email required |
| inventory | CreateCategoryCommand | CategoryCreatedEvent | name required |
| inventory | CreateProductCommand | ProductCreatedEvent | price > 0; AVAILABLE if stock > 0, else OUT_OF_STOCK |
| inventory | UpdateProductPriceCommand | ProductPriceUpdatedEvent | price > 0 |
| inventory | AddProductStockCommand | ProductStockAddedEvent | quantity > 0, not DISCONTINUED |
| inventory | RemoveProductStockCommand | ProductStockRemovedEvent | quantity > 0, stock never < 0, stock 0 gives OUT_OF_STOCK |
| inventory | UpdateProductStateCommand | ProductStateUpdatedEvent | |
| order | CreateOrderCommand | OrderCreatedEvent | customer must exist (Feign) |
| order | AddOrderLineCommand | OrderLineAddedEvent | order CREATED, product not DISCONTINUED |
| order | RemoveOrderLineCommand | OrderLineRemovedEvent | order CREATED |
| order | ActivateOrderCommand | OrderActivatedEvent | not empty, enough stock |
| order | UpdateOrderStatusCommand | OrderStatusUpdatedEvent | ACTIVATED, IN_PREPARATION, SHIPPED, DELIVERED; CREATED or ACTIVATED to CANCELLED |

Queries: GetAllCustomersQuery, GetCustomerByIdQuery, GetAllCategoriesQuery, GetAllProductsQuery, GetProductByIdQuery, GetProductsByCategoryQuery, GetAllOrdersQuery, GetOrderByIdQuery, GetOrdersByCustomerQuery, WatchOrderQuery.

Analytics: `OrderEvent(orderId, customerId, total, date)` on topic `orders`, aggregated per 5-second window and streamed on `/stats/orders`.

## Ports

| Component | Port |
|---|---|
| Angular | 4200 |
| Keycloak | 8080 |
| customer-service | 8081 |
| inventory-service | 8082 |
| order-service | 8083 |
| analytics-service | 8084 |
| discovery-service (Eureka) | 8761 |
| gateway-service | 8888 |
| config-service | 9999 |
| Axon Server UI / gRPC | 8024 / 8124 |
| Kafka / Zookeeper | 9092 / 2181 |
| MySQL / phpMyAdmin | 3306 / 8090 |

## Run everything with Docker

```bash
docker compose up -d --build
```

The first build is slow (Maven downloads). Wait until `docker compose ps` shows the services healthy, then open http://localhost:4200.

## Run locally (development)

1. Infrastructure: `docker compose up -d mysql phpmyadmin axon-server zookeeper kafka keycloak`
2. Start in this order, each with `./mvnw spring-boot:run` inside its folder: `discovery-service`, `config-service`, `customer-service`, `inventory-service`, `order-service`, `analytics-service`, `gateway-service`.
3. Frontend: `cd frontend-angular && npm install && npx ng serve`.

Configuration comes from the `config-repo/` folder of the GitHub repository, served by the config service (it works once the repository is pushed; the services start without it). The profile is `dev` by default (`PROFILE=prod` to change it).

## Users (Keycloak realm `exam-sd`)

| User | Password | Roles |
|---|---|---|
| admin | admin123 | ADMIN, USER |
| user1 | user123 | USER |

Keycloak admin console: http://localhost:8080 (admin / admin).

Access rules: `GET /query/**` needs USER or ADMIN. Customer and inventory commands need ADMIN. Creating an order, adding or removing lines and activating need USER or ADMIN. Changing an order status needs ADMIN.

## Main endpoints (through the gateway, http://localhost:8888)

| Method | Path | Purpose |
|---|---|---|
| POST | /commands/customers/create | create a customer |
| PUT | /commands/customers/update/{id} | update a customer |
| GET | /query/customers, /query/customers/{id} | read customers |
| POST | /commands/categories/create | create a category |
| POST | /commands/products/create | create a product |
| PUT | /commands/products/updatePrice/{id}, addStock/{id}, removeStock/{id}, updateState/{id} | change a product |
| GET | /query/categories, /query/products, /query/products/{id}, /query/products/category/{id} | read inventory |
| POST | /commands/orders/create | create an order |
| PUT | /commands/orders/addLine/{id}, activate/{id}, updateStatus/{id} | order actions |
| DELETE | /commands/orders/removeLine/{id}/{lineId} | remove a line |
| GET | /query/orders, /query/orders/{id}, /query/orders/customer/{id} | read orders |
| GET | /query/orders/watch/{id} | live order (SSE) |
| GET | /stats/orders | orders per 5 seconds (SSE) |
| GET | /commands/{customers,products,categories,orders}/events/{id} | events of one aggregate |

Each business service also has Swagger at `/swagger-ui.html` on its own port.
