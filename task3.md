# Задание C — Оформление заказов 

## Формулировка

Реализуйте оформление заказа из нескольких товаров.

### `POST /api/orders` — создание заказа

Принимает JSON:
```json
{
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ]
}
```

### Успешный ответ (201 Created)

```json
{
  "id": 1,
  "status": "CREATED",
  "items": [
    {
      "productId": 1,
      "productName": "iPhone 15",
      "quantity": 2,
      "pricePerUnit": 999.99,
      "totalPrice": 1999.98
    }
  ],
  "totalPrice": 2299.97,
  "createdAt": "2024-01-15T10:30:00"
}
```

### Ответ при нехватке товара (409 Conflict)

```json
{
  "error": "Insufficient stock",
  "items": [
    {
      "productId": 5,
      "productName": "Standing Desk",
      "requested": 10,
      "available": 3
    }
  ]
}
```

### `GET /api/orders/{id}` — получение заказа по ID

Возвращает информацию о заказе.

**Примечание:** Все `{id}` — это числовые идентификаторы (Long).

## Требования

1. **Атомарность:**
   - Если хотя бы одного товара не хватает — **ни один не списывается**
   - Все операции должны быть в одной транзакции

2. **Фиксация цены:**
   - Цена каждого товара фиксируется на момент оформления заказа (снэпшот)
   - В ответе возвращайте цену на момент заказа

3. **Валидация:**
   - Список items не должен быть пустым
   - quantity > 0 для каждого товара
   - Не должно быть дублей productId в одном заказе

4. **Детальная ошибка:**
   - При 409 возвращайте список всех товаров, которых не хватает
   - Для каждого укажите productId, название, запрошенное и доступное количество

5. **Миграции БД:**
   - Напишите миграции для таблиц `orders` и `order_items`

## Что нужно создать

Создайте необходимые файлы:
- Сущности `Order`, `OrderItem`, enum `OrderStatus`
- Репозитории `OrderRepository`, `OrderItemRepository`
- Сервис `OrderService` с реализацией
- Контроллер `OrderController`
- DTO для запроса и ответа
- Маппер для заказов
- Миграции БД

## Примеры использования

```bash
# Создание заказа
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      {"productId": 1, "quantity": 2},
      {"productId": 3, "quantity": 1}
    ]
  }'

# Получение заказа
curl http://localhost:8080/api/orders/1
