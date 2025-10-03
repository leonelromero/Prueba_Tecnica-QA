# Prueba Tecnica QA

Proyecto de automatización de pruebas en Java utilizando Maven, Selenium, Cucumber y RestAssured.
Incluye pruebas UI, API y retos de lógica en Java.

## Estrctura del proyecto
qa-automation-challenge/
│── src/
│   ├── src/main/java/co/com/selenium/logic   # Retos de lógica
│   ├── src/test/java/seleniumgluecode        # Steps y tests UI
│   ├── src/test/java/seleniumgluecode/API    # Steps y tests API
│   ├── src/test/java/runner                  # Runners de Cucumber
│   ├── src/test/java/features                # Features UI
│   └── src/test/java/features/API            # Features API
│── pom.xml
│── README.md
│── index.js                                  # Generar Reporte


## Instrucciones

- Ejecutar pruebas UI con `TestrunnerUi`
- Ejecutar pruebas API con `TestRunnerAPI`
- Ejecutar lógica con pruebas unitarias en `co/com/selenium/logic`
  
## Funcionalidades Probadas

Frontend (UI)
Login con credenciales válidas.
Validación de redirección a página de gastos.
Validación de transacciones (cantidad).
Validación de balance total.
Validacion de tendencia.
Validación de crédito disponible.
Validacion de deuda a la fecha.
Validación de colores:
Valores positivos en verde y cuantos hay.
Valores negativos en rojo y cuantos hay.

🔹 Backend (API)
Crear un usuario (POST /users).
Validar status 201.
Extraer id del usuario.
Consultar usuario creado (GET /users/{id}).
Validar status 200 y los datos enviados.
Validacion de contrato JSON

🔹 Retos de lógica en Java
Validar números primos.
Ordenar cadenas alfabéticamente.
Validar palíndromos.
Generar secuencia Fibonacci.
Resolver suma de dos números.
