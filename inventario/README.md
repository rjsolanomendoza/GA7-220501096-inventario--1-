# 📦 Sistema de Gestión de Inventario
### Proyecto SENA - GA7-220501096

---

## 📋 Descripción

Sistema web de gestión de inventario desarrollado con **Java 17** y **Spring Boot 3.2**, que expone una API REST para administrar categorías y productos, incluyendo control de stock en tiempo real.

---

## 🎯 Actividades Cubiertas

| Actividad | Código | Descripción |
|-----------|--------|-------------|
| AA1 | GA7-220501096-AA1-EV04 | Control de versiones con Git/GitHub |
| AA2 | GA7-220501096-AA2-EV01 | Estándares de codificación Java |
| AA3 | GA7-220501096-AA3-EV01 | Módulos Stand-alone, Web y Móvil |
| AA5 | GA7-220501096-AA5-EV03 | Servicios Web REST |

---

## 🛠️ Tecnologías

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA** (persistencia)
- **H2 Database** (desarrollo en memoria)
- **MySQL** (producción)
- **Lombok** (reducción de boilerplate)
- **SpringDoc OpenAPI 2.3** (Swagger UI)
- **JUnit 5 + Mockito** (pruebas unitarias)
- **Maven** (gestor de dependencias)

---

## 🚀 Cómo Ejecutar

### Requisitos
- Java 17+
- Maven 3.8+

### Pasos

```bash
# 1. Clonar el repositorio (AA1)
git clone https://github.com/TU_USUARIO/inventario-sena.git
cd inventario-sena

# 2. Compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080/api`

---

## 📡 Endpoints de la API (AA5 - Servicios Web)

### Categorías — `/api/categorias`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/categorias` | Listar todas las categorías |
| GET | `/api/categorias/activas` | Listar solo categorías activas |
| GET | `/api/categorias/{id}` | Obtener categoría por ID |
| POST | `/api/categorias` | Crear nueva categoría |
| PUT | `/api/categorias/{id}` | Actualizar categoría |
| DELETE | `/api/categorias/{id}` | Eliminar categoría |

### Productos — `/api/productos`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/productos` | Listar productos (con filtros opcionales) |
| GET | `/api/productos/{id}` | Obtener producto por ID |
| GET | `/api/productos/sku/{sku}` | Obtener producto por SKU |
| GET | `/api/productos/stock-bajo` | Productos con stock crítico |
| GET | `/api/productos/valor-inventario` | Valor total del inventario |
| POST | `/api/productos` | Crear nuevo producto |
| PUT | `/api/productos/{id}` | Actualizar producto |
| PATCH | `/api/productos/{id}/stock` | Registrar entrada/salida de stock |
| DELETE | `/api/productos/{id}` | Eliminar (desactivar) producto |

---

## 📄 Formato de Respuesta Estándar (AA2)

Todas las respuestas siguen el mismo envelope:

```json
{
  "success": true,
  "mensaje": "Producto creado exitosamente",
  "data": { ... },
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## 📝 Ejemplos de Uso

### Crear una categoría
```http
POST /api/categorias
Content-Type: application/json

{
  "nombre": "Electrónica",
  "descripcion": "Equipos y dispositivos electrónicos",
  "activa": true
}
```

### Crear un producto
```http
POST /api/productos
Content-Type: application/json

{
  "nombre": "Laptop Dell Inspiron",
  "sku": "ELEC-001",
  "precio": 2500000.00,
  "stock": 10,
  "stockMinimo": 3,
  "categoriaId": 1
}
```

### Registrar entrada de stock
```http
PATCH /api/productos/1/stock
Content-Type: application/json

{
  "cantidad": 20,
  "tipo": "ENTRADA"
}
```

### Registrar salida de stock
```http
PATCH /api/productos/1/stock
Content-Type: application/json

