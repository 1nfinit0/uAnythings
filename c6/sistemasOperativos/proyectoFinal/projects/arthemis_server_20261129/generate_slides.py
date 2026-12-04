import os
from pathlib import Path

proj_dir = Path("/home/tobi/Desktop/repos/uAnythings/c6/sistemasOperativos/proyectoFinal/projects/arthemis_server_20261129")
svg_out = proj_dir / "svg_output"
svg_out.mkdir(parents=True, exist_ok=True)

slides = [
    {
        "id": "P01",
        "title": "Implementación de un Servidor Linux Seguro",
        "subtitle": "Administración de Recursos, Usuarios y Archivos en Arthemis SAC",
        "type": "cover",
        "bullets": [
            "Curso: Sistemas Operativos",
            "Integrante: Huatay Salcedo, Luis Elías (U24218809@utp.edu.pe)",
            "Docente: Ing. José Antonio Espinal Teves",
            "Institución: Universidad Tecnológica del Perú | 2026"
        ],
        "image": "images/logo-utp.png",
        "img_key": "logo-utp"
    },
    {
        "id": "P02",
        "title": "Introducción y Contexto Organizacional",
        "subtitle": "Infundiendo estabilidad y seguridad en servidores corporativos",
        "type": "split",
        "bullets": [
            "Los sistemas operativos de servidor son la columna vertebral de la infraestructura tecnológica.",
            "Linux lidera el despliegue global de servidores con un 82% de participación de mercado.",
            "Arthemis SAC cuenta con ~30 trabajadores distribuidos en Administración, Sistemas y Ventas.",
            "Se requiere centralización y seguridad robusta para proteger la información institucional."
        ]
    },
    {
        "id": "P03",
        "title": "Problematización Operativa",
        "subtitle": "Limitaciones del entorno actual sin administración centralizada",
        "type": "cards",
        "bullets": [
            "Almacenamiento descentralizado: Archivos dispersos en PCs y USBs, generando duplicidad.",
            "Ausencia de control centralizado: Carencia de gestión unificada de usuarios, grupos y cuotas.",
            "Vulnerabilidades de seguridad: Falta de respaldos automáticos y controles de acceso a datos críticos."
        ]
    },
    {
        "id": "P04",
        "title": "Planteamiento del Problema",
        "subtitle": "Problema general e interrogantes específicas de investigación",
        "type": "split",
        "bullets": [
            "Problema General: ¿Cómo implementar un servidor Linux que administre de forma segura los usuarios, archivos, permisos y recursos de Arthemis SAC?",
            "Preguntas Específicas:",
            "  • ¿Cómo organizar los usuarios del servidor por áreas (Adm, Sist, Ventas)?",
            "  • ¿Cómo controlar el acceso a directorios compartidos?",
            "  • ¿Cómo monitorear el rendimiento de CPU, memoria y almacenamiento?",
            "  • ¿Cómo automatizar backups y aplicar seguridad básica?"
        ]
    },
    {
        "id": "P05",
        "title": "Objetivos del Proyecto",
        "subtitle": "Metas orientadas a la optimización y seguridad de la infraestructura TI",
        "type": "split",
        "bullets": [
            "Objetivo General: Implementar un servidor Linux seguro para la gestión integral de recursos, usuarios y respaldos en Arthemis SAC.",
            "Objetivos Específicos:",
            "  1. Instalar y configurar NixOS como sistema operativo base.",
            "  2. Crear usuarios y grupos corporativos por área.",
            "  3. Configurar permisos estrictos de acceso a archivos.",
            "  4. Establecer servicios de red, monitoreo y copias de seguridad."
        ]
    },
    {
        "id": "P06",
        "title": "Entorno Tecnológico: NixOS",
        "subtitle": "Elección estratégica de plataforma y entorno de simulación",
        "type": "cards",
        "bullets": [
            "Declarativo y Reproducible: NixOS asegura configuraciones limpias y prevenidas de fallos de estado.",
            "Seguridad Nativa: Permite aislar servicios y gestionar paquetes mediante transacciones atómicas.",
            "Entorno de Trabajo: Ejecución optimizada sobre infraestructura Linux nativa de alto rendimiento."
        ]
    },
    {
        "id": "P07",
        "title": "Verificación del Sistema Operativo",
        "subtitle": "Evidencia de instalación y diagnóstico mediante fastfetch",
        "type": "image_card",
        "bullets": [
            "Sistema Operativo verificado: NixOS 26.05 (Yarara).",
            "Entorno listo para despliegue de servicios empresariales y control de recursos.",
            "Kernel y arquitectura validados correctamente en el entorno de desarrollo."
        ],
        "image": "images/fastfetch.png",
        "img_key": "fastfetch"
    },
    {
        "id": "P08",
        "title": "Gestión de Usuarios y Grupos",
        "subtitle": "Estructuración de cuentas organizativas por departamentos",
        "type": "cards",
        "bullets": [
            "Administración: Gestión directiva, contable y control general de políticas.",
            "Sistemas: Soporte técnico, administración de red y mantenimiento del servidor.",
            "Ventas: Operaciones comerciales, atención al cliente y registro de transacciones.",
            "Herramientas utilizadas: Comandos estándar useradd, groupadd y gestión de contraseñas."
        ]
    },
    {
        "id": "P09",
        "title": "Estructura de Directorios y Permisos",
        "subtitle": "Organización jerárquica de carpetas compartidas y control de acceso",
        "type": "cards",
        "bullets": [
            "Estructura basada en directorios departamentales bajo /srv/compartido.",
            "Permisos POSIX y ACLs para restringir lectura/escritura cruzada no autorizada.",
            "Garantía de confidencialidad e integridad de la información institucional."
        ]
    },
    {
        "id": "P10",
        "title": "Topología de Red e Inventario de Equipos",
        "subtitle": "Arquitectura de red virtualizada y conectividad de nodos",
        "type": "image_card",
        "bullets": [
            "Documentación completa de la red virtual y asignación de direcciones IP.",
            "Servidor Linux central (NixOS) conectado a subredes departamentales.",
            "Validación de interfaces mediante ip -br a y tablas de enrutamiento."
        ],
        "image": "images/cisco.png",
        "img_key": "cisco"
    },
    {
        "id": "P11",
        "title": "Monitoreo de Procesos y Recursos",
        "subtitle": "Supervisión en tiempo real de CPU, memoria y almacenamiento",
        "type": "image_card",
        "bullets": [
            "Control de procesos activos mediante ps, top, htop y nice/renice.",
            "Detección temprana de consumo excesivo de recursos para asegurar alta disponibilidad.",
            "Supervisión de espacio en disco y puntos de montaje persistentes."
        ],
        "image": "images/subido.png",
        "img_key": "subido"
    },
    {
        "id": "P12",
        "title": "Copias de Seguridad y Resguardo",
        "subtitle": "Estrategia automatizada de respaldo y recuperación ante desastres",
        "type": "cards",
        "bullets": [
            "Planificación de respaldos periódicos de la información crítica de Arthemis SAC.",
            "Compresión y almacenamiento seguro de directorios clave del sistema.",
            "Protocolos de restauración probados para mitigar pérdidas de datos ante incidentes."
        ]
    },
    {
        "id": "P13",
        "title": "Seguridad Básica y Firewall",
        "subtitle": "Endurecimiento (Hardening) y control de acceso al servidor",
        "type": "cards",
        "bullets": [
            "Configuración de cortafuegos (Firewall) para filtrar tráfico entrante y saliente no autorizado.",
            "Políticas estrictas de contraseñas y bloqueo temporal por intentos fallidos de autenticación.",
            "Acceso administrativo seguro mediante llaves SSH y desactivación de root remoto."
        ]
    },
    {
        "id": "P14",
        "title": "Conclusiones y Recomendaciones",
        "subtitle": "Síntesis del proyecto y perspectivas de mejora futura",
        "type": "split",
        "bullets": [
            "Conclusiones:",
            "  • Se implementó exitosamente el servidor Linux seguro en NixOS para Arthemis SAC.",
            "  • Se centralizó la gestión de usuarios, grupos y carpetas compartidas.",
            "  • Se documentó la topología de red y se establecieron rutinas de monitoreo.",
            "Recomendaciones:",
            "  • Mantener actualizado el inventario de equipos y esquemas de red.",
            "  • Automatizar la rotación de respaldos en almacenamiento externo."
        ]
    }
]

