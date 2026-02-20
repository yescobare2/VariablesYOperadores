VariablesYOperadores

Respuestas Teóricas

¿Para qué se utilizan los operadores lógicos en programación?
Los operadores lógicos permiten combinar condiciones para tomar decisiones dentro de un programa. 
Se utilizan principalmente en estructuras condicionales para evaluar múltiples expresiones booleanas.
Ejemplos:
- AND (&&): ambas condiciones deben cumplirse.
- OR (||): al menos una condición debe cumplirse.
- NOT (!): invierte el valor lógico.

Permiten crear validaciones más complejas y controlar el flujo del programa.


¿Por qué es importante declarar correctamente el tipo de dato de una variable?
Porque cada tipo de dato define:
- La cantidad de memoria utilizada.
- El tipo de valores que puede almacenar.
- Las operaciones que pueden realizarse.

Declarar correctamente evita errores, mejora el rendimiento y garantiza resultados correctos en cálculos y comparaciones.



Justificación Técnica

Clasificación de edad
Se utilizó if-else porque se evalúan rangos numéricos. 
La estructura if-else permite comparar intervalos (<, <=, >), lo cual no es eficiente con switch.

Día de la semana
Se utilizó switch porque existe una correspondencia directa entre un número específico y un resultado fijo.
Switch mejora la legibilidad y organización cuando se comparan valores exactos.

Verificación de acceso
Se utilizó if-else porque se deben evaluar múltiples condiciones combinadas:
- Validar usuario.
- Validar contraseña.
Esto requiere comparaciones lógicas que switch no maneja adecuadamente.