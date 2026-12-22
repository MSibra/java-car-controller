# Control de trayectoria por realimentación

**Java · WebSocket · Control proporcional** · Manuel Sieira Bravo

This controller converts lateral error into steering and throttle commands for a driving simulator. An offline test exercises the original message handler with a mock socket.

![Respuesta para siete errores laterales. El color ámbar marca la saturación.](docs/respuesta.png)

## Del error a la orden de mando

La práctica universitaria incluye el [controlador Java](src/es/uvigo/disa/pai/carControl/MainControl.java) que intercambia mensajes con un simulador externo. La función `onMessage()` lee el error lateral `cte`, lo limita al intervalo de −5 a 5 y lo divide entre 5. La dirección cambia de signo respecto al error. El acelerador se reduce a medida que crece su magnitud.

| Error lateral | Dirección | Acelerador |
|---:|---:|---:|
| −7,0 | +1,0 | 0,0 |
| −2,5 | +0,5 | 0,1 |
| 0,0 | 0,0 | 0,2 |
| +2,5 | −0,5 | 0,1 |
| +7,0 | −1,0 | 0,0 |

La saturación hace que un error de 7 produzca la misma consigna que uno de 5. La curva representa el cálculo del controlador. Evaluar la trayectoria resultante requeriría el simulador.

## Prueba de escritorio

Con Python 3.10+ y JDK 21, ejecuta desde la raíz del repositorio lo siguiente. En Windows puedes sustituir `python` por `py -3`.

```bash
python tests/run.py
```

El script toma el fragmento Java del archivo fuente, lo inserta en una plantilla de prueba y lo ejecuta en una carpeta temporal con las aserciones habilitadas. No descarga dependencias.

Un doble de WebSocket captura la salida sin abrir puertos. Se comprueban las siete desviaciones del gráfico y una trama sin `cte`.

**Alcance.** La versión elegida corresponde a la tercera entrega de CarControl. El servidor usa Java-WebSocket y escucha en localhost, puerto 4567. El simulador y la biblioteca externa quedan fuera. El análisis del mensaje depende de posiciones fijas y presupone un número entre comillas. Como mejora, convendría validar la estructura antes de calcular la respuesta. Los borradores de control PD se han omitido.

---

La documentación y las pruebas de escritorio se prepararon con ayuda de IA para esta edición del portafolio. El historial Git refleja la preparación de la muestra.
