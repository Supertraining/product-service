# Product Service

API local para crear productos y consultar los asociados a un cliente. Cada producto guarda un `customerId`. La demo crea el cliente primero y usa el ID devuelto.

Con Java 21, Config Server y Eureka activos, ejecutá:

```powershell
./mvnw.cmd spring-boot:run
```

## API de productos

Abrí [Swagger UI](http://127.0.0.1:8082/swagger-ui/index.html) con el servicio en marcha. La [especificación OpenAPI en JSON](http://127.0.0.1:8082/v3/api-docs) documenta los cuerpos y respuestas. Para el alta, usá un ID de cliente creado en `customer-service`.

| Endpoint | Respuestas |
| --- | --- |
| `POST /products` | `201` con el producto o `400` por entrada inválida |
| `GET /products/customer/{customerId}` | `200` con la lista, incluso `[]`, o `400` por ID inválido |

```powershell
$body = @{ name = 'Caja de ahorro'; customerId = 1 } | ConvertTo-Json
Invoke-RestMethod http://127.0.0.1:8082/products -Method Post -ContentType application/json -Body $body
Invoke-RestMethod http://127.0.0.1:8082/products/customer/1
```

Respuesta de ejemplo al crear el producto:

```json
{"id":1,"name":"Caja de ahorro","customerId":1}
```

H2 en memoria es la opción predeterminada. Para MySQL, creá la base local `tp_products` y una cuenta con permisos en ese esquema. En la terminal de este servicio configurá `PRODUCT_DB_URL` (por ejemplo, `jdbc:mysql://127.0.0.1:3306/tp_products`), `PRODUCT_DB_USERNAME` y `PRODUCT_DB_PASSWORD`. Iniciá con `./mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=mysql'`.

`./mvnw.cmd clean verify` ejecuta las pruebas de servicio, JPA y HTTP con los demás servicios y MySQL detenidos.
