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
