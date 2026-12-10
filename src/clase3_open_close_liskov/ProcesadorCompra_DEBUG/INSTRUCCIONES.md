# Ejercicio DEBUG: Procesador de compras

## Contexto
Un sistema de procesamiento de pagos con herencia mal pensada. El codigo compila y hasta corre, pero viola dos principios SOLID que acabamos de ver: **O** (Open/Closed) y **L** (Liskov Substitution).

## Tu tarea (en grupos)
1. Ejecuta `Main.java` y observa que pasa.
2. Identifica donde se viola **O**. Explica por que.
3. Identifica donde se viola **L**. Explica por que.
4. Refactoriza las clases para que cumplan ambos principios, sin cambiar el comportamiento esperado.

## Pistas
- Hay un `if/else if` encadenado por tipo. ¿Que principio huele mal ahi?
- Una de las clases hijas rompe la expectativa que promete el padre. ¿Cual y donde?
- Para arreglarlo no hace falta mas que: convertir `MetodoPago` en abstracta, repartir la logica, y repensar si todos los metodos de pago realmente generan comprobante.

## Entrega
- Clases refactorizadas.
- Un parrafo corto explicando que cambio cada principio.
