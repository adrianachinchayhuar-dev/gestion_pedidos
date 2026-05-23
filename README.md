# Sistema de gestión de pedidos

api rest segura desarrollada con spring boot para la gestión de clientes, categorías, productos y pedidos. el sistema permite registrar pedidos, calcular subtotales y totales, controlar stock automáticamente y restringir accesos mediante roles.

## Tecnologías utilizadas

- java 24
- spring boot 4
- spring web
- spring data jpa
- hibernate
- mysql
- spring security
- spring aop
- lombok
- postman
- xampp/phpmyadmin

## Funcionalidades principales

- Crud de clientes
- Crud de categorías
- Crud de productos
- Registro de pedidos
- Cálculo automático de subtotal
- Cálculo automático del total del pedido
- Disminución automática de stock
- Validaciones con jakarta validation
- Manejo global de excepciones
- Autenticación básica con spring security
- Control de acceso por roles
- Auditoría mediante aop

## Roles del sistema

| rol | permisos |
|---|---|
| role_admin | puede registrar, actualizar, eliminar y visualizar información |
| role_user | solo puede visualizar información |

## Usuarios iniciales

| usuario | contraseña | rol |
|---|---|---|
| admin | admin123 | role_admin |
| user | user123 | role_user |

las contraseñas se almacenan encriptadas con bcrypt.

## Base de datos

nombre de la base de datos:

```sql
CREATE DATABASE evaluacion_springboot_relaciones;
```

## Configuración del proyecto

Archivo application.properties:

```sql
spring.application.name=gestion-pedidos

spring.datasource.url=jdbc:mysql://localhost:3306/evaluacion_springboot_relaciones
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8081
```

## Estructura del proyecto

```sql
src/main/java/com/tecsup
├── aspect
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
├── service
│   └── impl
└── GestionPedidosApplication.java
```

## Endpoints principales

### Clientes

| método | endpoint | rol |
|--------|----------|---|
| get    | /clientes | user/admin |
| get    | /clientes/{id}  | user/admin |
| post   | /clientes | admin |
| put    | /clientes/{id}  | admin |
| delete | /clientes/{id} | admin |

### Categorías

| método | endpoint      | rol |
|--------|---------------|---|
| get    | /categorias   | user/admin |
| get    | /categorias | admin |
| post   | /categorias/{id}      | admin |
| put    | /categorias/{id}| admin |

### Productos

| método | endpoint | rol |
|--------|---------|---|
| get    | /productos | user/admin |
| get    | /productos/{id} | user/admin |
| post   | /productos | admin |
| put    | /productos/{id}| admin |
| delete | /productos/{id}| admin |

### Pedidos

| método | endpoint | rol |
|--------|----------|---|
| get    | /pedidos | user/admin |
| get    | //pedidos/{id}  | user/admin |
| post   | /pedidos | admin |
| put    | /pedidos/{id} | admin |

## Ejemplo de registro de pedido

```sql
{
  "clienteId": 1,
  "detalles": [
    {
      "productoId": 1,
      "cantidad": 2
    }
  ]
}
```

## Evidencias solicitadas
- Base de datos creada
- Tablas relacionadas
- Modelo relacional
- Crud de clientes
- Crud de productos
- Registro de pedidos
- Disminución automática de stock
- Validaciones funcionando
- Seguridad implementada
- Acceso denegado según roles
- Registro de auditoría
- Pruebas en postman o thunder client

## Ejecución del proyecto
1. Crear la base de datos en mysql.
2. Configurar usuario y contraseña en application.properties.
3. Ejecutar el proyecto desde intellij o con maven.
4. Probar los endpoints en postman usando basic auth.

```sql
mvn spring-boot:run
```
### Autora
Adriana Chinchayhuara