for s in slides:
    sid = s["id"]
    title = s["title"]
    subtitle = s["subtitle"]
    bullets = s["bullets"]
    img = s.get("image")
    img_key = s.get("img_key")
    
    svg_content = f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1920 1080" width="1920" height="1080" data-pptx-page-role="content">
  <!-- Background -->
  <rect width="1920" height="1080" fill="#F8FAFC"/>

  <!-- Header Accent Bar -->
  <rect x="80" y="60" width="8" height="64" fill="#2563EB" rx="4"/>

  <!-- Header Text -->
  <text x="108" y="95" font-family="Arial, sans-serif" font-size="40" font-weight="700" fill="#0F172A">{title}</text>
  <text x="108" y="125" font-family="Arial, sans-serif" font-size="20" font-weight="400" fill="#64748B">{subtitle}</text>

  <!-- Divider line -->
  <line x1="80" y1="150" x2="1840" y2="150" stroke="#E2E8F0" stroke-width="2"/>
'''

    if s["type"] == "cover":
        svg_content += f'''
  <!-- Cover Card -->
  <rect x="200" y="220" width="1520" height="700" fill="#FFFFFF" stroke="#E2E8F0" stroke-width="2" rx="12"/>
  <rect x="200" y="220" width="1520" height="12" fill="#2563EB"/>
  
  <text x="280" y="320" font-family="Arial, sans-serif" font-size="40" font-weight="700" fill="#0F172A">Implementación de un Servidor Linux Seguro</text>
  <text x="280" y="375" font-family="Arial, sans-serif" font-size="20" font-weight="500" fill="#2563EB">Administración de Recursos, Usuarios y Archivos en Arthemis SAC</text>
  
  <line x1="280" y1="420" x2="1640" y2="420" stroke="#E2E8F0" stroke-width="1.5"/>
