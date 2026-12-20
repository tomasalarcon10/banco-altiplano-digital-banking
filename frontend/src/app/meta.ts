// Generated from the project specification: entities, fields, modules and KPIs drive every screen.
import { Brand, EntityMeta, Kpi, ModuleMeta } from './types';

export const BRAND: Brand = {
  "title": "Banco Altiplano",
  "tagline": "Banca digital completa: app, sucursal virtual y back-office en una sola plataforma.",
  "context": "1,2 millones de clientes, 80 oficinas y una app de 2,1 estrellas: cada producto vivía en un sistema distinto. Ahora saldos, bolsillos, Bre-B, tarjetas, créditos, inversiones, certificados y atención están en un solo lugar.",
  "color": "#0B4F6C",
  "accent": "#F2A541"
};

export const MODULES: ModuleMeta[] = [
  {
    "key": "clientes",
    "name": "Clientes y seguridad",
    "desc": "Conocer al cliente, sus dispositivos de confianza y cada intento de ingreso.",
    "root": "Cliente"
  },
  {
    "key": "cuentas",
    "name": "Cuentas y bolsillos",
    "desc": "Ver saldos, bolsillos de ahorro y movimientos con el GMF del mes.",
    "root": "Cuenta"
  },
  {
    "key": "transferencias",
    "name": "Transferencias y Bre-B",
    "desc": "Transferir por llave Bre-B o a cuentas inscritas, pagar facturas y recargar.",
    "root": "Transferencia"
  },
  {
    "key": "tarjetas",
    "name": "Tarjetas",
    "desc": "Cupos, compras en cuotas, pago mínimo y extracto de cada tarjeta.",
    "root": "Tarjeta"
  },
  {
    "key": "creditos",
    "name": "Créditos",
    "desc": "Simular, solicitar y pagar créditos con su plan de pagos y la consulta a centrales de riesgo.",
    "root": "Credito"
  },
  {
    "key": "inversiones",
    "name": "Inversiones y certificados",
    "desc": "CDT, fondos de inversión colectiva y certificados en PDF.",
    "root": "ParticipacionFondo"
  },
  {
    "key": "atencion",
    "name": "Atención (back-office)",
    "desc": "Solicitudes y reclamos con su seguimiento, tiempos de respuesta y escalamiento.",
    "root": "Solicitud"
  }
];

