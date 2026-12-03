# Sistema de Gestión de Inscripciones a Cursos

## Descripción

Este proyecto consiste en un sistema desarrollado en Java que permite administrar las inscripciones de alumnos en diferentes modalidades de cursos: grabados, mentorías en vivo y talleres presenciales.

Mediante programación orientada a objetos, se implementa una clase principal `Curso` y tres clases derivadas: `CursoGrabado`, `MentoriaEnVivo` y `TallerPresencial`.

El sistema permite controlar los requisitos de inscripción de cada modalidad, validar la conexión a internet cuando corresponde, verificar fechas de acceso y disponibilidad de cupos, aplicar descuentos y calcular la recaudación proyectada.

## Funcionamiento del programa

El sistema realiza las siguientes operaciones:

1. Crea tres cursos con distintas modalidades y características.
2. Registra cuatro alumnos con diferentes velocidades de conexión a internet.
3. Intenta inscribir a los alumnos en cada curso.
4. Comprueba que no existan inscripciones duplicadas.
5. Valida la vigencia del acceso en los cursos grabados.
6. Controla la velocidad mínima de internet según la modalidad.
7. Verifica los cupos disponibles en mentorías y talleres presenciales.
8. Aplica los descuentos correspondientes a cada tipo de curso.
9. Muestra el estado de la oferta académica y los alumnos inscriptos.
10. Calcula el total de inscripciones y la recaudación proyectada.

## Clases principales

### 1. Alumno.java

Representa a cada alumno que desea inscribirse en los cursos.

Atributos:

- `nombre`: nombre del alumno.
- `velocidadInternetMbps`: velocidad de conexión a internet en Mbps.

Dispone de métodos getters para consultar ambos atributos.

### 2. Curso.java

Es la clase base del sistema. Contiene los atributos y comportamientos comunes a todas las modalidades:

- `nombreCurso`: nombre del curso.
- `horasTotales`: carga horaria.
- `precioBase`: precio original.
- `inscriptos`: lista de alumnos registrados.

Sus principales métodos son:

- `calcularCostoFinal()`: calcula el precio después de aplicar los descuentos.
- `inscribir()`: registra un alumno y evita inscripciones duplicadas.
- `estaInscripto()`: comprueba si un alumno ya está registrado.
- `rechazar()`: informa el motivo por el cual se rechaza una inscripción.
- `resumenCupo()`: muestra la ocupación y disponibilidad de lugares.
- `mostrarEstado()`: presenta la información del curso y sus inscriptos.

La clase también aplica un descuento del 10 % cuando la carga horaria es igual o superior a 40 horas.

### 3. CursoGrabado.java

Hereda de `Curso` y representa los cursos que se realizan mediante contenido grabado.

Atributos adicionales:

- `plataforma`: plataforma donde se encuentra disponible el curso.
- `fechaLimiteAcceso`: fecha límite para realizar la inscripción.

Reglas de inscripción:

- La inscripción debe realizarse antes o en la fecha límite de acceso.
- El alumno debe tener una velocidad mínima de internet de 2 Mbps.
- No se permiten inscripciones duplicadas.

Aplica un descuento adicional del 10 % por ser un curso autoguiado. Este descuento se suma al descuento general por carga horaria cuando corresponde.

### 4. MentoriaEnVivo.java

Hereda de `Curso` y representa las mentorías realizadas mediante videollamadas.

Atributos adicionales:

- `enlaceVideollamada`: enlace para acceder a la mentoría.
- `cupoMaximo`: cantidad máxima de alumnos permitidos.

Reglas de inscripción:

- El alumno debe tener una conexión mínima de 5 Mbps.
- No se pueden superar los cupos disponibles.
- No se permiten inscripciones duplicadas.

No aplica descuentos, independientemente de su carga horaria.

### 5. TallerPresencial.java

Hereda de `Curso` y representa los talleres que se realizan presencialmente.

Atributos adicionales:

- `numeroAula`: número del aula asignada.
- `direccion`: ubicación del establecimiento.
- `capacidadAula`: cantidad máxima de alumnos permitidos.

Reglas de inscripción:

- Comprueba que existan lugares disponibles.
- No exige una velocidad mínima de internet.
- No permite inscripciones duplicadas.

### 6. Main.java

Contiene el método principal y ejecuta la simulación.

Crea los siguientes cursos:

- Java desde cero: curso grabado de 50 horas.
- Mentoría de arquitectura de software: mentoría en vivo de 20 horas.
- Taller intensivo de bases de datos: taller presencial de 16 horas.

También crea cuatro alumnos: Ana, Bruno, Carla y Diego.

Posteriormente realiza distintos intentos de inscripción para demostrar las validaciones y finalmente calcula la cantidad total de inscripciones y la recaudación proyectada.

## Resultados esperados

### Inscripciones

| Curso | Inscripciones aceptadas | Inscripciones rechazadas |
|---|---:|---:|
| Java desde cero | 1 | 3 |
| Mentoría de arquitectura de software | 2 | 2 |
| Taller intensivo de bases de datos | 2 | 1 |
| **Total** | **5** | **6** |

### Estado final de los cursos

| Curso | Inscriptos | Costo final |
|---|---:|---:|
| Java desde cero | 1 | $48.600,00 |
| Mentoría de arquitectura de software | 2 | $120.000,00 |
| Taller intensivo de bases de datos | 2 | $90.000,00 |

### Resumen económico

- Total de inscripciones: **5**.
- Recaudación proyectada: **$468.600,00**.

El cálculo considera el precio final de cada curso multiplicado por la cantidad de alumnos inscriptos.

## Conceptos de programación aplicados

- **Herencia:** las clases `CursoGrabado`, `MentoriaEnVivo` y `TallerPresencial` heredan de `Curso`.
- **Encapsulamiento:** utilización de atributos privados y métodos getters.
- **Polimorfismo:** utilización de un arreglo de tipo `Curso` que contiene diferentes modalidades.
- **Sobrescritura de métodos:** implementación personalizada de `inscribir()`, `getTipo()`, `getPorcentajeDescuento()` y `mostrarEstado()`.
- **Abstracción:** centralización de las características comunes de los cursos.
- **Colecciones:** utilización de `ArrayList` para almacenar alumnos inscriptos.
- **Manejo de fechas:** utilización de `LocalDate` para controlar las fechas límite.
- **Validaciones:** control de conectividad, cupos, fechas e inscripciones duplicadas.
- **Cálculos económicos:** aplicación de descuentos y cálculo de recaudación.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Manejo de fechas: `java.time.LocalDate`.
- Colecciones: `java.util.ArrayList` y `java.util.List`.

## Ejecución del proyecto

<img width="944" height="776" alt="image" src="https://github.com/user-attachments/assets/c093dec0-82c8-4948-bc69-32bd122d9eac" />

## Estructura del proyecto

```text
SistemaGestionCursos/
├── src/
│   ├── Alumno.java
│   ├── Curso.java
│   ├── CursoGrabado.java
│   ├── MentoriaEnVivo.java
│   ├── TallerPresencial.java
│   └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema de gestión de cursos e inscripciones, utilizando herencia, polimorfismo, encapsulamiento y sobrescritura de métodos.

Además, practicar el uso de colecciones, manejo de fechas, validaciones de negocio y cálculos económicos.

## Autor

Proyecto académico desarrollado como práctica de programación en Java.
