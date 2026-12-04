<!-- ppt-master-schema: design-spec/v1 -->
# Implementación de Servidor Linux Arthemis SAC - Design Spec

## I. Project Information

| Item | Value |
| --- | --- |
| Project Name | arthemis_server |
| Canvas Format | PPT 16:9 (1920x1080) |
| Page Count | 14 |
| Primary Language | es |
| Target Audience | Docente y comité evaluador del curso de Sistemas Operativos |
| Communication Intent | Presentar el avance y desarrollo del proyecto final de administración de servidores Linux |
| Desired Audience Outcome | Comprender la arquitectura, configuración de seguridad, redes y administración de recursos implementada en Arthemis SAC |
| Core Message / Ask / Action | Demostrar la viabilidad y robustez del servidor Linux seguro implementado con NixOS para Arthemis SAC |
| Delivery Context | Presentación académica presencial o virtual |
| Artifact Afterlife | Archivo PPTX ejecutable para evaluación y defensa |
| Reading Mode | presentation |
| Content Strategy | balanced |
| Design Style | corporate-tech |
| AI Image Acquisition Path | not applicable |
| Generation Mode | continuous |
| Spec Refinement | disabled |
| Speaker Notes | enabled — workflow default |
| Custom Animations | enabled — workflow default |
| Narration Audio | disabled — workflow default |
| Created Date | 2026-11-29 |

## II. Canvas Specification

| Property | Value |
| --- | --- |
| Format | PPT 16:9 |
| Dimensions | 1920 × 1080 |
| viewBox | `0 0 1920 1080` |
| Margins | 80px |
| Content Area | 1760 × 920 |

## III. Visual Theme

### Theme Style

- **Mode**: custom
- **Visual style**: corporate-tech
- **Theme**: Enterprise Linux Infrastructure
- **Tone**: Professional, secure, technical

### Color Scheme

| Role | HEX | Purpose |
| --- | --- | --- |
| Background | `#F8FAFC` | Main slide background (light slate) |
| Secondary background | `#FFFFFF` | Card / container background |
| Primary | `#0F172A` | Primary headers and dark elements (slate-900) |
| Accent | `#2563EB` | Accent highlights and brand blue (blue-600) |
| Secondary accent | `#10B981` | Success / status green (emerald-500) |
| Body text | `#334155` | Body copy (slate-700) |
| Secondary text | `#64748B` | Captions, footnotes, metadata (slate-500) |
| Divider | `#E2E8F0` | Card borders and rules (slate-200) |

## IV. Typography System

### Font Plan

| Role | Character (Reference) | Primary | English if non-English | Fallback tail |
| --- | --- | --- | --- | --- |
| Title | sans-serif / bold | Arial | Arial | sans-serif |
| Body | sans-serif / regular | Arial | Arial | sans-serif |

- **Title stack**: Arial, sans-serif
- **Body stack**: Arial, sans-serif

### Font Size Hierarchy

| Purpose | Anchor Size (px) |
| --- | ---: |
| Body | 20 |
| Title | 40 |
| Subtitle | 20 |
| Annotation | 16 |

## V. Layout Principles

### Deck-wide Direction

- **Hierarchy direction**: Top-down structural scanning with strong focal card grouping.
- **Composition tendency**: Balanced asymmetric grid layouts.
- **Cross-page continuity**: Consistent header typography and bottom status bar across all slides.
- **Spacing posture**: Variable by page rhythm (anchor, dense, breathing).
- **Spacing anchors**: 80px page margin, 32px block gap, 24px column gutter, 12px corner radius, 1.5 body leading.

## VI. Icon Usage Specification

- **Primary bundled library**: none
- **Brand-logo library**: none

| Icon Path | Suitable Scenarios |
| --- | --- |

## VII. Visualization Reference List

| Page | Family | Template | Usage |
| --- | --- | --- | --- |

## VIII. Image Resource List

