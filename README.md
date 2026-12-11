# Exportación de Diagramas UML a SVG — Patrón Adapter

## 1. Problema y Caso de Uso
En mi proyecto personal de ingeniería de software, el módulo de documentación (`ClienteDocumentacionArquitectura`) necesita exportar diagramas UML en formato SVG mediante una operación simple (`exportarSvg(tituloDiagrama, contenidoXml)`). Sin embargo, ya existe un componente legado (`MotorGraficoLegado`) cuya firma es incompatible: exige `renderizarLienzoVectorial(String claveLienzo, int anchoPx, int altoPx, String cargaGrafica)`.

Este proyecto implementa en Java el patrón estructural **Adapter** mediante `ExportadorDiagrama` (interfaz objetivo), `AdaptadorMotorGraficoSvg` (adaptador) y `MotorGraficoLegado` (componente existente sin modificar).

---

## 2. Patrón Aplicado: Incompatibilidad, Roles y Limitación

### Incompatibilidad Resuelta
* La interfaz esperada por el cliente recibe el título del diagrama y el contenido XML/SVG en dos argumentos (`exportarSvg(String tituloDiagrama, String contenidoXml)`).
* El componente existente requiere cuatro parámetros con distinta semántica y tipos (`claveLienzo`, `anchoPx`, `altoPx` y `cargaGrafica` serializada), por lo que no puede invocarse directamente desde el cliente.

### Responsabilidades de Cada Rol
* **Cliente (`ClienteDocumentacionArquitectura`):** Invoca la interfaz objetivo `ExportadorDiagrama` y no depende de `MotorGraficoLegado`.
* **Adaptador (`AdaptadorMotorGraficoSvg`):** Implementa `ExportadorDiagrama`, mantiene una referencia a `MotorGraficoLegado`, normaliza la clave del lienzo, asigna dimensiones por defecto, arma la carga gráfica y delega la llamada sin modificar la clase existente.
* **Proveedor / Adaptee (`MotorGraficoLegado`):** Ejecuta el renderizado vectorial bajo su propia interfaz original, manteniéndose intacto.

### Principal Limitación de Agregar una Capa de Adaptación
* Añadir un adaptador introduce **indirección adicional y mayor complejidad estructural** si se acumulan múltiples adaptadores para distintos componentes o si las diferencias entre interfaces son tan profundas que la traducción requiere transformaciones costosas o pérdida de matices del modelo original.

---

## 3. Estructura de Carpetas
```text
proyecto-adapter-exportacion-uml/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/adaptador/
        ├── Main.java
        ├── adaptador/
        │   └── AdaptadorMotorGraficoSvg.java
        ├── cliente/
        │   └── ClienteDocumentacionArquitectura.java
        ├── objetivo/
        │   └── ExportadorDiagrama.java
        └── proveedor/
            └── MotorGraficoLegado.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. Sin dependencias externas ni conexión de red.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.adaptador.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.adaptador.Main
```
