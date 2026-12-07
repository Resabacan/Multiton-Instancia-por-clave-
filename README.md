# Multiton - Configuraciones del carrito inteligente TendaK 2WD

## 1. Problema y caso de uso

El carrito inteligente TendaK 2WD puede utilizar distintos perfiles de configuración según el escenario de uso. Por ejemplo, un perfil de práctica, uno normal y uno de demostración. Crear repetidamente objetos con los mismos parámetros desperdicia recursos y puede provocar configuraciones inconsistentes.

Se aplica **Multiton** para mantener una única instancia de `ConfiguracionCarrito` por cada clave de perfil. Si se solicita dos veces `NORMAL`, se devuelve el mismo objeto. Si se solicita `PRACTICA`, se obtiene una instancia diferente.

> El ejemplo administra configuraciones en Java; no modifica directamente la velocidad ni controla el Arduino, el L298N o el módulo Bluetooth.

## 2. Patrón aplicado: Multiton

`ConfiguracionCarrito` mantiene un registro estático de instancias, indexado por clave. Su constructor es privado para impedir que otras clases creen objetos directamente.

- `obtener("NORMAL")`: devuelve la instancia asociada a esa clave o la crea si todavía no existe.
- `obtener("PRACTICA")`: devuelve la instancia de práctica, diferente de la de normal.
- Las claves se normalizan quitando espacios exteriores y convirtiéndolas a mayúsculas.
- Las claves vacías o nulas producen `IllegalArgumentException`.
- Una clave no contemplada produce `ClaveConfiguracionNoValidaException`, con un mensaje explícito.

### Ciclo de vida

Las instancias permanecen en el registro durante la ejecución de la aplicación y se reutilizan mientras la clave siga registrada. `liberarInstancia(clave)` elimina una instancia concreta del registro. Si después se vuelve a solicitar esa clave, se crea una instancia nueva. `liberarTodas()` vacía el registro completo. Estas operaciones son sincronizadas para proteger el registro ante accesos concurrentes.

## 3. Diferencia entre Multiton y Singleton

| Patrón | Instancias |
|---|---|
| Singleton | Mantiene una sola instancia para toda la clase. |
| Multiton | Mantiene una instancia por cada clave definida. |

En este caso, Multiton permite tener simultáneamente una configuración `PRACTICA`, otra `NORMAL` y otra `DEMOSTRACION`, reutilizando cada una según su clave.

## 4. Estructura de carpetas

```text
Multiton_TendaK_GitHub/
├── src/
│   └── mx/com/cuh/tendak/
│       ├── app/
│       │   └── Principal.java
│       ├── configuracion/
│       │   └── ConfiguracionCarrito.java
│       └── excepciones/
│           └── ClaveConfiguracionNoValidaException.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## 5. Requisitos

- JDK 17 o posterior.
- Terminal o consola.
- No requiere bibliotecas externas.

## 6. Compilar y ejecutar

Abre una terminal en la carpeta raíz del proyecto.

### Windows (PowerShell o CMD)

```bash
mkdir out
javac -encoding UTF-8 -d out src/mx/com/cuh/tendak/configuracion/*.java src/mx/com/cuh/tendak/excepciones/*.java src/mx/com/cuh/tendak/app/*.java
java -cp out mx.com.cuh.tendak.app.Principal
```

### macOS / Linux

Se pueden utilizar los mismos comandos en una terminal compatible con `javac`.

## 7. Resultado esperado

```text
=== DEMOSTRACIÓN MULTITON - TENDAK 2WD ===
[Multiton] Nueva configuración creada: NORMAL
[Multiton] Se reutilizó la configuración: NORMAL
¿La clave NORMAL devuelve el mismo objeto? true
[Multiton] Nueva configuración creada: PRACTICA
¿NORMAL y PRACTICA son objetos diferentes? true
[Configuración NORMAL] Velocidad máxima configurada: 180
[Configuración PRACTICA] Velocidad máxima configurada: 100
[Controlado] La clave 'CARRERA' no está definida. Claves válidas: PRACTICA, NORMAL, DEMOSTRACION.
[Multiton] Instancia liberada: NORMAL
[Multiton] Nueva configuración creada: NORMAL
¿La instancia NORMAL posterior a liberar es nueva? true
=== FIN DE LA DEMOSTRACIÓN ===
```

Los resultados muestran la reutilización de una misma instancia por clave, la creación de objetos distintos para claves diferentes y el comportamiento controlado para una clave desconocida.

## 8. Roles del patrón

| Rol | Clase | Responsabilidad |
|---|---|---|
| Multiton | `ConfiguracionCarrito` | Controla el registro y crea/reutiliza una instancia por clave. |
| Cliente | `Principal` | Solicita configuraciones y demuestra su identidad y ciclo de vida. |
| Excepción | `ClaveConfiguracionNoValidaException` | Comunica que una clave no está permitida. |