{
  "cantidad": 5,
  "tipo": "SALIDA"
}
```

---

## 🗂️ Estructura del Proyecto (AA3 - Módulos)

```
inventario/
├── src/
│   ├── main/
│   │   ├── java/com/sena/inventario/
│   │   │   ├── InventarioApplication.java   # Punto de entrada
│   │   │   ├── controller/                  # Módulo Web (REST)
│   │   │   │   ├── CategoriaController.java
│   │   │   │   └── ProductoController.java
│   │   │   ├── service/                     # Lógica de negocio
│   │   │   │   ├── CategoriaService.java
│   │   │   │   └── ProductoService.java
│   │   │   ├── repository/                  # Acceso a datos (JPA)
│   │   │   │   ├── CategoriaRepository.java
│   │   │   │   └── ProductoRepository.java
│   │   │   ├── model/                       # Entidades JPA
│   │   │   │   ├── Categoria.java
│   │   │   │   └── Producto.java
│   │   │   ├── dto/                         # Objetos de transferencia
│   │   │   │   ├── ApiResponse.java
│   │   │   │   ├── CategoriaDTO.java
│   │   │   │   └── ProductoDTO.java
│   │   │   ├── exception/                   # Manejo de errores
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── NegocioException.java
│   │   │   │   └── RecursoNoEncontradoException.java
│   │   │   └── config/                      # Configuración
│   │   │       ├── DataInitializer.java
│   │   │       └── OpenApiConfig.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                                # Pruebas unitarias (AA2)
│       └── java/com/sena/inventario/
│           ├── CategoriaServiceTest.java
│           └── ProductoServiceTest.java
└── pom.xml
```

---

## 🔧 Herramientas de Versionamiento (AA1)

### Configuración inicial de Git

```bash
# Configurar identidad
git config --global user.name "Tu Nombre"
git config --global user.email "tu@email.com"

# Inicializar repositorio
git init
git add .
git commit -m "feat: estructura inicial del proyecto de inventario"

# Conectar con GitHub
git remote add origin https://github.com/TU_USUARIO/inventario-sena.git
git branch -M main
git push -u origin main
```

### Flujo de trabajo Git recomendado

```bash
# Crear rama para nueva funcionalidad
git checkout -b feature/modulo-productos

# Commits descriptivos
git add src/main/java/com/sena/inventario/model/Producto.java
git commit -m "feat: agregar entidad Producto con validaciones"

git add src/main/java/com/sena/inventario/service/ProductoService.java
git commit -m "feat: implementar servicio de negocio para productos"

git add src/test/
git commit -m "test: agregar pruebas unitarias para ProductoService"

# Integrar rama
git checkout main
git merge feature/modulo-productos
git push origin main
```

### Convención de mensajes de commit

| Prefijo | Uso |
|---------|-----|
| `feat:` | Nueva funcionalidad |
| `fix:` | Corrección de errores |
| `test:` | Pruebas |
| `docs:` | Documentación |
| `refactor:` | Refactorización sin cambios funcionales |
| `config:` | Cambios de configuración |

---

## 🌐 Herramientas de Desarrollo

| Herramienta | URL | Descripción |
|-------------|-----|-------------|
| Swagger UI | `http://localhost:8080/api/swagger-ui.html` | Documentación interactiva API |
| H2 Console | `http://localhost:8080/api/h2-console` | Consola base de datos (dev) |
| API Docs JSON | `http://localhost:8080/api/api-docs` | Especificación OpenAPI |

---

## ✅ Estándares de Codificación Aplicados (AA2)

- ✔ Nomenclatura **camelCase** para variables y métodos
- ✔ Nomenclatura **PascalCase** para clases
- ✔ Documentación **Javadoc** en todas las clases y métodos públicos
- ✔ Patrón **DTO** para separar capas
- ✔ Patrón **Repository** para acceso a datos
- ✔ Patrón **Service** para lógica de negocio
- ✔ Manejo centralizado de excepciones
- ✔ Validaciones con **Bean Validation** (`@NotNull`, `@Size`, etc.)
- ✔ Logging con **SLF4J** (`@Slf4j`)
- ✔ Pruebas unitarias con patrón **AAA** (Arrange-Act-Assert)

---

## 👨‍💻 Autor

**Aprendiz SENA**  
Programa: Análisis y Desarrollo de Software  
Ficha: GA7-220501096
