# VariablesYOperadores

Proyecto en Java que permite practicar el uso de variables, operadores, estructuras de control y validación de acceso mediante un menú interactivo.

---

## Respuestas Teóricas

### ¿Para qué se utilizan los operadores lógicos?

Los operadores lógicos se utilizan para combinar condiciones y tomar decisiones dentro de un programa. Permiten validar reglas, comprobar rangos y controlar el flujo del sistema utilizando AND (&&) y OR (||).

### ¿Por qué es importante declarar correctamente el tipo de dato?

Porque el tipo de dato define qué valores puede almacenar una variable, qué operaciones se pueden realizar y ayuda a evitar errores. Además influye en la precisión de cálculos, por ejemplo en la división entre enteros.

---

## Justificación Técnica

### Clasificación de edad

Se utilizó **if-else** porque la clasificación depende de rangos de valores, lo cual no es adecuado para switch.

### Día de la semana

Se utilizó **switch** porque se evalúan casos exactos del 1 al 7, haciendo el código más claro y ordenado.

### Verificación de acceso

Se utilizó **if-else** debido a que la validación es encadenada: primero se verifica el usuario y luego la contraseña.

---

## Nota sobre división entera

Cuando se divide int entre int, Java elimina los decimales (división entera). Para obtener decimales se convierte a double.

---

## Ejecución

El programa se ejecuta desde la clase Main en IntelliJ. El usuario interactúa mediante un menú que permite acceder a cada sección de la práctica.