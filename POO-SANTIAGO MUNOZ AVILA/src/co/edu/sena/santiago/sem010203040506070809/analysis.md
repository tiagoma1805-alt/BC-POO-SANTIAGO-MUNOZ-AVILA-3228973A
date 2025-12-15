# Análisis Orientado a Objetos - Empresa de Fumigación

## 1. Identificación del Dominio

**Nombre del negocio:** FumiControl S.A.S  
**Tipo:** Empresa de servicios  
**Descripción:** Empresa dedicada a la fumigación y control de plagas en hogares y negocios.

## 2. Objetos Identificados

### Objeto Principal: ServicioFumigacion
**¿Qué es?:** Representa un servicio de control de plagas ofrecido por la empresa.

**Atributos identificados:**
- codigoServicio: String - Identificador del servicio
- tipoPlaga: String - Plaga a eliminar
- precioBase: double - Costo por metro cuadrado
- areaMetros: int - Área a fumigar
- certificadoIncluido: boolean - Indica si se entrega certificado

**Métodos identificados:**
- mostrarInformacion(): Muestra los datos del servicio
- calcularCostoTotal(): Calcula el valor total del servicio
- getTipoPlaga(): Retorna el tipo de plaga
- setCertificadoIncluido(): Modifica el certificado

### Objeto Secundario: Cliente
**¿Qué es?:** Persona que contrata los servicios de fumigación.

**Atributos identificados:**
- documento: String - Identificación del cliente
- nombre: String - Nombre del cliente
- telefono: String - Teléfono de contacto
- serviciosContratados: int - Cantidad de servicios

**Métodos identificados:**
- mostrarDatos(): Muestra la información del cliente
- contratarServicio(): Incrementa servicios contratados
- esClienteFrecuente(): Indica si es cliente frecuente

## 3. Relación entre Objetos

**Tipo de relación:** Asociación  
**Descripción:** Un cliente puede contratar uno o varios servicios de fumigación.

## 4. Justificación del Diseño

**¿Por qué elegí estos objetos?**  
Representan las entidades principales del negocio.

**¿Por qué estos atributos son importantes?**  
Permiten registrar información clave del servicio y del cliente.

**¿Por qué estos métodos son necesarios?**  
Permiten ejecutar la lógica del negocio.

## 5. Comparación: POO vs Programación Estructurada

**Sin POO:**  
Uso de variables sueltas y funciones sin relación directa.

**Con POO:**  
Organización, reutilización y claridad del código.

**Ventajas específicas:**
1. Código más ordenado
2. Fácil mantenimiento
3. Escalabilidad

## 6. Diagrama de Clases 
┌──────────────────────────────┐
│      ServicioFumigacion      │
├──────────────────────────────┤
│ - codigoServicio: String     │
│ - tipoPlaga: String          │
│ - precioBase: double         │
│ - areaMetros: int            │
│ - certificadoIncluido: boolean│
├──────────────────────────────┤
│ + mostrarInformacion(): void │
│ + calcularCostoTotal(): double│
│ + getTipoPlaga(): String     │
│ + setCertificadoIncluido(    │
│     boolean): void           │
└───────────────▲──────────────┘
│ Asociación
│
┌───────────────┴──────────────┐
│           Cliente             │
├──────────────────────────────┤
│ - documento: String          │
│ - nombre: String             │
│ - telefono: String           │
│ - serviciosContratados: int  │
├──────────────────────────────┤
│ + mostrarDatos(): void       │
│ + contratarServicio(): void │
│ + esClienteFrecuente(): boolean│
│ + getNombre(): String        │
└──────────────────────────────┘
