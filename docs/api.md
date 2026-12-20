# API REST

Base: `http://localhost:8080/api`. Errores en JSON: `{fecha, estado, codigo, mensaje}` (422 regla de negocio, 404 no encontrado, 409 versión o integridad).

| Recurso | Endpoints |
|---|---|
| `clientes` | `GET /clientes[?parentId=]`, `GET /clientes/{id}`, `GET /clientes/{id}/calc`, `GET /clientes/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `dispositivos` | `GET /dispositivos[?parentId=]`, `GET /dispositivos/{id}`, `GET /dispositivos/{id}/calc`, `GET /dispositivos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `sesiones` | `GET /sesiones[?parentId=]`, `GET /sesiones/{id}`, `GET /sesiones/{id}/calc`, `GET /sesiones/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cuentas` | `GET /cuentas[?parentId=]`, `GET /cuentas/{id}`, `GET /cuentas/{id}/calc`, `GET /cuentas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `bolsillos` | `GET /bolsillos[?parentId=]`, `GET /bolsillos/{id}`, `GET /bolsillos/{id}/calc`, `GET /bolsillos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `movimientos` | `GET /movimientos[?parentId=]`, `GET /movimientos/{id}`, `GET /movimientos/{id}/calc`, `GET /movimientos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `transferencias` | `GET /transferencias[?parentId=]`, `GET /transferencias/{id}`, `GET /transferencias/{id}/calc`, `GET /transferencias/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `comprobantes` | `GET /comprobantes[?parentId=]`, `GET /comprobantes/{id}`, `GET /comprobantes/{id}/calc`, `GET /comprobantes/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `llaves-breb` | `GET /llaves-breb[?parentId=]`, `GET /llaves-breb/{id}`, `GET /llaves-breb/{id}/calc`, `GET /llaves-breb/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `destinatarios` | `GET /destinatarios[?parentId=]`, `GET /destinatarios/{id}`, `GET /destinatarios/{id}/calc`, `GET /destinatarios/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `pagos-facturas` | `GET /pagos-facturas[?parentId=]`, `GET /pagos-facturas/{id}`, `GET /pagos-facturas/{id}/calc`, `GET /pagos-facturas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `recargas` | `GET /recargas[?parentId=]`, `GET /recargas/{id}`, `GET /recargas/{id}/calc`, `GET /recargas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `tarjetas` | `GET /tarjetas[?parentId=]`, `GET /tarjetas/{id}`, `GET /tarjetas/{id}/calc`, `GET /tarjetas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `compras` | `GET /compras[?parentId=]`, `GET /compras/{id}`, `GET /compras/{id}/calc`, `GET /compras/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cuotas-compras` | `GET /cuotas-compras[?parentId=]`, `GET /cuotas-compras/{id}`, `GET /cuotas-compras/{id}/calc`, `GET /cuotas-compras/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `creditos` | `GET /creditos[?parentId=]`, `GET /creditos/{id}`, `GET /creditos/{id}/calc`, `GET /creditos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cuotas-creditos` | `GET /cuotas-creditos[?parentId=]`, `GET /cuotas-creditos/{id}`, `GET /cuotas-creditos/{id}/calc`, `GET /cuotas-creditos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `pagos-cuotas` | `GET /pagos-cuotas[?parentId=]`, `GET /pagos-cuotas/{id}`, `GET /pagos-cuotas/{id}/calc`, `GET /pagos-cuotas/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `participaciones-fondos` | `GET /participaciones-fondos[?parentId=]`, `GET /participaciones-fondos/{id}`, `GET /participaciones-fondos/{id}/calc`, `GET /participaciones-fondos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `movimientos-fondos` | `GET /movimientos-fondos[?parentId=]`, `GET /movimientos-fondos/{id}`, `GET /movimientos-fondos/{id}/calc`, `GET /movimientos-fondos/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `cdts` | `GET /cdts[?parentId=]`, `GET /cdts/{id}`, `GET /cdts/{id}/calc`, `GET /cdts/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `certificados` | `GET /certificados[?parentId=]`, `GET /certificados/{id}`, `GET /certificados/{id}/calc`, `GET /certificados/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `solicitudes` | `GET /solicitudes[?parentId=]`, `GET /solicitudes/{id}`, `GET /solicitudes/{id}/calc`, `GET /solicitudes/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `notas-seguimiento` | `GET /notas-seguimiento[?parentId=]`, `GET /notas-seguimiento/{id}`, `GET /notas-seguimiento/{id}/calc`, `GET /notas-seguimiento/{id}/pdf`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| externo | `GET /externo/breb/{llave}`: Bre-B key directory: masked holder name and destination bank (simulado) |
| externo | `GET /externo/centrales-riesgo/{documento}`: credit bureau: score and reported obligations (simulado) |
| auditoría | `GET /auditoria`: últimas 100 operaciones |
