# java/ — proyecto Maven del módulo 5.1

Proyecto Java para practicar Git en VS Code: ramas, conflictos en código y tests.
Lleva el **Maven Wrapper**, así que solo necesita el **JDK 21** (no hace falta instalar Maven).

## Uso (PowerShell, desde esta carpeta)

```powershell
.\mvnw.cmd test      # la primera vez descarga Maven 3.10.2; después compila y pasa los tests
```

En VS Code: abrid la **raíz del repositorio** (`code .`); la extensión de Java encuentra este
`pom.xml` sola. Los tests también se lanzan desde el panel **Testing**.

## Qué hay

```text
java/
├── pom.xml                  eus.tartanga:curso-java · Java 17 · JUnit 5
├── mvnw, mvnw.cmd, .mvn/    Maven Wrapper (Linux/macOS y Windows)
├── .gitignore               target/ y ficheros de cada IDE
└── src/
    ├── main/java/eus/tartanga/   Notas.java, App.java
    └── test/java/eus/tartanga/   NotasTest.java
```

Las prácticas se hacen en ramas propias (`java-<nombre>`, `pareja-<a>-<b>`). **Nunca en `main`.**
