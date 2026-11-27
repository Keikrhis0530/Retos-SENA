# 💧 Sistema de Análisis de Calidad del Agua (IRCA)

Repositorio dedicado al desarrollo progresivo de un sistema para la lectura, análisis y persistencia de datos sobre la calidad del agua (Índice de Riesgo de la Calidad del Agua - IRCA). 

El proyecto está estructurado en tres fases evolutivas, pasando desde la lógica pura hasta una aplicación de escritorio completa con persistencia de datos.

## 🏗️ Evolución Arquitectónica

El sistema se desarrolla en 3 retos progresivos para aplicar buenas prácticas de ingeniería de software:

1. **Reto 1: Lógica de Negocio Pura**
   - **Enfoque:** Programación procedural, manejo de arreglos y condicionales.
   - **Responsabilidad:** Cálculo de métricas estadísticas (promedio, mayor, menor) y clasificación de riesgo según las reglas del IRCA.
2. **Reto 2: Arquitectura Orientada a Objetos + UI**
   - **Enfoque:** POO y separación de responsabilidades.
   - **Responsabilidad:** Implementación de interfaz gráfica (Java Swing) desacoplada de la lógica de negocio.
3. **Reto 3: Persistencia de Datos**
   - **Enfoque:** Capa de datos y conexión a BD.
   - **Responsabilidad:** Integración de SQLite para el almacenamiento, consulta y trazabilidad de las lecturas históricas del agua.

---

## 🧠 Lógica de Negocio (Motor de Reglas IRCA)

El núcleo del sistema (desarrollado inicialmente en el Reto 1) evalúa los niveles de IRCA. El motor calcula tres métricas clave por cada lote de datos ingresados: **Promedio**, **Valor Máximo** y **Valor Mínimo**. 

Cada una de estas métricas se evalúa de forma independiente contra la siguiente tabla de verdad para determinar el dictamen sanitario:

| Rango de IRCA | Dictamen de Riesgo | Nivel de Alerta |
| :--- | :--- | :--- |
| `IRCA < 5` | Sin Riesgo | 🟢 Óptimo |
| `5 <= IRCA < 14` | Bajo | 🟡 Precaución |
| `14 <= IRCA < 35` | Medio | 🟠 Moderado |
| `35 <= IRCA < 80` | Alto | 🔴 Crítico |
| `IRCA >= 80` | Inviável Sanitariamente | ⛔ Peligro Extremo |

### Flujo Lógico del Motor (Pseudocódigo)

```text
FUNCIÓN evaluarRiesgo(valor_irca):
    SI valor_irca >= 80 ENTONCES retornar "INVIABLE SANITARIAMENTE"
    SI valor_irca >= 35 ENTONCES retornar "ALTO"
    SI valor_irca >= 14 ENTONCES retornar "MEDIO"
    SI valor_irca >= 5  ENTONCES retornar "BAJO"
    SINO retornar "SIN RIESGO"

FUNCIÓN procesarLote(datos_irca):
    promedio = calcularPromedio(datos_irca)
    mayor    = calcularMaximo(datos_irca)
    menor    = calcularMinimo(datos_irca)
    
    // El sistema dictamina el estado general basado en las 3 métricas
    imprimir("Estado Promedio: " + evaluarRiesgo(promedio))
    imprimir("Pico Máximo: " + evaluarRiesgo(mayor))
    imprimir("Pico Mínimo: " + evaluarRiesgo(menor))
```

---

## 🛠️ Stack Tecnológico

- **Lenguaje:** Java (JDK 11+)
- **Interfaz Gráfica:** Java Swing
- **Base de Datos:** SQLite
- **Arquitectura:** MVC / Capas (Vista, Lógica, Datos)

## 🚀 Ejecución

Cada reto cuenta con su propia clase `main` para ejecutarse de forma independiente:
- `Reto1`: Ejecutar `Reto1_KeinerManga.java` (Consola).
- `Reto2`: Ejecutar `AppReto_2.java` (Swing).
- `Reto3`: Ejecutar `Reto3.java` (Swing + SQLite).
