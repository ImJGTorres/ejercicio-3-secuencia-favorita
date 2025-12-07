# Ejercicio 3 – Secuencia Favorita (Codeforces 1462A)

Este repositorio contiene dos soluciones al problema [Favorite Sequence](https://codeforces.com/problemset/problem/1462/A) de la plataforma Codeforces.


## 🧠 Enunciado Resumido

Dada una secuencia escrita en un tablero por Polycarp usando una lógica alternante desde los extremos de su secuencia original, el objetivo es reconstruir la secuencia original que usó para generarla.

**Entrada:**
- Un número **t** (cantidad de casos de prueba)
- Para cada caso:
  - Un número **n** (longitud de la secuencia)
  - Una secuencia de **n** enteros **b** (secuencia escrita en el tablero)

**Salida:**
- Para cada caso de prueba, una secuencia **a** de longitud **n**, que representa la secuencia favorita original de Polycarp.

## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Recorre los índices de forma secuencial, alternando entre el inicio y el final del arreglo original usando una fórmula basada en el índice.
- **Complejidad:** O(n²)
- **Ventaja:** Lógica clara basada en la simulación directa del patrón.
- **Desventaja:** Ineficiente para valores grandes de n debido al bucle anidado implícito.

### ⚡ Solución Óptima

- **Enfoque:** Utiliza dos punteros (uno al inicio y otro al final) para reconstruir la secuencia original de manera eficiente.
- **Complejidad:** O(n)
- **Ventaja:** Eficiente y directa.
- **Desventaja:** Requiere comprender el patrón alternado de colocación.

## 🧪 Ejemplo de Entrada
1 7   
 3 4 5 2 9 1 1

## ➡️Salida esperada
3 1 4 1 5 9 2

## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 25  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-25-orange.svg)
- *Java Development Kit (JDK)*: 22  ![Java](https://img.shields.io/badge/Java-22-blue.svg)
- *Lenguaje*: Java
