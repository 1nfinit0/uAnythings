
#!/usr/bin/env bash

BASE="$HOME/empresa"

# Crear directorios
mkdir -p \
  "$BASE/administracion/documentos_legales" \
  "$BASE/administracion/contratos" \
  "$BASE/administracion/politicas" \
  "$BASE/clientes/cliente_001"/{contratos,documentos,entregables} \
  "$BASE/clientes/cliente_002"/{contratos,documentos,entregables} \
  "$BASE/proyectos/proyecto_alpha"/{documentacion,desarrollo,pruebas,entregables} \
  "$BASE/proyectos/proyecto_beta"/{documentacion,desarrollo,pruebas,entregables} \
  "$BASE/finanzas"/{facturas,presupuestos,informes} \
  "$BASE/recursos_humanos"/{empleados,seleccion,capacitacion} \
  "$BASE/tecnologia"/{inventario,procedimientos,soporte} \
  "$BASE/compartido"/{plantillas,formatos,comunicados} \
  "$BASE/archivo_historico"/{documentos,proyectos_cerrados}

# Crear documentos de prueba
cat > "$BASE/administracion/documentos_legales/acta_constitucion.txt" <<'EOF'
ACTA DE CONSTITUCION
Empresa: Empresa Demo S.A.C.
Tipo: Documento de prueba.
Estado: Borrador.
EOF

cat > "$BASE/administracion/contratos/contrato_servicios.txt" <<'EOF'
CONTRATO DE SERVICIOS
Proveedor: Empresa Demo S.A.C.
Servicio: Desarrollo y mantenimiento de software.
Estado: Pendiente de revision.
EOF

cat > "$BASE/administracion/politicas/politica_seguridad.txt" <<'EOF'
POLITICA DE SEGURIDAD
1. Utilizar contrasenas seguras.
2. No compartir credenciales.
3. Realizar copias de seguridad.
4. Restringir el acceso a documentos confidenciales.
EOF

cat > "$BASE/clientes/cliente_001/documentos/ficha_cliente.txt" <<'EOF'
FICHA DEL CLIENTE
Codigo: CLI-001
Nombre: Cliente de prueba Alfa
Servicio: Consultoria informatica.
Contacto: contacto@example.com
EOF

cat > "$BASE/clientes/cliente_002/documentos/ficha_cliente.txt" <<'EOF'
FICHA DEL CLIENTE
Codigo: CLI-002
Nombre: Cliente de prueba Beta
Servicio: Soporte tecnico.
Contacto: soporte@example.com
EOF

cat > "$BASE/proyectos/proyecto_alpha/documentacion/requisitos.txt" <<'EOF'
PROYECTO ALPHA
Objetivo: Desarrollar un sistema de gestion.
Requisito 1: Inicio de sesion.
Requisito 2: Gestion de usuarios.
Requisito 3: Generacion de informes.
EOF

cat > "$BASE/proyectos/proyecto_alpha/pruebas/resultados_pruebas.txt" <<'EOF'
RESULTADOS DE PRUEBAS
Prueba de inicio de sesion: APROBADA.
Prueba de gestion de usuarios: PENDIENTE.
Prueba de informes: PENDIENTE.
EOF

cat > "$BASE/finanzas/facturas/factura_001.txt" <<'EOF'
FACTURA DE PRUEBA
Codigo: FAC-001
Concepto: Servicio informatico.
Importe ficticio: S/ 500.00
EOF

cat > "$BASE/finanzas/presupuestos/presupuesto_2026.txt" <<'EOF'
PRESUPUESTO 2026
Desarrollo: S/ 5000
Infraestructura: S/ 2000
Soporte: S/ 1000
Nota: Importes ficticios para pruebas.
EOF

cat > "$BASE/recursos_humanos/capacitacion/plan_capacitacion.txt" <<'EOF'
PLAN DE CAPACITACION
Tema: Seguridad informatica.
Modalidad: Virtual.
Duracion: 4 horas.
Estado: Planificado.
EOF

cat > "$BASE/tecnologia/inventario/equipos.txt" <<'EOF'
INVENTARIO DE EQUIPOS
EQ-001: Computadora de escritorio.
EQ-002: Computadora portatil.
EQ-003: Impresora de red.
EOF

cat > "$BASE/tecnologia/procedimientos/respaldo_datos.txt" <<'EOF'
PROCEDIMIENTO DE RESPALDO
1. Identificar los datos criticos.
2. Ejecutar una copia de seguridad.
3. Verificar la integridad del respaldo.
4. Registrar la fecha de ejecucion.
EOF

cat > "$BASE/compartido/comunicados/aviso_interno.txt" <<'EOF'
COMUNICADO INTERNO
Se recuerda al personal guardar los documentos
en los directorios correspondientes.
Este archivo es un ejemplo de documento compartido.
EOF

# Archivos adicionales para probar permisos y listados
echo "Documento de prueba para el proyecto Beta." \
  > "$BASE/proyectos/proyecto_beta/documentacion/descripcion.txt"

echo "Plantilla de informe empresarial." \
  > "$BASE/compartido/plantillas/plantilla_informe.txt"

echo "Documento historico de ejemplo." \
  > "$BASE/archivo_historico/documentos/documento_2025.txt"

echo "Estructura creada en: $BASE"
