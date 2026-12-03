# Cincuentazo

Mini proyecto 3 de Fundamentos de Programación Orientada a Eventos (750014C).
Juego de cartas contra 1, 2 o 3 jugadores máquina: gana el último que pueda jugar sin que la suma de la mesa pase de 50.

## Requisitos
- JDK 17 o superior
- IntelliJ IDEA (usa el `pom.xml` para descargar JavaFX y JUnit)

## Ejecutar
- En IntelliJ: ejecutar `com.cincuentazo.Launcher`
- Con Maven: `mvn javafx:run`
- Pruebas: `mvn test`
- Javadoc: `mvn javadoc:javadoc`

## Estructura (MVC)
| Paquete | Contenido |
|---|---|
| `modelo` | Reglas del juego, sin JavaFX |
| `vista` y `resources/.../vista` | FXML, CSS y dibujo de cartas |
| `controlador` | Eventos de la interfaz |
| `hilos` | Turno de la máquina y cronómetro |
| `excepciones` | Excepciones propias |

## Integrantes
- Stey Alejandro Ospina Castañeda/2538735-3743
- Alen Ospina LLano 2536476-3743
- Didier Quinto Volveras 2540961-3743