| Filename | Dimensions | Ratio | Purpose | Type | Image pattern | Crop Policy | Acquire Via | Status | Reference | text_policy | page_role |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| logo-utp.png | 2048x492 | 4.16 | University Logo | user | header branding | no-crop | user | Existing | UTP Logo | none | cover |
| fastfetch.png | 1158x557 | 2.08 | OS Version Info | user | spotlight frame | no-crop | user | Existing | Fastfetch output | none | evidence |
| cisco.png | 929x559 | 1.66 | Network Topology | user | hero diagram | no-crop | user | Existing | Cisco topology | none | network |
| subido.png | 985x696 | 1.42 | Server Monitoring | user | card preview | no-crop | user | Existing | Top monitoring | none | monitoring |

## IX. Content Outline

### Part 1: Introducción y Contexto

#### Slide 01 - Portada
- **Audience move**: Desconocimiento inicial → Interés y claridad sobre el proyecto de servidor Linux en Arthemis SAC.
- **Relationships**: membership=none
- **Composition**: Title-heavy hero layout with centered alignment, brand logo at top, and clean metadata grid at bottom.
- **Title**: Implementación de un Servidor Linux Seguro en Arthemis SAC
- **Core message**: Presentación del avance de proyecto final para la administración de servidores Linux.
- **Content**:
  - Universidad Tecnológica del Perú
  - Avance de Proyecto Final: Implementación de un Servidor Linux Seguro para la Administración de Recursos, Usuarios y Archivos en la Empresa Arthemis SAC
  - Curso: Sistemas Operativos
  - Integrante: Huatay Salcedo, Luis Elías (U24218809@utp.edu.pe)
  - Docente: Ing. José Antonio Espinal Teves
  - Modalidad: Proyecto Práctico | Año: 2026

#### Slide 02 - Introducción y Contexto
- **Audience move**: Comprensión del rol crítico de Linux y el contexto corporativo de Arthemis SAC.
- **Relationships**: contrast=none
- **Composition**: Two-column split layout with narrative text on left and key metrics/facts card on right.
- **Title**: Introducción y Contexto Organizacional
- **Core message**: Los sistemas operativos Linux son la base idónea para la infraestructura corporativa segura.
- **Content**:
  - Los sistemas operativos de servidor son vitales para la infraestructura tecnológica moderna.
  - Linux lidera el despliegue de servidores a nivel mundial con un 82% de participación de mercado.
  - Empresa Arthemis SAC: dedicada a servicios tecnológicos con aproximadamente 30 trabajadores en Administración, Sistemas y Ventas.
  - Necesidad imperativa de centralización y seguridad en la gestión de archivos y recursos.

#### Slide 03 - Problematización
- **Audience move**: Conciencia de las vulnerabilidades y limitaciones operativas actuales sin un servidor central.
- **Relationships**: order=sequence
- **Composition**: 3-card horizontal grid highlighting decentralized storage and lack of access control.
- **Title**: Problematización Operativa
- **Core message**: El almacenamiento descentralizado actual genera riesgos severos de pérdida y duplicidad de datos.
- **Content**:
  - Almacenamiento descentralizado: trabajadores guardan archivos en PCs aisladas y USBs, generando duplicidad y pérdida de información.
  - Falta de administración centralizada: ausencia de control de usuarios, permisos y recursos informáticos.
  - Riesgos de seguridad y pérdida de datos: carencia de respaldos periódicos y controles de acceso a documentos confidenciales.

#### Slide 04 - Problema General y Preguntas Específicas
- **Audience move**: Claridad sobre la pregunta central de investigación y los retos específicos a resolver.
- **Relationships**: parent=primary
- **Composition**: Asymmetric container layout separating the core question from bulleted specific questions.
- **Title**: Planteamiento del Problema
- **Core message**: ¿Cómo implementar un servidor Linux que administre de forma segura los recursos de Arthemis SAC?
- **Content**:
  - **Problema General**: ¿Cómo implementar un servidor Linux que permita administrar de manera segura los usuarios, archivos, permisos, procesos y recursos informáticos de la empresa Arthemis SAC?
  - **Preguntas Específicas**:
    - ¿Cómo organizar los usuarios del servidor por áreas (Administración, Sistemas, Ventas)?
    - ¿Cómo controlar el acceso a los directorios y recursos compartidos?
    - ¿Cómo monitorear el rendimiento de CPU, memoria y almacenamiento?
    - ¿Cómo automatizar copias de seguridad y aplicar seguridad básica?