'''
        y_pos = 480
        for b in bullets:
            svg_content += f'  <text x="280" y="{y_pos}" font-family="Arial, sans-serif" font-size="20" font-weight="400" fill="#334155">🔹 {b}</text>\n'
            y_pos += 60
            
        if img:
            svg_content += f'  <image href="../{img}" data-pptx-image-key="{img_key}" x="1350" y="700" width="300" height="120" preserveAspectRatio="xMidYMid meet"/>\n'

    elif s["type"] == "image_card":
        y_pos = 240
        for b in bullets:
            svg_content += f'''
  <rect x="80" y="{y_pos}" width="950" height="110" fill="#FFFFFF" stroke="#E2E8F0" stroke-width="2" rx="12"/>
  <circle cx="120" cy="{y_pos+55}" r="8" fill="#2563EB"/>
  <text x="150" y="{y_pos+65}" font-family="Arial, sans-serif" font-size="20" font-weight="400" fill="#334155">{b}</text>
'''
            y_pos += 140
            
        if img:
            svg_content += f'''
  <rect x="1080" y="200" width="760" height="720" fill="#FFFFFF" stroke="#E2E8F0" stroke-width="2" rx="12"/>
  <image href="../{img}" data-pptx-image-key="{img_key}" x="1100" y="220" width="720" height="680" preserveAspectRatio="xMidYMid meet"/>
'''
    else:
        y_pos = 220
        for i, b in enumerate(bullets):
            svg_content += f'''
  <rect x="120" y="{y_pos}" width="1680" height="100" fill="#FFFFFF" stroke="#E2E8F0" stroke-width="2" rx="12"/>
  <circle cx="160" cy="{y_pos+50}" r="8" fill="#2563EB"/>
  <text x="190" y="{y_pos+60}" font-family="Arial, sans-serif" font-size="20" font-weight="400" fill="#334155">{b}</text>
'''
            y_pos += 125

    # Footer
    svg_content += f'''
  <!-- Footer -->
  <text x="80" y="1030" font-family="Arial, sans-serif" font-size="16" font-weight="400" fill="#64748B">Arthemis SAC — Proyecto Final de Sistemas Operativos (2026)</text>
  <text x="1800" y="1030" font-family="Arial, sans-serif" font-size="16" font-weight="400" fill="#64748B" text-anchor="end">{sid}</text>
</svg>
'''

    out_path = svg_out / f"{sid}.svg"
    out_path.write_text(svg_content, encoding="utf-8")

print("Generated 14 cleaner SVG slides successfully.")
