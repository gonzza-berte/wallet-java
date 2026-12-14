# CLAUDE.md

Contexto y estado del proyecto para Claude Code. Mantener actualizado a medida que avanza el proyecto.

## Proyecto

**wallet-java**: backend de una billetera virtual (wallet) en Java.

## Estado actual (2026-12-14)

- **Fase:** inicialización. Todavía no hay código fuente.
- **Rama activa:** `chore/maven-setup` (configuración inicial de Maven). Rama principal: `main`.
- **Commits:** solo `Initial commit` (LICENSE + `.gitignore`).
- **Estructura:**
  ```
  wallet-java/
  ├── .gitignore
  ├── LICENSE
  └── wallet-api/     # módulo de la API (vacío, sin pom.xml aún)
  ```

## Próximos pasos

- [ ] Crear `pom.xml` (padre en la raíz y/o en `wallet-api/`)
- [ ] Definir versión de Java y framework (p. ej. Spring Boot)
- [ ] Estructura de paquetes base (`src/main/java`, `src/test/java`)
- [ ] Agregar `target/` e `.idea/` al `.gitignore`
- [ ] Agregar `README.md`

## Decisiones pendientes

- Versión de Java
- Framework web
- Base de datos y herramienta de migraciones
- Proyecto multi-módulo o módulo único

## Comandos

> Completar cuando exista el `pom.xml`.

```bash
mvn clean install   # compilar y testear
mvn test            # solo tests
```

## Convenciones

- Ramas con prefijo de tipo: `chore/`, `feat/`, `fix/`.
- No commitear directamente en `main`; trabajar en rama y abrir PR.
