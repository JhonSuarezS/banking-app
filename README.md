# 🏦 Prueba Técnica Backend Java – Banking App

## 👤 Autor
**Ing. Jhon Alexander Suárez Sepulveda**  
**Fecha:** 23 de octubre de 2025  
**Nivel:** Junior / Semi-Senior

---

## 🧩 Descripción del Proyecto
Este proyecto implementa una API REST desarrollada con **Spring Boot 3.5.6** para la gestión de **clientes, cuentas y movimientos bancarios**, cumpliendo los requerimientos de la prueba técnica.

El sistema permite:
- Crear y administrar clientes y cuentas.
- Registrar movimientos (depósitos/retiros).
- Actualizar automáticamente los saldos.
- Generar reportes por rango de fechas.
- Realizar pruebas unitarias e integradas.

---

## ⚙️ Tecnologías Utilizadas

| Componente | Tecnología |
|-------------|-------------|
| Lenguaje | Java 21 |
| Framework | Spring Boot 3.5.6 |
| Persistencia | JPA / Hibernate |
| Base de datos principal | MySQL |
| Base de datos de pruebas | H2 (en memoria) |
| Testing | JUnit 5 |
| Build Tool | Maven |
| Lombok | Eliminación de boilerplate |
| IDE recomendado | IntelliJ IDEA / Eclipse |

---

## 📁 Estructura del Proyecto

```
banking-app
 ┣ src
 ┃ ┣ main/java/com/example/banking_app
 ┃ ┃ ┣ entity/        → Clases JPA (Persona, Cliente, Cuenta, Movimiento)
 ┃ ┃ ┣ repository/    → Interfaces JPARepository
 ┃ ┃ ┣ service/       → Lógica de negocio
 ┃ ┃ ┣ controller/    → Endpoints REST
 ┃ ┃ ┣ exception/     → Manejo de excepciones
 ┃ ┃ ┗ BankingAppApplication.java
 ┃ ┗ resources/
 ┃    ┗ application.properties → Configuración MySQL
 ┣ test/java/com/example/banking_app
 ┃ ┣ entity/ClienteTest.java → Prueba unitaria
 ┃ ┗ service/MovimientoServiceTest.java → Prueba de integración
 ┗ pom.xml
```

---

## 📡 Endpoints Principales

| Método | Endpoint | Descripción |
|--------|-----------|--------------|
| `POST` | `/api/clientes` | Crear un cliente |
| `GET` | `/api/clientes` | Listar todos los clientes |
| `POST` | `/api/cuentas` | Crear una cuenta bancaria |
| `GET` | `/api/cuentas` | Listar todas las cuentas |
| `POST` | `/api/movimientos` | Registrar depósito o retiro |
| `GET` | `/api/movimientos` | Consultar movimientos |
| `GET` | `/api/reportes` | Generar reporte de movimientos por fecha |

---

## 🧪 Ejemplo de Uso (Postman)

### 1️⃣ Crear Cliente
**POST** `/api/clientes`
```json
{
  "nombre": "José Rojas",
  "genero": "Masculino",
  "edad": 30,
  "identificacion": "123456",
  "direccion": "Cra 9 # 17 -34",
  "telefono": "098254785",
  "clienteId": "CLI001",
  "contrasena": "1234",
  "estado": true
}
```

### 2️⃣ Crear Cuenta
**POST** `/api/cuentas`
```json
{
  "numeroCuenta": "999999",
  "tipoCuenta": "Ahorro",
  "saldoInicial": 1500.00,
  "estado": true,
  "cliente": { "id": 1 }
}
```

### 3️⃣ Registrar Movimiento
**POST** `/api/movimientos`
```json
{
  "fecha": "2025-10-23T10:30:00",
  "tipoMovimiento": "DEPOSITO",
  "valor": 200.00,
  "cuenta": { "id": 1 }
}
```

---

## 🧰 Configuración del Proyecto

### 📦 Base de Datos MySQL
Crea la base de datos:
```sql
CREATE DATABASE bankingdb;
```

Configura el archivo `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankingdb
spring.datasource.username=root
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Ejecución del Proyecto

### Con Maven:
```bash
mvn spring-boot:run
```

### O desde el IDE:
Ejecuta la clase `BankingAppApplication.java`

---

## 🧪 Pruebas Incluidas

| Tipo | Archivo | Descripción | Resultado |
|------|----------|--------------|------------|
| Unit Test | `ClienteTest.java` | Verifica la creación y valores del cliente | ✅ Passed |
| Integration Test | `MovimientoServiceTest.java` | Prueba el flujo de movimientos y actualización de saldo con H2 | ✅ Passed |

---

## 🧾 Evidencia de Pruebas

```
drop table if exists clientes cascade
drop table if exists cuentas cascade
drop table if exists movimientos cascade
Process finished with exit code 0
```

---

## 🧱 Próximas Mejoras
- Implementar autenticación con Spring Security.
- Dockerización del servicio.
- Exportación de reportes en PDF o Excel.

---

## 📨 Entregables

- **Repositorio GitHub:**  
  [https://github.com/JhonSuarezS/banking-app](https://github.com/JhonSuarezS/banking-app)

- **Archivo Postman:**  
  [`banking_app_postman_collection.json`](./banking_app_postman_collection.json)


## 📄 Licencia
Proyecto creado con fines educativos como parte de una prueba técnica de backend Java.
