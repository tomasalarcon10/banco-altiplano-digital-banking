# Reglas de negocio

| Código | Módulo | Entidad | Regla |
|---|---|---|---|
| B1 | Clientes y seguridad | Sesion | Tres claves erradas seguidas bloquean al cliente hasta desbloqueo con clave dinámica. |
| B2 | Clientes y seguridad | Transferencia | Un dispositivo nuevo no puede transferir más de 500.000 COP en sus primeras 24 horas. |
| B3 | Cuentas y bolsillos | Cuenta | Solo una cuenta por cliente puede estar marcada como exenta de GMF. |
| B4 | Cuentas y bolsillos | Movimiento | Una cuenta embargada o inactiva no puede originar débitos. |
| B5 | Transferencias y Bre-B | Transferencia | Ninguna operación puede superar el límite diario configurado ni el saldo disponible. |
| B6 | Transferencias y Bre-B | Transferencia | Un destinatario inscrito hace menos de 30 minutos no puede recibir más de 1.000.000 COP. |
| B7 | Transferencias y Bre-B | Transferencia | Antes de enviar por llave se consulta el directorio Bre-B; una llave inexistente no puede recibir. |
| B8 | Tarjetas | Compra | Una tarjeta bloqueada no autoriza compras ni avances. |
| B9 | Tarjetas | Compra | La tasa de interés de ninguna compra puede superar la tasa de usura certificada por la Superfinanciera para el mes. |
| B10 | Créditos | Credito | Un crédito no puede aprobarse si la cuota supera el 40 % de los ingresos declarados. |
| B11 | Créditos | Credito | Un cliente con un crédito en mora de más de 30 días no puede solicitar otro. |
| B12 | Créditos | Credito | Antes de aprobar se consultan las centrales de riesgo; un puntaje menor a 550 no se aprueba. |
| B13 | Inversiones y certificados | Cdt | Un CDT no puede redimirse antes del vencimiento. |
| B14 | Inversiones y certificados | ParticipacionFondo | Un cliente con perfil conservador no puede invertir en un fondo agresivo sin aceptar una advertencia. |
| B15 | Atención (back-office) | Solicitud | Un reclamo no puede cerrarse sin respuesta registrada al cliente. |
| B16 | Atención (back-office) | Solicitud | Un reclamo sin respuesta en 15 días hábiles escala al defensor del consumidor financiero. |

Cada regla vive en `backend/.../service/BusinessRules.java` y lanza `BusinessException` con su código; el mensaje en español sale de `messages_es.properties`.
