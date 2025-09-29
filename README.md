# 🎮 Juego de Batalla (Java)

Proyecto de simulación de batallas por turnos en **Java** para el curso *Introducción a la Programación Orientada a Objetos*.

## 📌 Descripción
Este programa implementa un sistema de combate por turnos en el que un **jugador** se enfrenta contra **1 a 3 enemigos**.  
El jugador puede elegir entre dos roles:
- **Guerrero**: más vida y ataque, pero con pocos ítems.
- **Explorador**: vida normal y más ítems.

Los enemigos pueden ser normales o jefes, con habilidades especiales diferentes.

La batalla termina cuando muere el jugador o todos los enemigos.

## ⚔️ Funcionalidades principales
- Elección de rol (Guerrero o Explorador).
- Uso de ítems con efectos (curar o aumentar ataque).
- Enemigos normales y jefes con habilidades especiales.
- Registro de las últimas 3 acciones de la batalla.
- Finalización automática cuando un bando queda sin vida.

## 🗂️ Estructura de clases
- `Combatiente`: clase abstracta base.
- `Jugador` (abstracta) → `Guerrero`, `Explorador`.
- `Enemigo` (abstracta) → `EnemigoNormal`, `EnemigoJefe`.
- `Item`: representa objetos que puede usar el jugador.
- `Batalla`: controla el flujo de la simulación.
- `Main`: punto de entrada, maneja la interacción con el usuario.

## ▶️ Ejecución
Compilar desde la carpeta del proyecto:
```bash
javac *.java

