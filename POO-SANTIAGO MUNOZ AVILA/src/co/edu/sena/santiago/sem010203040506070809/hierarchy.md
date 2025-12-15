# Jerarquía de Clases - Semana 04

## Diagrama

        Tecnico
           |
    +------+------+
    |             |
TecnicoPlanta  TecnicoContrato

## Justificación

En la empresa de fumigación existen técnicos con diferentes tipos de vinculación.
Algunos son técnicos de planta con antigüedad y beneficios adicionales, mientras
que otros trabajan por contrato sin bonos.

La herencia permite reutilizar atributos y comportamientos comunes y especializar
el cálculo del salario según el tipo de técnico.

## Atributos Heredados
- nombre (String)
- identificacion (String)
- salarioBase (double)

## Métodos Sobrescritos
- calcularSalario():
    - TecnicoPlanta: incluye bono por años de antigüedad
    - TecnicoContrato: retorna solo el salario base
