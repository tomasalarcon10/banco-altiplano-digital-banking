# Diagrama de clases

```mermaid
classDiagram
  class Cliente {
    String nombre
    String tipoDocumento
    String numeroDocumento
    String foto
    LocalDate fechaNacimiento
    String celular
    String correo
    String direccion
    String segmento
    String estado
    BigDecimal ingresosMensuales
    BigDecimal limiteDiario
    String perfilRiesgo
  }
  class Dispositivo {
    String nombreEquipo
    String sistemaOperativo
    LocalDateTime fechaInscripcion
    LocalDateTime ultimaConexion
    String estado
  }
  class Sesion {
    LocalDateTime inicio
    LocalDateTime fin
    String ip
    String ciudad
    String resultado
  }
  class Cuenta {
    String numero
    String tipo
    LocalDate fechaApertura
    BigDecimal saldoDisponible
    BigDecimal saldoCanje
    Boolean exentaGmf
    String estado
  }
  class Bolsillo {
    String nombre
    String icono
    BigDecimal meta
    LocalDate fechaMeta
    BigDecimal saldo
  }
  class Movimiento {
    LocalDateTime fecha
    String descripcion
    String tipo
    String canal
    BigDecimal valor
    BigDecimal saldoResultante
    String referencia
  }
  class Transferencia {
    String origen
    String destino
    BigDecimal valor
    String descripcion
    String tipo
    LocalDate fechaProgramada
    String frecuencia
    String estado
  }
  class Comprobante {
    String numero
    String codigoQr
    LocalDateTime fecha
  }
  class LlaveBreB {
    String tipo
    String valor
    String cuentaAsociada
    String estado
  }
  class Destinatario {
    String alias
    String banco
    String tipoCuenta
    String numeroCuenta
    String foto
    LocalDateTime fechaInscripcion
  }
  class PagoFactura {
    String convenio
    String referencia
    BigDecimal valor
    LocalDate fechaVencimiento
    String estado
  }
  class Recarga {
    String operador
    String celular
    BigDecimal valor
    LocalDateTime fecha
  }
  class Tarjeta {
    String franquicia
    String tipo
    String ultimos4
    String diseno
    LocalDate vencimiento
    BigDecimal cupoTotal
    BigDecimal cupoDisponible
    BigDecimal tasaEa
    String estado
  }
  class Compra {
    String comercio
    String categoria
    String ciudad
    LocalDateTime fecha
    BigDecimal valor
    Integer cuotas
    Boolean internacional
    BigDecimal tasaEa
  }
  class CuotaCompra {
    Integer numero
    BigDecimal capital
    BigDecimal interes
    LocalDate fechaCobro
    String estado
  }
  class Credito {
    String tipo
    BigDecimal monto
    Integer plazoMeses
    BigDecimal tasaEa
    LocalDate fechaDesembolso
    String estado
    String soporte
    Boolean reducePlazo
  }
  class CuotaCredito {
    Integer numero
    LocalDate fecha
    BigDecimal capital
    BigDecimal interes
    BigDecimal seguro
    BigDecimal saldoDespues
    String estado
  }
  class PagoCuota {
    LocalDate fecha
    BigDecimal valor
    String canal
  }
  class ParticipacionFondo {
    String fondo
    String perfilRiesgo
    String imagen
    BigDecimal valorUnidad
    BigDecimal valorUnidad30
    BigDecimal valorUnidad365
    BigDecimal unidades
    Boolean advertenciaAceptada
  }
  class MovimientoFondo {
    String tipo
    LocalDate fecha
    BigDecimal valor
  }
  class Cdt {
    BigDecimal monto
    Integer plazoDias
    BigDecimal tasaEa
    LocalDate fechaApertura
    LocalDate fechaVencimiento
    Boolean renovacionAutomatica
    String estado
  }
  class Certificado {
    String tipo
    LocalDate fecha
    String sello
    String observaciones
  }
  class Solicitud {
    String tipo
    String descripcion
    LocalDate fecha
    String asesor
    String estado
    String respuesta
    LocalDate fechaCierre
    String adjunto
  }
  class NotaSeguimiento {
    LocalDateTime fecha
    String autor
    String nota
  }
  Cliente "1" --> "*" Dispositivo
  Dispositivo "1" --> "*" Sesion
  Cliente "1" --> "*" Cuenta
  Cuenta "1" --> "*" Bolsillo
  Cuenta "1" --> "*" Movimiento
  Cliente "1" --> "*" Transferencia
  Transferencia "1" --> "*" Comprobante
  Cliente "1" --> "*" LlaveBreB
  Cliente "1" --> "*" Destinatario
  Cliente "1" --> "*" PagoFactura
  Cliente "1" --> "*" Recarga
  Cliente "1" --> "*" Tarjeta
  Tarjeta "1" --> "*" Compra
  Compra "1" --> "*" CuotaCompra
  Cliente "1" --> "*" Credito
  Credito "1" --> "*" CuotaCredito
  CuotaCredito "1" --> "*" PagoCuota
  Cliente "1" --> "*" ParticipacionFondo
  ParticipacionFondo "1" --> "*" MovimientoFondo
  Cliente "1" --> "*" Cdt
  Cliente "1" --> "*" Certificado
  Cliente "1" --> "*" Solicitud
  Solicitud "1" --> "*" NotaSeguimiento
```
