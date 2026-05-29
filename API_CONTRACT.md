# Nodo Cívico — Contrato de API (Entregable 1)

## Base URL (propuesta)
```
https://api.nodocivico.app/v1
```

---

## Entidad principal: Reporte

### Esquema JSON
```json
{
  "id": 1,
  "titulo": "Luminaria dañada en la calle 12",
  "descripcion": "El poste de alumbrado frente al número 45 lleva 3 días sin funcionar.",
  "categoria": "Alumbrado",
  "prioridad": "Alta",
  "estado": "Abierto",
  "ubicacion": "Calle 12 #45, Sector Norte",
  "fecha": "13/05/2026",
  "sincronizado": false,
  "usuario_id": 101
}
```

### Campos
| Campo         | Tipo     | Descripción                                      |
|---------------|----------|--------------------------------------------------|
| id            | Integer  | Identificador único (autoincremental)            |
| titulo        | String   | Título corto descriptivo (requerido)             |
| descripcion   | String   | Descripción detallada de la incidencia           |
| categoria     | String   | Enum: Alumbrado / Aseo / Seguridad / Servicios / Vías / Otro |
| prioridad     | String   | Enum: Baja / Media / Alta                        |
| estado        | String   | Enum: Abierto / En proceso / Cerrado             |
| ubicacion     | String   | Dirección o descripción del lugar                |
| fecha         | String   | Fecha de creación (dd/MM/yyyy)                   |
| sincronizado  | Boolean  | false = pendiente de sincronizar con servidor    |
| usuario_id    | Integer  | ID del ciudadano que creó el reporte             |

---

## Endpoints (propuesta)

### GET /reportes
Lista todos los reportes del usuario autenticado.

**Respuesta:**
```json
{
  "status": "ok",
  "total": 12,
  "pendientes": 4,
  "data": [
    {
      "id": 1,
      "titulo": "Luminaria dañada en la calle 12",
      "categoria": "Alumbrado",
      "estado": "Abierto",
      "fecha": "13/05/2026"
    }
  ]
}
```

### GET /reportes/{id}
Obtiene el detalle completo de un reporte.

**Respuesta:**
```json
{
  "status": "ok",
  "data": {
    "id": 1,
    "titulo": "Luminaria dañada en la calle 12",
    "descripcion": "El poste de alumbrado frente al número 45...",
    "categoria": "Alumbrado",
    "prioridad": "Alta",
    "estado": "Abierto",
    "ubicacion": "Calle 12 #45, Sector Norte",
    "fecha": "13/05/2026",
    "sincronizado": true,
    "usuario_id": 101
  }
}
```

### POST /reportes
Crea un nuevo reporte.

**Body:**
```json
{
  "titulo": "Basura acumulada en el parque central",
  "descripcion": "Hay 4 bolsas de basura sin recoger desde hace 2 días.",
  "categoria": "Aseo",
  "prioridad": "Media",
  "ubicacion": "Parque Central, Sector Residencial"
}
```

**Respuesta:**
```json
{
  "status": "ok",
  "message": "Reporte creado exitosamente",
  "data": {
    "id": 13,
    "fecha": "13/05/2026",
    "estado": "Abierto",
    "sincronizado": true
  }
}
```

### PUT /reportes/{id}
Actualiza el estado de un reporte existente.

**Body:**
```json
{
  "estado": "En proceso"
}
```

**Respuesta:**
```json
{
  "status": "ok",
  "message": "Reporte actualizado"
}
```

### POST /reportes/sync
Sincroniza un lote de reportes guardados offline.

**Body:**
```json
{
  "reportes": [
    {
      "titulo": "Fuga de agua frente al bloque B",
      "descripcion": "...",
      "categoria": "Servicios públicos",
      "prioridad": "Alta",
      "ubicacion": "Bloque B, Sector Residencial",
      "fecha": "13/05/2026"
    }
  ]
}
```

**Respuesta:**
```json
{
  "status": "ok",
  "sincronizados": 1,
  "errores": 0
}
```

---

## Códigos de respuesta
| Código | Significado                  |
|--------|------------------------------|
| 200    | OK                           |
| 201    | Creado exitosamente          |
| 400    | Solicitud inválida           |
| 401    | No autenticado               |
| 404    | Recurso no encontrado        |
| 500    | Error interno del servidor   |

---

## Estrategia offline
- Los reportes se almacenan primero en Room (SQLite local).
- El campo `sincronizado = false` marca los pendientes.
- Al recuperar conexión, la app llama a `POST /reportes/sync` con el lote pendiente.
- El servidor responde con los IDs asignados y la app actualiza el flag local.
