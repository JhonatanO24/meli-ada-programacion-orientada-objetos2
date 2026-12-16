# Ejercicio de refactor — D (Dependency Inversion)

## Contexto
`AutenticacionService` es la clase que valida el login y entrega el JWT al cliente. Es **negocio puro**: deberia poder testearse en milisegundos y poder cambiar la libreria de hasheo o la de tokens sin editar su codigo.

Hoy no puede: esta soldada a `BCryptHasher` y `JwtGenerator`. Mira las lineas 3-4 del archivo.

## Tu tarea (refactor puro de D)
No toques nada mas. Solo invierte las 2 dependencias.

1. Crea dos **interfaces** (contratos):
   - Una para hashear y verificar passwords. Pensa el nombre por capacidad, no por tecnologia.
   - Una para generar tokens de autenticacion.
2. Haz que `BCryptHasher` y `JwtGenerator` **implementen** esas interfaces.
3. Modifica `AutenticacionService`:
   - Quita los dos `new` de los atributos.
   - Recibe las dos dependencias por el **constructor**.
   - Depende de las interfaces, no de las clases concretas.
4. Ajusta `Main.java` para que ahora arme el servicio pasandole las implementaciones.

## Bonus (muy recomendado)
Crea `MainTest.java` con dos **fakes**:
- Un `HasherFake` que acepta cualquier password como valida y retorna hashes predecibles.
- Un `TokenGeneratorFake` que retorna siempre `"TOKEN_TEST"` y cuenta cuantas veces se llamo.

El test debe:
- Hacer un login exitoso y verificar que el token es `"TOKEN_TEST"`.
- Verificar que el generador se llamo **exactamente 1 vez**.
- Correr sin BCrypt real, sin JWT real, en milisegundos.

## Checklist antes de entregar
- [ ] `AutenticacionService` no tiene ningun `new` adentro.
- [ ] `AutenticacionService` depende SOLO de interfaces, no de `BCryptHasher` ni `JwtGenerator`.
- [ ] `Main.java` compila y corre (hace el login con las implementaciones reales).
- [ ] `MainTest.java` compila, corre y muestra `[OK]` al final.

## Pista si te trabas con los nombres
Buenos nombres para las interfaces: algo como `Hasher`, `GeneradorToken`, `ServicioToken`. Malos: `IBCrypt`, `JwtInterface` (te atan a la tecnologia que querias desacoplar).
