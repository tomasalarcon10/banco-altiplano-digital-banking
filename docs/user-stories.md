# Historias de usuario

## Clientes y seguridad

- **HU01.** Como cliente o asesor quiero registrar y consultar clientes para conocer al cliente, sus dispositivos de confianza y cada intento de ingreso.
- **HU02.** Como cliente o asesor quiero registrar y consultar dispositivos de cada cliente para conocer al cliente, sus dispositivos de confianza y cada intento de ingreso.
- **HU03.** Como cliente o asesor quiero registrar y consultar sesións de cada dispositivo para conocer al cliente, sus dispositivos de confianza y cada intento de ingreso.
- **HU04.** Como cliente o asesor necesito que se cumpla la regla B1: tres claves erradas seguidas bloquean al cliente hasta desbloqueo con clave dinámica.
- **HU05.** Como cliente o asesor necesito que se cumpla la regla B2: un dispositivo nuevo no puede transferir más de 500.000 COP en sus primeras 24 horas.

## Cuentas y bolsillos

- **HU06.** Como cliente o asesor quiero registrar y consultar cuentas de cada cliente para ver saldos, bolsillos de ahorro y movimientos con el GMF del mes.
- **HU07.** Como cliente o asesor quiero registrar y consultar bolsillos de cada cuenta para ver saldos, bolsillos de ahorro y movimientos con el GMF del mes.
- **HU08.** Como cliente o asesor quiero registrar y consultar movimientos de cada cuenta para ver saldos, bolsillos de ahorro y movimientos con el GMF del mes.
- **HU09.** Como cliente o asesor necesito que se cumpla la regla B3: solo una cuenta por cliente puede estar marcada como exenta de GMF.
- **HU10.** Como cliente o asesor necesito que se cumpla la regla B4: una cuenta embargada o inactiva no puede originar débitos.

## Transferencias y Bre-B

- **HU11.** Como cliente o asesor quiero registrar y consultar transferencias de cada cliente para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU12.** Como cliente o asesor quiero registrar y consultar comprobantes de cada transferencia para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU13.** Como cliente o asesor quiero registrar y consultar llave bre-bs de cada cliente para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU14.** Como cliente o asesor quiero registrar y consultar destinatarios de cada cliente para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU15.** Como cliente o asesor quiero registrar y consultar pago de facturas de cada cliente para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU16.** Como cliente o asesor quiero registrar y consultar recargas de cada cliente para transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.
- **HU17.** Como cliente o asesor necesito que se cumpla la regla B5: ninguna operación puede superar el límite diario configurado ni el saldo disponible.
- **HU18.** Como cliente o asesor necesito que se cumpla la regla B6: un destinatario inscrito hace menos de 30 minutos no puede recibir más de 1.000.000 COP.
- **HU19.** Como cliente o asesor necesito que se cumpla la regla B7: antes de enviar por llave se consulta el directorio Bre-B; una llave inexistente no puede recibir.

## Tarjetas

- **HU20.** Como cliente o asesor quiero registrar y consultar tarjetas de cada cliente para cupos, compras en cuotas, pago mínimo y extracto de cada tarjeta.
- **HU21.** Como cliente o asesor quiero registrar y consultar compras de cada tarjeta para cupos, compras en cuotas, pago mínimo y extracto de cada tarjeta.
- **HU22.** Como cliente o asesor quiero registrar y consultar cuota de compras de cada compra para cupos, compras en cuotas, pago mínimo y extracto de cada tarjeta.
- **HU23.** Como cliente o asesor necesito que se cumpla la regla B8: una tarjeta bloqueada no autoriza compras ni avances.
- **HU24.** Como cliente o asesor necesito que se cumpla la regla B9: la tasa de interés de ninguna compra puede superar la tasa de usura certificada por la Superfinanciera para el mes.

## Créditos

- **HU25.** Como cliente o asesor quiero registrar y consultar créditos de cada cliente para simular, solicitar y pagar créditos con su plan de pagos y la consulta a centrales de riesgo.
- **HU26.** Como cliente o asesor quiero registrar y consultar cuota de créditos de cada credito para simular, solicitar y pagar créditos con su plan de pagos y la consulta a centrales de riesgo.
- **HU27.** Como cliente o asesor quiero registrar y consultar pago de cuotas de cada cuotacredito para simular, solicitar y pagar créditos con su plan de pagos y la consulta a centrales de riesgo.
- **HU28.** Como cliente o asesor necesito que se cumpla la regla B10: un crédito no puede aprobarse si la cuota supera el 40 % de los ingresos declarados.
- **HU29.** Como cliente o asesor necesito que se cumpla la regla B11: un cliente con un crédito en mora de más de 30 días no puede solicitar otro.
- **HU30.** Como cliente o asesor necesito que se cumpla la regla B12: antes de aprobar se consultan las centrales de riesgo; un puntaje menor a 550 no se aprueba.

## Inversiones y certificados

- **HU31.** Como cliente o asesor quiero registrar y consultar participación en fondos de cada cliente para cDT, fondos de inversión colectiva y certificados en PDF.
- **HU32.** Como cliente o asesor quiero registrar y consultar aporte o retiros de cada participacionfondo para cDT, fondos de inversión colectiva y certificados en PDF.
- **HU33.** Como cliente o asesor quiero registrar y consultar cdts de cada cliente para cDT, fondos de inversión colectiva y certificados en PDF.
- **HU34.** Como cliente o asesor quiero registrar y consultar certificados de cada cliente para cDT, fondos de inversión colectiva y certificados en PDF.
- **HU35.** Como cliente o asesor necesito que se cumpla la regla B13: un CDT no puede redimirse antes del vencimiento.
- **HU36.** Como cliente o asesor necesito que se cumpla la regla B14: un cliente con perfil conservador no puede invertir en un fondo agresivo sin aceptar una advertencia.

## Atención (back-office)

- **HU37.** Como cliente o asesor quiero registrar y consultar solicituds de cada cliente para solicitudes y reclamos con su seguimiento, tiempos de respuesta y escalamiento.
- **HU38.** Como cliente o asesor quiero registrar y consultar nota de seguimientos de cada solicitud para solicitudes y reclamos con su seguimiento, tiempos de respuesta y escalamiento.
- **HU39.** Como cliente o asesor necesito que se cumpla la regla B15: un reclamo no puede cerrarse sin respuesta registrada al cliente.
- **HU40.** Como cliente o asesor necesito que se cumpla la regla B16: un reclamo sin respuesta en 15 días hábiles escala al defensor del consumidor financiero.
