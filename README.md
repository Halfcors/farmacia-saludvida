# Farmacia SaludVida - Sistema de Gestión

## Desarrollo de Software I | Universidad Israel | 2026-2027

**Estudiante:** Dáryl Morales López

---

## Descripción

Sistema REST para la gestión integral de una cadena de farmacias, desarrollado con **Spring Boot** y **Arquitectura Limpia (Clean Architecture)**.

---

## Arquitectura Limpia

```
com.uisrael.demo
├── domain/
│   ├── model/          ← Entidades de dominio (JPA)
│   └── repository/     ← Interfaces de repositorio (puertos)
├── application/
│   └── service/        ← Casos de uso / lógica de negocio
│       └── impl/       ← Implementaciones de servicios
└── infrastructure/
    └── web/            ← Controladores REST
```

---

## Tecnologías

| Tecnología | Versión |
|-----------|---------|
| Java | 17 |
| Spring Boot | 4.0.0 |
| Spring Data JPA | - |
| PostgreSQL | - |
| Lombok | - |
| Maven | - |

---

## Entidades del Dominio

Basadas en las **12 Historias de Usuario**:

| Entidad | HU Relacionadas | Descripción |
|---------|----------------|-------------|
| `Medicamento` | HU-001, HU-002 | Catálogo de medicamentos |
| `Categoria` | HU-001 | Categorías de medicamentos |
| `Laboratorio` | HU-010 | Laboratorios proveedores |
| `Farmacia` | HU-004, HU-005 | Puntos de venta |
| `Stock` | HU-004, HU-005 | Inventario por farmacia |
| `MovimientoInventario` | HU-004 | Historial de movimientos |
| `Cliente` | HU-006, HU-007 | Clientes (FRECUENTE/OCASIONAL/INSTITUCIONAL) |
| `Pedido` | HU-008, HU-009 | Pedidos de venta |
| `DetallePedido` | HU-008 | Líneas de cada pedido |
| `Ruta` | HU-011 | Rutas de distribución |
| `Vehiculo` | HU-011 | Vehículos de reparto |
| `Usuario` | HU-012 | Usuarios del sistema |
| `Rol` | HU-012 | Roles: ADMINISTRADOR, VENDEDOR, RESPONSABLE_FARMACIA, DISTRIBUCION |

---

## Endpoints REST

| Módulo | Base URL | Métodos |
|--------|----------|---------|
| Medicamentos | `/api/medicamentos` | GET, POST, PUT, DELETE |
| Categorías | `/api/categorias` | GET, POST, PUT, DELETE |
| Clientes | `/api/clientes` | GET, POST, PUT, PATCH, DELETE |
| Pedidos | `/api/pedidos` | GET, POST, PATCH (avanzar/cancelar) |
| Stock | `/api/stock` | GET, POST, PUT, PATCH |
| Usuarios | `/api/usuarios` | GET, POST, PUT, PATCH |

---

## Configuración

```properties
# application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/farmacia_saludvida
spring.datasource.username=postgres
spring.datasource.password=postgres123
server.port=8081
```

---

## Ejecución

```bash
# Compilar y ejecutar
./mvnw spring-boot:run
```

---

## Historias de Usuario Implementadas

- ✅ HU-001: Registrar medicamento
- ✅ HU-002: Consultar medicamentos
- ✅ HU-003: Alertar medicamentos por vencer (próximos 30 días)
- ✅ HU-004: Registrar stock por farmacia
- ✅ HU-005: Consultar disponibilidad entre farmacias
- ✅ HU-006: Registrar cliente
- ✅ HU-007: Segmentar clientes automáticamente
- ✅ HU-008: Crear pedido de venta
- ✅ HU-009: Gestionar estados de pedido
- ✅ HU-010: Registrar laboratorio proveedor
- ✅ HU-011: Asignar ruta de distribución
- ✅ HU-012: Gestionar usuarios del sistema
