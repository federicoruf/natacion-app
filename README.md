# natacion-app

Proyecto para practicar las tecnologías de la oferta de Almerimatik:
Java 17, Maven, Git, NetBeans, Hibernate 6, Apache CXF (REST y SOAP), ZK, jQuery/CSS y concurrencia.

## Cómo arrancarlo

1. NetBeans > File > Open Project > elige la carpeta `natacion-app` (la reconoce como proyecto Maven).
2. Compila y pasa los tests: `mvn clean install`
3. Arranca la web: `mvn jetty:run`

| Qué | URL |
|-----|-----|
| Pantalla ZK | http://localhost:8080/ |
| REST (JSON) | http://localhost:8080/services/rest/nadadores |
| SOAP (WSDL) | http://localhost:8080/services/soap/resultados?wsdl |
| Lista de servicios CXF | http://localhost:8080/services |

Crear un nadador por REST:

```bash
curl -X POST http://localhost:8080/services/rest/nadadores \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Ana","apellido":"López","anioNacimiento":2008,"club":"CN Almería"}'
```

Para probar SOAP usa SoapUI o Postman con la URL del WSDL.

## Paso 1: Git

```bash
git init
git add .
git commit -m "Proyecto base"
git checkout -b paso-2-entidades
```

Haz una rama por cada paso y únela a `main` al terminarlo.

## Ejercicios

Busca `EJERCICIO` en el código. Resumen:

- **Paso 2 – Hibernate:** entidades `Prueba` y `Tiempo` con relaciones; `actualizar` y `eliminar` en el DAO.
- **Paso 3 – CXF:** `@PUT` y `@DELETE` en REST; operación `mejorTiempo` en SOAP.
- **Paso 4 – ZK:** validación con mensaje, jQuery y CSS.
- **Paso 5 – Concurrencia:** `SimuladorCronometros` (HashMap vs ConcurrentHashMap, CompletableFuture).
- **Paso 6 – Tests:** más tests con JUnit 5.

## Versiones

| Librería | Versión |
|----------|---------|
| Hibernate ORM | 6.6.59.Final |
| Apache CXF | 4.1.9 |
| ZK CE | 10.3.0.1-jakarta |
| Jetty (plugin) | 12.0.41 |
| JUnit | 5.14.5 |

Nota: la oferta menciona Hibernate 5 y 6. Hibernate 5 usa `javax.persistence`;
Hibernate 6 usa `jakarta.persistence`. Conviene saber explicar esa diferencia.
