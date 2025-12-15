# Análisis de Diseño - Semana 06: Empresa de Fumigación

## 1. Identificación de Abstracciones

### Clase Abstracta
**Nombre:** ServicioFumigacion

**¿Por qué es abstracta?**
- Representa un servicio general de fumigación
- Comparte atributos comunes (cliente, área, precio)
- El cálculo del costo varía según el tipo de servicio

**Jerarquía:**
ServicioFumigacion
├── FumigacionHogar
├── FumigacionComercial
└── FumigacionIndustrial

## 2. Interfaces Implementadas

### Programable
Capacidad de programar servicios en una fecha específica.

Implementada por:
- FumigacionHogar
- FumigacionComercial
- FumigacionIndustrial

### Certificable
Capacidad de generar certificados oficiales.

Implementada por:
- FumigacionIndustrial

### Calificable
Permite calificar servicios.

Implementada por:
- FumigacionHogar

## 3. Clase Abstracta vs Interface

Clase abstracta:
- Comparte estado
- Relación "es un"
- Tiene lógica común

Interfaces:
- Definen capacidades
- Permiten implementación múltiple
- No almacenan estado

## 4. Principios SOLID

SRP:
Cada clase tiene una responsabilidad clara.

OCP:
Se pueden agregar nuevos tipos de fumigación sin modificar código existente.

LSP:
Todas las subclases pueden usarse como ServicioFumigacion.

ISP:
Las interfaces son pequeñas y específicas.

## 5. Mejoras Logradas

Antes:
- Clases concretas sin abstracción clara

Después:
- Código flexible
- Mejor mantenimiento
- Diseño escalable

## 6. Diagrama

<<abstract>>
ServicioFumigacion
|
+--+---------+
|            |
Hogar     Industrial
|            |
Calificable  Certificable
Programable  Programable
