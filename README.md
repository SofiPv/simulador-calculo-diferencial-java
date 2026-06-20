# Simulador de Cálculo Diferencial en Java

Aplicación de consola desarrollada en Java para explicar y simular usos básicos del cálculo diferencial en situaciones cotidianas.

El proyecto transforma una investigación académica sobre el cálculo diferencial en una herramienta interactiva. Permite trabajar con tasas de cambio, tendencias, derivadas básicas, velocidad promedio, crecimiento de contagios, variación de temperatura y optimización de funciones cuadráticas.

---

## Objetivo del proyecto

Mostrar cómo el cálculo diferencial puede aplicarse para analizar cambios en contextos cotidianos.

El sistema permite practicar conceptos como:

- Tasa de cambio promedio.
- Derivada como tasa de cambio.
- Tendencias crecientes, decrecientes o estables.
- Velocidad promedio.
- Crecimiento de registros.
- Variación de temperatura.
- Máximos y mínimos de una parábola.
- Aplicaciones del cálculo diferencial en la vida diaria.

---

## Tecnologías utilizadas

- Java
- JDK
- Programación orientada a objetos básica
- Consola / Terminal
- Visual Studio Code

---

## Estructura del repositorio

```text
simulador-calculo-diferencial-java/
├── src/
│   └── SimuladorCalculoDiferencial.java
├── README.md
└── .gitignore
```

---

## Archivo principal

```text
src/SimuladorCalculoDiferencial.java
```

Este archivo contiene toda la aplicación.  
El programa está organizado mediante métodos para separar cada módulo del simulador.

---

## Funciones principales

### 1. Explicación del cálculo diferencial

Presenta una explicación breve sobre el cálculo diferencial como herramienta para estudiar cambios.

---

### 2. Calculadora de derivadas básicas

Permite seleccionar funciones simples y calcular su derivada en un valor específico de `x`.

Funciones disponibles:

- `f(x) = x²`
- `f(x) = x³`
- `f(x) = ax + b`
- `f(x) = ax² + bx + c`
- `f(x) = 1 / x`

---

### 3. Tasa de cambio promedio

Calcula el cambio de una variable entre dos momentos.

```text
tasa = (valor final - valor inicial) / (tiempo final - tiempo inicial)
```

---

### 4. Análisis de tendencia

Permite ingresar una serie de valores y determinar si la tendencia general es:

- Creciente
- Decreciente
- Estable
- Variable o mixta

---

### 5. Simulación de velocidad de un vehículo

Calcula velocidad promedio usando cambio de posición y cambio de tiempo.

---

### 6. Simulación de crecimiento de contagios

Analiza registros de contagios por día o semana y calcula el cambio promedio por periodo.

---

### 7. Simulación de cambio de temperatura

Analiza temperaturas registradas en distintos momentos e identifica el mayor cambio.

---

### 8. Optimización de parábolas

Calcula el punto máximo o mínimo de una función cuadrática:

```text
f(x) = ax² + bx + c
```

El sistema obtiene el vértice con:

```text
x = -b / 2a
```

Si `a > 0`, la parábola tiene un mínimo.  
Si `a < 0`, la parábola tiene un máximo.

---

### 9. Aplicaciones en la vida cotidiana

Muestra ejemplos de uso del cálculo diferencial en:

- Motores de búsqueda
- Pronóstico meteorológico
- Salud pública
- Arquitectura e ingeniería
- Transporte
- Producción y economía

---

### 10. Exportación de resumen

Genera un archivo llamado:

```text
resumen_calculo_diferencial.txt
```

El archivo contiene una descripción del proyecto y el historial de acciones realizadas durante la ejecución.

---

## Menú principal

Al ejecutar el programa se muestra el siguiente menú:

```text
=================================================
        SIMULADOR DE CÁLCULO DIFERENCIAL
=================================================
1. Explicar qué es el cálculo diferencial
2. Calcular derivada básica
3. Calcular tasa de cambio promedio
4. Analizar tendencia de valores
5. Simular velocidad de un vehículo
6. Simular crecimiento de contagios
7. Simular cambio de temperatura
8. Calcular máximo o mínimo de una parábola
9. Ver aplicaciones en la vida cotidiana
10. Exportar resumen
0. Salir
=================================================
```

---

## Ejecución en Visual Studio Code

Abre la carpeta del proyecto en VSCode.

Desde la terminal integrada, entra a la carpeta `src`:

```bash
cd src
```

Compila el archivo principal:

```bash
javac SimuladorCalculoDiferencial.java
```

Ejecuta el programa:

```bash
java SimuladorCalculoDiferencial
```

---

## Ejecución desde terminal

Desde la raíz del proyecto:

```bash
cd src
javac SimuladorCalculoDiferencial.java
java SimuladorCalculoDiferencial
```

---

## Ejemplo de uso

### Tasa de cambio promedio

```text
Valor inicial: 20
Valor final: 50
Tiempo inicial: 0
Tiempo final: 5
```

Resultado:

```text
Tasa de cambio promedio: 6.0000 unidades por unidad de tiempo
Interpretación: la variable aumentó.
```

---

### Optimización de parábola

```text
f(x) = -2x² + 8x + 3
```

Resultado:

```text
Punto de máximo: x = 2.0000
Valor de la función en ese punto: f(x) = 11.0000
```

---

## Enfoque académico

Este proyecto toma como base una explicación del cálculo diferencial en la vida cotidiana y la convierte en una aplicación funcional.

El objetivo no es resolver cálculo avanzado, sino mostrar de manera didáctica cómo las tasas de cambio ayudan a interpretar situaciones reales.

---

## Autora

**Sofía Pacheco**  
GitHub: [SofiPv](https://github.com/SofiPv)

---

## Licencia

Este proyecto se distribuye bajo licencia MIT.
