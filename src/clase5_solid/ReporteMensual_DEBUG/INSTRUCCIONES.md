# Ejercicio DEBUG: ReporteMensual soldado a sus dependencias

## Contexto
Un reporte mensual que consulta ventas en MySQL, genera un PDF y lo manda por email con SendGrid. El código compila y corre, pero es imposible de testear sin tener MySQL corriendo y un API key de SendGrid real. Y si mañana cambian a Postgres o a Mailgun, hay que editar la clase entera.

## Tu tarea (en grupos)
1. Ejecuta `Main.java` y observa qué pasa.
2. Listen las 3 violaciones a D que tiene esta clase.
3. Diseñen las interfaces que faltan (una por cada dependencia externa).
4. Refactoricen `ReporteMensual` para que RECIBA las dependencias por constructor.
5. Reescriban el `Main` para pasar las implementaciones concretas desde afuera.
6. Bonus: creen una implementación FAKE de alguna interface y usenla en un Main de prueba para demostrar que ahora pueden testear sin infraestructura real.

## Pistas
- Hay 3 `new` dentro de ReporteMensual. Cada uno es una violación.
- Cada dependencia externa (BD, email, PDF) merece su propia interface con un nombre neutro.
- `ReporteMensual` NO debería saber que usa MySQL ni SendGrid. Solo pide "un repositorio", "un enviador", "un generador".

## Entrega
- Interfaces nuevas.
- Clases concretas que las implementan (pueden ser las mismas, sólo que ahora implementan la interface).
- `ReporteMensual` refactorizado.
- `Main` que conecta todo.
- Un párrafo corto explicando qué dependencia invertiste y qué ganaste.