#### Slide 05 - Objetivos del Proyecto
- **Audience move**: Alineación con los hitos y metas concretas planteados en el proyecto.
- **Relationships**: order=sequence
- **Composition**: Two-column layout contrasting general objective with structured specific milestones.
- **Title**: Objetivos del Proyecto
- **Core message**: Alcanzar una gestión centralizada, segura y eficiente de la infraestructura TI de Arthemis SAC.
- **Content**:
  - **Objetivo General**: Implementar un servidor Linux seguro para la gestión integral de usuarios, grupos, archivos, permisos y respaldos en Arthemis SAC.
  - **Objetivos Específicos**:
    - Configurar sistema operativo y entorno de servidor.
    - Crear usuarios y grupos por área organizativa.
    - Establecer permisos estrictos y carpetas compartidas.
    - Implementar monitoreo de recursos y respaldos automáticos.

### Part 2: Infraestructura Base y Sistema

#### Slide 06 - Entorno Tecnológico y Servidor Linux
- **Audience move**: Comprensión de las ventajas de NixOS frente a enfoques tradicionales.
- **Relationships**: contrast=none
- **Composition**: Card layout detailing platform advantages and virtualization context.
- **Title**: Entorno Tecnológico: NixOS
- **Core message**: NixOS proporciona reproducibilidad, estabilidad y seguridad declarativa superior para servidores.
- **Content**:
  - Elección de NixOS: plataforma basada en declaraciones puras, alta reproducibilidad y seguridad robusta.
  - Entorno de trabajo: ejecución nativa sobre hardware Linux optimizado para simulación empresarial eficiente.
  - Ventajas frente a esquemas tradicionales: configuración reproducible, control de paquetes transaccionales y gestión de servicios declarativa.

#### Slide 07 - Evidencia de Instalación del Sistema Operativo
- **Audience move**: Validación visual de la plataforma instalada y operativa.
- **Relationships**: membership=none
- **Composition**: Split layout with code/system specs on left and `fastfetch` preview on right.
- **Title**: Verificación del Sistema Operativo
- **Core message**: El entorno NixOS 26.05 está plenamente operativo y verificado mediante diagnósticos de sistema.
- **Content**:
  - Verificación del sistema mediante comandos de control (`cat /etc/os-release` y `fastfetch`).
  - Sistema operativo: NixOS 26.05 (Yarara).
  - Entorno verificado y listo para el despliegue de servicios empresariales.

#### Slide 08 - Gestión de Usuarios y Grupos
- **Audience move**: Entendimiento del modelo de control de acceso por departamentos.
- **Relationships**: order=sequence
- **Composition**: 3-column card grid representing Administración, Sistemas y Ventas.
- **Title**: Gestión de Usuarios y Grupos
- **Core message**: Organización departamental estructurada mediante grupos y usuarios dedicados.
- **Content**:
  - Creación de usuarios mediante comandos estándar de administración (`useradd`, `groupadd`).
  - Asignación por departamentos:
    - **Administración**: Gestión directiva y contable.
    - **Sistemas**: Administración técnica y soporte de red.
    - **Ventas**: Operaciones comerciales y atención al cliente.
  - Aislamiento de privilegios y control de membresía grupal.

#### Slide 09 - Estructura de Directorios y Permisos
- **Audience move**: Claridad sobre cómo se estructuran las carpetas compartidas y la seguridad de acceso.
- **Relationships**: parent=membership
- **Composition**: Tree structure visual layout with permission explanation cards.
- **Title**: Estructura de Directorios y Permisos
- **Core message**: Carpetas compartidas protegidas con permisos POSIX y control granular por áreas.
- **Content**:
  - Creación de directorios estructurados (`/srv/compartido`, carpetas por área).
  - Asignación de permisos POSIX y ACLs para restringir acceso cruzado no autorizado.
  - Garantía de confidencialidad e integridad de la información departamental en Arthemis SAC.

