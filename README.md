# Entregable #3 — REST Assured + JUnit
- El header `x-api-key` se inyecta desde `BaseApiTest` usando `-DapiKey`. Default: `reqres-free-v1`.

Proyecto Maven listo para correr pruebas de API sobre **Reqres** con **REST Assured + JUnit 5**.

## Requisitos
- Java 11+
- Maven 3.8+
- conexión a Internet (llama a https://reqres.in)

## Cómo ejecutar
Desde la carpeta del proyecto:
```bash
mvn -q test
```

Variables opcionales (puedes sobrescribir en runtime):
```bash
mvn -q -DbaseUrl=https://reqres.in -DapiKey=reqres-free-v1 test
```

## Suites incluidas
- `UsersApiTest`: GET list, GET by id, 404, POST 201, PUT 200, PATCH 200, DELETE 204.
- `AuthApiTest`: register/login éxito (200) y errores 400.
- `ApiKeyBehaviorTest`: 
  - **Real**: sin API key → 200 (funcionamiento actual de Reqres).
  - **Con API key**: también funciona correctamente (200).

## Aserciones
- Códigos de estado correctos (200/201/204/400/404).
- `Content-Type` JSON cuando aplica.
- Campos por JSONPath (`data.id`, `data.email`, `token`, `updatedAt`, etc.).
- Tiempo de respuesta `< 2000 ms` en `listUsers_ok` (ejemplo).

## Reportes
- Reportes XML en `target/surefire-reports/` (válidos para evidencia).
- Reportes HTML interactivos con Maven Surefire Report Plugin:
  ```bash
  mvn test site
  ```
  Los reportes HTML se generarán en `target/site/surefire-report.html` con gráficos y detalles completos de la ejecución.
- Puedes complementar con reportes de **Newman** (ya generados en el entregable 2) para Postman.

## API Key
- El header `x-api-key` se inyecta desde `BaseApiTest` usando `-DapiKey`. Default: `reqres-free-v1`.
- Nota: **Reqres no exige realmente API key**, por eso el test “Teórico” está deshabilitado.

---

Hecho con cariño para la Evaluación del Módulo #6 💪.
