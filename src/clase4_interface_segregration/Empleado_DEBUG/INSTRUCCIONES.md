# Ejercicio DEBUG: la interface Empleado

## Contexto
Un sistema de gestion de personal donde TODO empleado tiene que implementar la misma interface. Al correrlo veras que la mitad de las llamadas terminan en excepcion.

## Tu tarea (en grupos)
1. Ejecuta `Main.java` y observa cuantas excepciones aparecen.
2. Identifica por que esto viola el principio **I** (Interface Segregation).
3. Divide la interface `Empleado` en varias interfaces mas pequeñas.
4. Reescribe `Desarrollador`, `Jefe` y `FreelancerDev` para que implementen SOLO las interfaces que corresponden a su rol.
5. El objetivo es que al terminar no quede NINGUN `throw` en las implementaciones.

## Pistas
- Hay metodos que SOLO los jefes hacen (aprobarGastos, asignarTareas).
- Hay metodos que SOLO los freelancers hacen (facturar).
- Hay metodos que los freelancers NO hacen (recibirSalario, registrarEntrada).
- ¿Que capacidades tienen en comun TODOS? ¿Cuales son especificas de cada rol?

## Entrega
- Interfaces nuevas (cuantas necesiten).
- Las 3 clases refactorizadas.
- Un parrafo corto explicando que capacidad agrupaste en cada interface y por que.