### Part 3: Redes y Administración

#### Slide 10 - Topología de Red e Inventario de Equipos
- **Audience move**: Comprensión visual y técnica de la arquitectura de red e inventario de nodos.
- **Relationships**: membership=none
- **Composition**: Large network diagram hero layout (`cisco.png`) with descriptive inventory sidebar.
- **Title**: Topología de Red e Inventario de Equipos
- **Core message**: La topología de red estructurada garantiza la conectividad y trazabilidad de los activos TI.
- **Content**:
  - Documentación completa de la topología de red virtualizada y conectividad de equipos.
  - Inventario de nodos: Servidor Linux central (NixOS), estaciones de trabajo por área y pasarela de red.
  - Validación de interfaces mediante `ip -br a` y verificación de rutas IP.

#### Slide 11 - Monitoreo de Procesos y Recursos
- **Audience move**: Dominio de las herramientas de supervisión de CPU, RAM y procesos en tiempo real.
- **Relationships**: order=sequence
- **Composition**: Split layout with monitoring commands (`top`, `ps`, `htop`) and performance metrics.
- **Title**: Monitoreo de Procesos y Recursos
- **Core message**: Supervisión continua del rendimiento para la detección temprana de cuellos de botella.
- **Content**:
  - Supervisión de procesos activos y consumo de recursos en tiempo real.
  - Uso de comandos y utilidades: `ps`, `top`, `nice`, `renice`, `kill`.
  - Control preventivo de carga para asegurar la disponibilidad continua de los servicios en Arthemis SAC.

#### Slide 12 - Copias de Seguridad y Recuperación
- **Audience move**: Confianza en los protocolos de respaldo y restauración ante incidentes.
- **Relationships**: order=sequence
- **Composition**: 3-step process cards (Planificación -> Ejecución -> Verificación).
- **Title**: Copias de Seguridad y Resguardo
- **Core message**: Rutinas automatizadas de respaldo para garantizar la continuidad operativa de la empresa.
- **Content**:
  - Implementación de rutinas de respaldo periódico de la información crítica de la empresa.
  - Procedimientos de compresión, almacenamiento seguro y verificación de integridad de los datos respaldados.
  - Reducción drástica del riesgo operativo ante fallas de hardware o eliminación accidental.

#### Slide 13 - Seguridad Básica y Firewall
- **Audience move**: Conocimiento de los mecanismos defensivos y hardening aplicados al servidor.
- **Relationships**: contrast=none
- **Composition**: 2-column security feature matrix.
- **Title**: Seguridad Básica y Firewall
- **Core message**: Endurecimiento del sistema operativo mediante cortafuegos y políticas estrictas de acceso.
- **Content**:
  - Configuración de cortafuegos (Firewall) para filtrar tráfico no autorizado.
  - Políticas estrictas de contraseñas, bloqueo por intentos fallidos y control de acceso SSH seguro.
  - Minimización de la superficie de ataque del servidor Linux en entorno de producción.

### Part 4: Cierre

#### Slide 14 - Conclusiones y Recomendaciones
- **Audience move**: Síntesis de los logros del proyecto y visión de mejora continua.
- **Relationships**: contrast=none
- **Composition**: Two-column summary layout contrasting key conclusions with operational recommendations.
- **Title**: Conclusiones y Recomendaciones
- **Core message**: El proyecto consolida una infraestructura Linux robusta, segura y escalable para Arthemis SAC.
- **Content**:
  - **Conclusiones**:
    - Se implementó exitosamente el servidor Linux seguro en NixOS para Arthemis SAC.
    - Se centralizó la gestión de usuarios, grupos y carpetas compartidas por áreas.
    - Se documentó la topología de red y se establecieron rutinas de monitoreo y respaldo.
  - **Recomendaciones**:
    - Mantener actualizado el inventario de equipos y esquemas de red.
    - Automatizar la rotación de respaldos en almacenamiento externo o en la nube.

## X. Speaker Notes Requirements

- **Generation**: disabled