export const ENTITIES: EntityMeta[] = [
  {
    "name": "Cliente",
    "plural": "clientes",
    "label": "Cliente",
    "parent": null,
    "module": "clientes",
    "title": "nombre",
    "children": [
      "Dispositivo",
      "Cuenta",
      "Transferencia",
      "LlaveBreB",
      "Destinatario",
      "PagoFactura",
      "Recarga",
      "Tarjeta",
      "Credito",
      "ParticipacionFondo",
      "Cdt",
      "Certificado",
      "Solicitud"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "tipoDocumento",
        "label": "Tipo de documento",
        "type": "E",
        "options": [
          "CC",
          "CE",
          "PA"
        ]
      },
      {
        "name": "numeroDocumento",
        "label": "Número de documento",
        "type": "S"
      },
      {
        "name": "foto",
        "label": "Foto",
        "type": "IMG"
      },
      {
        "name": "fechaNacimiento",
        "label": "Fecha de nacimiento",
        "type": "D"
      },
      {
        "name": "celular",
        "label": "Celular",
        "type": "S"
      },
      {
        "name": "correo",
        "label": "Correo",
        "type": "S"
      },
      {
        "name": "direccion",
        "label": "Dirección",
        "type": "S"
      },
      {
        "name": "segmento",
        "label": "Segmento",
        "type": "E",
        "options": [
          "personal",
          "preferencial",
          "emprendedor"
        ]
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activo",
          "bloqueado",
          "inactivo"
        ]
      },
      {
        "name": "ingresosMensuales",
        "label": "Ingresos mensuales",
        "type": "M"
      },
      {
        "name": "limiteDiario",
        "label": "Límite diario de transferencias",
        "type": "M"
      },
      {
        "name": "perfilRiesgo",
        "label": "Perfil de riesgo",
        "type": "E",
        "options": [
          "conservador",
          "moderado",
          "agresivo"
        ]
      }
    ]
  },
  {
    "name": "Dispositivo",
    "plural": "dispositivos",
    "label": "Dispositivo",
    "parent": "Cliente",
    "module": "clientes",
    "title": "nombreEquipo",
    "children": [
      "Sesion"
    ],
    "fields": [
      {
        "name": "nombreEquipo",
        "label": "Nombre del equipo",
        "type": "S"
      },
      {
        "name": "sistemaOperativo",
        "label": "Sistema operativo",
        "type": "E",
        "options": [
          "Android",
          "iOS",
          "Windows",
          "macOS"
        ]
      },
      {
        "name": "fechaInscripcion",
        "label": "Fecha de inscripción",
        "type": "TS"
      },
      {
        "name": "ultimaConexion",
        "label": "Última conexión",
        "type": "TS"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "confiable",
          "revocado"
        ]
      }
    ]
  },
  {
    "name": "Sesion",
    "plural": "sesiones",
    "label": "Sesión",
    "parent": "Dispositivo",
    "module": "clientes",
    "title": "inicio",
    "children": [],
    "fields": [
      {
        "name": "inicio",
        "label": "Inicio",
        "type": "TS"
      },
      {
        "name": "fin",
        "label": "Fin",
        "type": "TS"
      },
      {
        "name": "ip",
        "label": "IP",
        "type": "S"
      },
      {
        "name": "ciudad",
        "label": "Ciudad aproximada",
        "type": "S"
      },
      {
        "name": "resultado",
        "label": "Resultado",
        "type": "E",
        "options": [
          "exitosa",
          "clave errada",
          "bloqueada"
        ]
      }
    ]
  },
  {
    "name": "Cuenta",
    "plural": "cuentas",
    "label": "Cuenta",
    "parent": "Cliente",
    "module": "cuentas",
    "title": "numero",
    "children": [
      "Bolsillo",
      "Movimiento"
    ],
    "fields": [
      {
        "name": "numero",
        "label": "Número",
        "type": "S"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "ahorros",
          "corriente"
        ]
      },
      {
        "name": "fechaApertura",
        "label": "Fecha de apertura",
        "type": "D"
      },
      {
        "name": "saldoDisponible",
        "label": "Saldo disponible",
        "type": "M"
      },
      {
        "name": "saldoCanje",
        "label": "Saldo en canje",
        "type": "M"
      },
      {
        "name": "exentaGmf",
        "label": "Exenta de GMF (4x1000)",
        "type": "B"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activa",
          "embargada",
          "inactiva",
          "cancelada"
        ]
      }
    ]
  },
  {
    "name": "Bolsillo",
    "plural": "bolsillos",
    "label": "Bolsillo",
    "parent": "Cuenta",
    "module": "cuentas",
    "title": "nombre",
    "children": [],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "icono",
        "label": "Ícono",
        "type": "IMG"
      },
      {
        "name": "meta",
        "label": "Meta de ahorro",
        "type": "M"
      },
      {
        "name": "fechaMeta",
        "label": "Fecha meta",
        "type": "D"
      },
      {
        "name": "saldo",
        "label": "Saldo",
        "type": "M"
      }
    ]
  },
  {
    "name": "Movimiento",
    "plural": "movimientos",
    "label": "Movimiento",
    "parent": "Cuenta",
    "module": "cuentas",
    "title": "descripcion",
    "children": [],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha y hora",
        "type": "TS"
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "S"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "débito",
          "crédito"
        ]
      },
      {
        "name": "canal",
        "label": "Canal",
        "type": "E",
        "options": [
          "app",
          "sucursal virtual",
          "cajero",
          "oficina",
          "Bre-B"
        ]
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "saldoResultante",
        "label": "Saldo resultante",
        "type": "M"
      },
      {
        "name": "referencia",
        "label": "Referencia del comprobante",
        "type": "S"
      }
    ]
  },
  {
    "name": "Transferencia",
    "plural": "transferencias",
    "label": "Transferencia",
    "parent": "Cliente",
    "module": "transferencias",
    "title": "descripcion",
    "children": [
      "Comprobante"
    ],
    "fields": [
      {
        "name": "origen",
        "label": "Cuenta origen",
        "type": "S"
      },
      {
        "name": "destino",
        "label": "Destino (cuenta o llave)",
        "type": "S"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "S"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "entre mis cuentas",
          "a terceros del banco",
          "a otros bancos",
          "Bre-B"
        ]
      },
      {
        "name": "fechaProgramada",
        "label": "Fecha programada",
        "type": "D"
      },
      {
        "name": "frecuencia",
        "label": "Frecuencia",
        "type": "E",
        "options": [
          "única",
          "semanal",
          "mensual"
        ]
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "procesada",
          "programada",
          "rechazada",
          "reversada"
        ]
      }
    ]
  },
  {
    "name": "Comprobante",
    "plural": "comprobantes",
    "label": "Comprobante",
    "parent": "Transferencia",
    "module": "transferencias",
    "title": "numero",
    "children": [],
    "fields": [
      {
        "name": "numero",
        "label": "Número único",
        "type": "S"
      },
      {
        "name": "codigoQr",
        "label": "Código QR de verificación",
        "type": "IMG"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "TS"
      }
    ]
  },
  {
    "name": "LlaveBreB",
    "plural": "llaves-breb",
    "label": "Llave Bre-B",
    "parent": "Cliente",
    "module": "transferencias",
    "title": "valor",
    "children": [],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "cédula",
          "celular",
          "correo",
          "alfanumérica"
        ]
      },
      {
        "name": "valor",
        "label": "Valor de la llave",
        "type": "S"
      },
      {
        "name": "cuentaAsociada",
        "label": "Cuenta asociada",
        "type": "S"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activa",
          "inactiva"
        ]
      }
    ]
  },
  {
    "name": "Destinatario",
    "plural": "destinatarios",
    "label": "Destinatario",
    "parent": "Cliente",
    "module": "transferencias",
    "title": "alias",
    "children": [],
    "fields": [
      {
        "name": "alias",
        "label": "Alias",
        "type": "S"
      },
      {
        "name": "banco",
        "label": "Banco",
        "type": "S"
      },
      {
        "name": "tipoCuenta",
        "label": "Tipo",
        "type": "E",
        "options": [
          "ahorros",
          "corriente",
          "llave Bre-B"
        ]
      },
      {
        "name": "numeroCuenta",
        "label": "Número de cuenta o llave",
        "type": "S"
      },
      {
        "name": "foto",
        "label": "Foto o ícono",
        "type": "IMG"
      },
      {
        "name": "fechaInscripcion",
        "label": "Fecha de inscripción",
        "type": "TS"
      }
    ]
  },
  {
    "name": "PagoFactura",
    "plural": "pagos-facturas",
    "label": "Pago de factura",
    "parent": "Cliente",
    "module": "transferencias",
    "title": "convenio",
    "children": [],
    "fields": [
      {
        "name": "convenio",
        "label": "Convenio",
        "type": "S"
      },
      {
        "name": "referencia",
        "label": "Referencia",
        "type": "S"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "fechaVencimiento",
        "label": "Fecha de vencimiento",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pagada",
          "pendiente"
        ]
      }
    ]
  },
  {
    "name": "Recarga",
    "plural": "recargas",
    "label": "Recarga",
    "parent": "Cliente",
    "module": "transferencias",
    "title": "celular",
    "children": [],
    "fields": [
      {
        "name": "operador",
        "label": "Operador",
        "type": "E",
        "options": [
          "Claro",
          "Movistar",
          "Tigo",
          "WOM"
        ]
      },
      {
        "name": "celular",
        "label": "Celular",
        "type": "S"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "TS"
      }
    ]
  },
  {
    "name": "Tarjeta",
    "plural": "tarjetas",
    "label": "Tarjeta",
    "parent": "Cliente",
    "module": "tarjetas",
    "title": "ultimos4",
    "children": [
      "Compra"
    ],
    "fields": [
      {
        "name": "franquicia",
        "label": "Franquicia",
        "type": "E",
        "options": [
          "Visa",
          "Mastercard",
          "American Express"
        ]
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "crédito",
          "débito"
        ]
      },
      {
        "name": "ultimos4",
        "label": "Últimos cuatro dígitos",
        "type": "S"
      },
      {
        "name": "diseno",
        "label": "Diseño",
        "type": "IMG"
      },
      {
        "name": "vencimiento",
        "label": "Fecha de vencimiento",
        "type": "D"
      },
      {
        "name": "cupoTotal",
        "label": "Cupo total",
        "type": "M"
      },
      {
        "name": "cupoDisponible",
        "label": "Cupo disponible",
        "type": "M"
      },
      {
        "name": "tasaEa",
        "label": "Tasa efectiva anual",
        "type": "R"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activa",
          "bloqueada temporalmente",
          "bloqueada definitivamente",
          "cancelada"
        ]
      }
    ]
  },
  {
    "name": "Compra",
    "plural": "compras",
    "label": "Compra",
    "parent": "Tarjeta",
    "module": "tarjetas",
    "title": "comercio",
    "children": [
      "CuotaCompra"
    ],
    "fields": [
      {
        "name": "comercio",
        "label": "Comercio",
        "type": "S"
      },
      {
        "name": "categoria",
        "label": "Categoría",
        "type": "E",
        "options": [
          "mercado",
          "restaurantes",
          "viajes",
          "tecnología",
          "salud",
          "otros"
        ]
      },
      {
        "name": "ciudad",
        "label": "Ciudad",
        "type": "S"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "TS"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "cuotas",
        "label": "Número de cuotas",
        "type": "I"
      },
      {
        "name": "internacional",
        "label": "Compra internacional",
        "type": "B"
      },
      {
        "name": "tasaEa",
        "label": "Tasa efectiva anual",
        "type": "R"
      }
    ]
  },
  {
    "name": "CuotaCompra",
    "plural": "cuotas-compras",
    "label": "Cuota de compra",
    "parent": "Compra",
    "module": "tarjetas",
    "title": "numero",
    "children": [],
    "fields": [
      {
        "name": "numero",
        "label": "Número",
        "type": "I"
      },
      {
        "name": "capital",
        "label": "Capital",
        "type": "M"
      },
      {
        "name": "interes",
        "label": "Interés",
        "type": "M"
      },
      {
        "name": "fechaCobro",
        "label": "Fecha de cobro",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pendiente",
          "pagada"
        ]
      }
    ]
  },
  {
    "name": "Credito",
    "plural": "creditos",
    "label": "Crédito",
    "parent": "Cliente",
    "module": "creditos",
    "title": "tipo",
    "children": [
      "CuotaCredito"
    ],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "libre inversión",
          "libranza",
          "vehículo",
          "vivienda"
        ]
      },
      {
        "name": "monto",
        "label": "Monto desembolsado",
        "type": "M"
      },
      {
        "name": "plazoMeses",
        "label": "Plazo (meses)",
        "type": "I"
      },
      {
        "name": "tasaEa",
        "label": "Tasa efectiva anual",
        "type": "R"
      },
      {
        "name": "fechaDesembolso",
        "label": "Fecha de desembolso",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "al día",
          "en estudio",
          "aprobado",
          "en mora",
          "pagado"
        ]
      },
      {
        "name": "soporte",
        "label": "Foto del bien o soporte",
        "type": "IMG"
      },
      {
        "name": "reducePlazo",
        "label": "Abonos extraordinarios reducen plazo",
        "type": "B"
      }
    ]
  },
  {
    "name": "CuotaCredito",
    "plural": "cuotas-creditos",
    "label": "Cuota de crédito",
    "parent": "Credito",
    "module": "creditos",
    "title": "numero",
    "children": [
      "PagoCuota"
    ],
    "fields": [
      {
        "name": "numero",
        "label": "Número",
        "type": "I"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "capital",
        "label": "Capital",
        "type": "M"
      },
      {
        "name": "interes",
        "label": "Interés",
        "type": "M"
      },
      {
        "name": "seguro",
        "label": "Seguro",
        "type": "M"
      },
      {
        "name": "saldoDespues",
        "label": "Saldo después del pago",
        "type": "M"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pagada",
          "pendiente",
          "vencida"
        ]
      }
    ]
  },
  {
    "name": "PagoCuota",
    "plural": "pagos-cuotas",
    "label": "Pago de cuota",
    "parent": "CuotaCredito",
    "module": "creditos",
    "title": "fecha",
    "children": [],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "canal",
        "label": "Canal",
        "type": "E",
        "options": [
          "app",
          "sucursal virtual",
          "oficina",
          "débito automático"
        ]
      }
    ]
  },
  {
    "name": "ParticipacionFondo",
    "plural": "participaciones-fondos",
    "label": "Participación en fondo",
    "parent": "Cliente",
    "module": "inversiones",
    "title": "fondo",
    "children": [
      "MovimientoFondo"
    ],
    "fields": [
      {
        "name": "fondo",
        "label": "Fondo",
        "type": "S"
      },
      {
        "name": "perfilRiesgo",
        "label": "Perfil de riesgo",
        "type": "E",
        "options": [
          "conservador",
          "moderado",
          "agresivo"
        ]
      },
      {
        "name": "imagen",
        "label": "Imagen",
        "type": "IMG"
      },
      {
        "name": "valorUnidad",
        "label": "Valor de la unidad hoy",
        "type": "M"
      },
      {
        "name": "valorUnidad30",
        "label": "Valor de la unidad hace 30 días",
        "type": "M"
      },
      {
        "name": "valorUnidad365",
        "label": "Valor de la unidad hace 365 días",
        "type": "M"
      },
      {
        "name": "unidades",
        "label": "Unidades",
        "type": "R"
      },
      {
        "name": "advertenciaAceptada",
        "label": "Advertencia de riesgo aceptada",
        "type": "B"
      }
    ]
  },
  {
    "name": "MovimientoFondo",
    "plural": "movimientos-fondos",
    "label": "Aporte o retiro",
    "parent": "ParticipacionFondo",
    "module": "inversiones",
    "title": "tipo",
    "children": [],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "aporte",
          "retiro"
        ]
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      }
    ]
  },
  {
    "name": "Cdt",
    "plural": "cdts",
    "label": "CDT",
    "parent": "Cliente",
    "module": "inversiones",
    "title": "monto",
    "children": [],
    "fields": [
      {
        "name": "monto",
        "label": "Monto",
        "type": "M"
      },
      {
        "name": "plazoDias",
        "label": "Plazo (días)",
        "type": "I"
      },
      {
        "name": "tasaEa",
        "label": "Tasa efectiva anual",
        "type": "R"
      },
      {
        "name": "fechaApertura",
        "label": "Fecha de apertura",
        "type": "D"
      },
      {
        "name": "fechaVencimiento",
        "label": "Fecha de vencimiento",
        "type": "D"
      },
      {
        "name": "renovacionAutomatica",
        "label": "Renovación automática",
        "type": "B"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "vigente",
          "redimido",
          "renovado"
        ]
      }
    ]
  },
  {
    "name": "Certificado",
    "plural": "certificados",
    "label": "Certificado",
    "parent": "Cliente",
    "module": "inversiones",
    "title": "tipo",
    "children": [],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "bancario",
          "retención en la fuente",
          "de saldos",
          "paz y salvo"
        ]
      },
      {
        "name": "fecha",
        "label": "Fecha de solicitud",
        "type": "D"
      },
      {
        "name": "sello",
        "label": "Sello digital",
        "type": "IMG"
      },
      {
        "name": "observaciones",
        "label": "Observaciones",
        "type": "T"
      }
    ]
  },
  {
    "name": "Solicitud",
    "plural": "solicitudes",
    "label": "Solicitud",
    "parent": "Cliente",
    "module": "atencion",
    "title": "tipo",
    "children": [
      "NotaSeguimiento"
    ],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "reclamo",
          "bloqueo",
          "desbloqueo",
          "aumento de cupo",
          "retiro sin tarjeta"
        ]
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "T"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "asesor",
        "label": "Asesor asignado",
        "type": "S"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "abierta",
          "en gestión",
          "escalada",
          "cerrada"
        ]
      },
      {
        "name": "respuesta",
        "label": "Respuesta al cliente",
        "type": "T"
      },
      {
        "name": "fechaCierre",
        "label": "Fecha de cierre",
        "type": "D"
      },
      {
        "name": "adjunto",
        "label": "Soporte adjunto",
        "type": "IMG"
      }
    ]
  },
  {
    "name": "NotaSeguimiento",
    "plural": "notas-seguimiento",
    "label": "Nota de seguimiento",
    "parent": "Solicitud",
    "module": "atencion",
    "title": "nota",
    "children": [],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "TS"
      },
      {
        "name": "autor",
        "label": "Autor",
        "type": "S"
      },
      {
        "name": "nota",
        "label": "Nota",
        "type": "T"
      }
    ]
  }
];

export const KPIS: Kpi[] = [
  {
    "label": "Clientes",
    "entity": "Cliente",
    "agg": "count"
  },
  {
    "label": "Saldo en cuentas",
    "entity": "Cuenta",
    "field": "saldoDisponible",
    "agg": "sum",
    "money": true
  },
  {
    "label": "Transferencias",
    "entity": "Transferencia",
    "agg": "count"
  },
  {
    "label": "Cartera de créditos",
    "entity": "Credito",
    "field": "monto",
    "agg": "sum",
    "money": true
  }
];
