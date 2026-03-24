# API Cursos - Evidencia
 
## Endpoints probados
- GET /api/cursos
- POST /api/cursos
 
## Resultados
- Curso válido: correcto
- Validaciones funcionando
 
## Aprendizaje
Uso de @RequestBody, @Valid, @NotNull y @NotBlank

1.- ¿Qué hace @RequestBody?
R: Sirve para indicar que los datos enviados en el cuerpo de una petición HTTP deben convertirse automáticamente en un objeto java dentro de un método, permitiendo así trabajar directamente con esos datos ya transformados sin tener que examinarlos manualmente.

2.- ¿Para qué sirve @Valid?
R: Se usa para activar la validación automática de un objeto verificando que cumpla con las reglas definidas mediante anotaciones como @Notnull o @size, si algún dato no cumple, spring genera un error automáticamente en lugar de ejecutar el método con datos invalidos

3.- Diferencia entre @NotNull y @NotBlank
R: La diferencia es que @Notnull solo valida que el valor no sea null, es decir, que exista, pero permite cadenas vacías ("") o espacios; en cambio, @NotBlank es más estricto porque solo aplica a String y valida que no sea null, que no esté vacío y que además contenga al menos un carácter distinto de espacio en blanco.

4.- ¿Por qué usamos List en vez de arreglos?
R: Usamos List en lugar de arreglos en java porque es más flexible y fácil de manejar: a diferencia de los arreglos, que tienen tamaño fijo, una List puede crecer o reducirse dinámicamente