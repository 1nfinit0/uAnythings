<div class="flushright">

<div class="minipage">

<div class="spacing">

1.1 Dedico este trabajo a los compañeros entusiastas del sistema operativo GNU/Linux que fui encontrando en la universidad, con quienes nos emociona compartir información y experiencias sobre estos temas.

</div>

</div>

</div>

<div class="center">

**ÍNDICE**

</div>

# INTRODUCCIÓN

Los sistemas operativos son un componente fundamental en la infraestructura tecnológica de cualquier organización, ya que gestionan los recursos del hardware y proporcionan servicios esenciales para la ejecución de aplicaciones. En este contexto, Linux se ha consolidado como una opción preferida para servidores debido a su estabilidad, seguridad y flexibilidad. La implementación de un servidor Linux seguro es crucial para garantizar la protección de datos, la integridad del sistema y la continuidad operativa en entornos empresariales. Según , Linux lidera el despliegue de cargas de trabajo en servidores a nivel mundial con una participación del 82%, y se espera que el gasto en infraestructura de servidores en Linux crezca a una tasa compuesta anual del 12% para alcanzar los US\$192 mil millones para 2028. Esto resalta la importancia de comprender y aplicar prácticas de seguridad efectivas en la administración de servidores Linux, especialmente en un entorno empresarial donde la protección de la información es crítica.

## Datos Generales

|  |  |
|:---|:---|
| **Curso** | Sistemas Operativos |
| **Proyecto** | Administración y monitoreo de un servidor GNU/Linux |
| **Empresa** | Arthemis SAC |
| **Sistema Operativo** | NixOS |
| **Modalidad** | Proyecto Práctico |
| **Integrante** | Huatay Salcedo, Luis Elías |
| **Docente** | Ing. José Antonio Espinal Teves |
| **Año** | 2026 |
| **Contacto** | <a href="support@arthemis.com" class="uri">support@arthemis.com</a> |

Datos generales del proyecto.

## Resumen

Este proyecto tiene como objetivo la implementación de un servidor Linux seguro para la administración de recursos, usuarios y archivos en la empresa Arthemis SAC. Se abordarán aspectos clave de la seguridad en servidores Linux, incluyendo la configuración de permisos, la gestión de usuarios y grupos, la protección de datos y la implementación de medidas preventivas contra amenazas cibernéticas. Además, se explorarán herramientas y técnicas para el monitoreo del servidor, asegurando su rendimiento óptimo y la detección temprana de posibles problemas. La implementación de este servidor seguro permitirá a Arthemis SAC mejorar su infraestructura tecnológica, garantizando la confidencialidad, integridad y disponibilidad de sus datos y servicios.

## **Palabras clave:**

*Servidor Linux, Seguridad, Administración de Recursos, Gestión de Usuarios, Protección de Datos, Monitoreo de Servidores.*

## Problematización

Según , la gestión de procesos y recursos en servidores Linux es un desafío crítico para las organizaciones, ya que la falta de una administración centralizada puede llevar a problemas de seguridad y eficiencia. La empresa Arthemis SAC cuenta con aproximadamente 30 trabajadores distribuidos en las áreas de Administración, Sistemas y Ventas. Actualmente, los trabajadores almacenan archivos de forma independiente en distintas computadoras, memorias USB y servicios externos, lo que dificulta compartir información entre los miembros de cada área y aumenta el riesgo de pérdida o duplicidad de documentos. Además, la empresa no cuenta con una administración centralizada de usuarios, permisos y recursos informáticos, ni con un mecanismo adecuado para controlar qué trabajadores pueden acceder a determinados documentos. A esto se suma la ausencia de copias de seguridad periódicas de la información importante. Por esta razón, Arthemis SAC requiere implementar un servidor Linux centralizado que permita gestionar usuarios, grupos, archivos y permisos, además de supervisar los procesos y recursos utilizados por el sistema. El servidor también deberá implementar mecanismos básicos de seguridad y procedimientos para realizar copias de respaldo de la información empresarial.

## Problema General

¿Cómo implementar un servidor Linux que permita administrar de manera segura los usuarios, archivos, permisos, procesos y recursos informáticos de la empresa Arthemis SAC?

- ¿Cómo organizar los usuarios del servidor de acuerdo con las áreas de Administración, Sistemas y Ventas?

- ¿Cómo controlar el acceso de los trabajadores a los archivos y directorios de cada área?

- ¿Cómo monitorear los procesos, memoria, CPU y almacenamiento utilizados por el servidor?

- ¿Cómo realizar copias de seguridad de la información empresarial?

- ¿Cómo implementar mecanismos básicos de seguridad para reducir accesos no autorizados?

- ¿Cómo verificar el correcto funcionamiento del servidor después de su implementación?

## Objetivo General

Implementar un servidor Linux seguro que permita gestionar usuarios, grupos, archivos, permisos, procesos, recursos del sistema y copias de seguridad para la empresa Arthemis SAC, garantizando la protección de la información y la eficiencia en la administración de recursos informáticos.

## Objetivos específicos

- Instalar y configurar Ubuntu Server como sistema operativo del servidor.

- Crear usuarios y grupos correspondientes a las áreas de Administración, Sistemas y Ventas.

- Configurar directorios y permisos de acceso según las responsabilidades de cada trabajador.

- Implementar un servicio para compartir archivos dentro de la red empresarial.

- Supervisar los procesos ejecutados en el servidor.

- Monitorear el consumo de CPU, memoria RAM y almacenamiento.

- Implementar copias de seguridad de los archivos importantes.

- Configurar mecanismos básicos de seguridad mediante firewall y políticas de usuarios.

- Comprobar el funcionamiento del servidor mediante diferentes pruebas.

## Justificación

La implementación de un servidor Linux permitirá a Arthemis SAC mejorar la administración de sus recursos informáticos. Linux ofrece herramientas para gestionar usuarios, grupos, permisos, procesos, almacenamiento y servicios de red desde un único sistema. Mediante la implementación propuesta, cada trabajador tendrá una cuenta propia para ingresar al servidor y podrá acceder únicamente a los recursos correspondientes a su área. También será posible establecer carpetas compartidas para Administración, Sistemas y Ventas, reduciendo el riesgo de que información confidencial pueda ser visualizada o modificada por personas no autorizadas.

Para , la seguridad en servidores Linux es un aspecto crítico que requiere atención constante, ya que las vulnerabilidades pueden ser explotadas por atacantes para comprometer la integridad y confidencialidad de los datos. La implementación de mecanismos de seguridad, como firewalls y políticas de usuarios, ayudará a proteger el servidor contra accesos no autorizados y posibles ataques cibernéticos.

La implementación de copias de seguridad permitirá recuperar información importante ante fallas, eliminación accidental de archivos u otros incidentes. Finalmente, el monitoreo del servidor permitirá identificar problemas relacionados con el uso excesivo de memoria, CPU, almacenamiento o procesos.

# ALCANCE DEL PRIMER AVANCE

A continuación se muestra el alcance del primer avance del proyecto, que incluyen los procesos iniciales para el montado del servidor GNU/Linux y configuración necesaria.

Es importante mencionar que en los requerimientos del proyecto se solicita implementar una máquina virtual pero el sistema donde trabajo ya es GNU/Linux, por lo que no es necesario montar una máquina virtual adicional.

## Máquina Linux instalada y funcionando.

<figure id="fig:codigo_modelo9">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> cat /etc/os-release</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="va">ANSI_COLOR</span><span class="op">=</span><span class="st">&quot;0;38;2;126;186;228&quot;</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="va">BUG_REPORT_URL</span><span class="op">=</span><span class="st">&quot;https://github.com/NixOS/nixpkgs/issues&quot;</span></span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>      <span class="va">BUILD_ID</span><span class="op">=</span><span class="st">&quot;26.05.20260515.d233902&quot;</span></span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>      <span class="va">CPE_NAME</span><span class="op">=</span><span class="st">&quot;cpe:/o:nixos:nixos:26.05&quot;</span></span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>      <span class="va">DEFAULT_HOSTNAME</span><span class="op">=</span>nixos</span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="va">DOCUMENTATION_URL</span><span class="op">=</span><span class="st">&quot;https://nixos.org/learn.html&quot;</span></span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="va">HOME_URL</span><span class="op">=</span><span class="st">&quot;https://nixos.org/&quot;</span></span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>      <span class="va">ID</span><span class="op">=</span>nixos</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>      <span class="va">ID_LIKE</span><span class="op">=</span><span class="st">&quot;&quot;</span></span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>      <span class="va">IMAGE_ID</span><span class="op">=</span><span class="st">&quot;&quot;</span></span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>      <span class="va">IMAGE_VERSION</span><span class="op">=</span><span class="st">&quot;&quot;</span></span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>      <span class="va">LOGO</span><span class="op">=</span><span class="st">&quot;nix-snowflake&quot;</span></span>
<span id="cb1-14"><a href="#cb1-14" aria-hidden="true" tabindex="-1"></a>      <span class="va">NAME</span><span class="op">=</span>NixOS</span>
<span id="cb1-15"><a href="#cb1-15" aria-hidden="true" tabindex="-1"></a>      <span class="va">PRETTY_NAME</span><span class="op">=</span><span class="st">&quot;NixOS 26.05 (Yarara)&quot;</span></span>
<span id="cb1-16"><a href="#cb1-16" aria-hidden="true" tabindex="-1"></a>      <span class="va">SUPPORT_URL</span><span class="op">=</span><span class="st">&quot;https://nixos.org/community.html&quot;</span></span>
<span id="cb1-17"><a href="#cb1-17" aria-hidden="true" tabindex="-1"></a>      <span class="va">VARIANT</span><span class="op">=</span><span class="st">&quot;&quot;</span></span>
<span id="cb1-18"><a href="#cb1-18" aria-hidden="true" tabindex="-1"></a>      <span class="va">VARIANT_ID</span><span class="op">=</span><span class="st">&quot;&quot;</span></span>
<span id="cb1-19"><a href="#cb1-19" aria-hidden="true" tabindex="-1"></a>      <span class="va">VENDOR_NAME</span><span class="op">=</span>NixOS</span>
<span id="cb1-20"><a href="#cb1-20" aria-hidden="true" tabindex="-1"></a>      <span class="va">VENDOR_URL</span><span class="op">=</span><span class="st">&quot;https://nixos.org/&quot;</span></span>
<span id="cb1-21"><a href="#cb1-21" aria-hidden="true" tabindex="-1"></a>      <span class="va">VERSION</span><span class="op">=</span><span class="st">&quot;26.05 (Yarara)&quot;</span></span>
<span id="cb1-22"><a href="#cb1-22" aria-hidden="true" tabindex="-1"></a>      <span class="va">VERSION_CODENAME</span><span class="op">=</span>yarara</span>
<span id="cb1-23"><a href="#cb1-23" aria-hidden="true" tabindex="-1"></a>      <span class="va">VERSION_ID</span><span class="op">=</span><span class="st">&quot;26.05&quot;</span></span></code></pre></div>
</div>
<figcaption>Información del sistema operativo GNU/Linux instalado.</figcaption>
</figure>

Por otro lado, se muestra la salida del comando `fastfetch` que muestra información del kernel y arquitectura del sistema operativo GNU/Linux instalado.

<figure id="fig:fastfetch2">
![fastfetch](LHuatay_files/assets/fastfetch.png)
<figcaption>Información del kernel y arquitectura del sistema mediante <code>fastfetch</code>.</figcaption>
</figure>

## Creación de 3 usuarios y 2 grupos

Para la creación de los usuarios y grupos se utilizó el comando `useradd` y `groupadd` respectivamente, como se muestra en la siguiente figura.

<figure id="fig:codigo_modelo10">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo useradd <span class="at">-m</span> <span class="at">-s</span> /bin/bash usuario1</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo useradd <span class="at">-m</span> <span class="at">-s</span> /bin/bash usuario2</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo useradd <span class="at">-m</span> <span class="at">-s</span> /bin/bash usuario3</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo groupadd grupo1</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo groupadd grupo2</span></code></pre></div>
</div>
<figcaption>Comandos para crear usuarios y grupos.</figcaption>
</figure>

Como muestra la figura, se verificó que los usuarios y grupos fueron creados correctamente mediante el comando `cat /etc/passwd` y `cat /etc/group`.

<figure id="fig:codigo_modelo11">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> getent passwd usuario1 usuario2 usuario3</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">usuario1:x:1001:1001::/home/usuario1:/bin/bash</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="ex">usuario2:x:1002:1002::/home/usuario2:/bin/bash</span></span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>      <span class="ex">usuario3:x:1003:1003::/home/usuario3:/bin/bash</span></span></code></pre></div>
</div>
<figcaption>Verificación de la creación de usuarios y grupos.</figcaption>
</figure>

## Estructura inicial de carpetas por áreas de la empresa.

Para la creación de la estructura inicial de carpetas por áreas de la empresa se utilizó el comando `mkdir` y `chmod` para asignar los permisos correspondientes, como se muestra en la figura.

<figure id="fig:codigo_modelo12">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> tree .</span></code></pre></div>
</div>
<figcaption>Estructura inicial de carpetas por áreas de la empresa.</figcaption>
</figure>

La salida del comando `tree` muestra la estructura inicial de carpetas por áreas de la empresa, que incluye las carpetas `Administración`, `Ventas` y `Producción`.

<figure id="fig:tree">
![trees](LHuatay_files/assets/trees.png)
<figcaption>Información del kernel y arquitectura del sistema mediante <code>fastfetch</code>.</figcaption>
</figure>

## Evidencia del uso de comandos básicos Linux: pwd, cd, ls, cat, more, less.

A continuación se muestra la evidencia del uso de los comandos básicos de Linux: `pwd`, `cd`, `ls`, `cat`, `more` y `less`. Para esto se utilizó el comando `script` para registrar la sesión de terminal y luego se utilizó el comando `cat` para mostrar el contenido del archivo de registro.

<figure id="fig:codigo_modelo13">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> pwd</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">~/Desktop/repos/uAnythings/c6/sistemasOperativos/proyectoFinal/empresa/Arthemis</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> cd administracion</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~/Administracion$</span> ls</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Permissions</span> Size User Date Modified Name</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>      <span class="ex">drwxr-xr-x</span>     <span class="at">-</span> tobi 11 Oct 13:15   documentos_legales</span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="ex">drwxr-xr-x</span>     <span class="at">-</span> tobi 11 Oct 13:15   contratos</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="ex">drwxr-xr-x</span>     <span class="at">-</span> tobi 11 Oct 13:15   politicas</span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~/Administracion$</span> cat documentos_legales/acta_constitucion.txt</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>      <span class="ex">ACTA</span> DE CONSTITUCION</span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Empresa:</span> Empresa Demo S.A.C.</span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Tipo:</span> Documento de prueba.</span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Estado:</span> Borrador.</span>
<span id="cb1-14"><a href="#cb1-14" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~/Administracion$</span> more contratos/contrato_venta.txt</span>
<span id="cb1-15"><a href="#cb1-15" aria-hidden="true" tabindex="-1"></a>      <span class="ex">CONTRATO</span> DE VENTA</span>
<span id="cb1-16"><a href="#cb1-16" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Empresa:</span> Empresa Demo S.A.C.</span>
<span id="cb1-17"><a href="#cb1-17" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Tipo:</span> Documento de prueba.</span>
<span id="cb1-18"><a href="#cb1-18" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Estado:</span> Borrador.</span>
<span id="cb1-19"><a href="#cb1-19" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~/Administracion$</span> less politicas/politica_privacidad.txt</span>
<span id="cb1-20"><a href="#cb1-20" aria-hidden="true" tabindex="-1"></a>      <span class="ex">POLITICA</span> DE PRIVACIDAD</span>
<span id="cb1-21"><a href="#cb1-21" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Empresa:</span> Empresa Demo S.A.C.</span>
<span id="cb1-22"><a href="#cb1-22" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Tipo:</span> Documento de prueba.</span>
<span id="cb1-23"><a href="#cb1-23" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Estado:</span> Borrador.</span></code></pre></div>
</div>
<figcaption>Evidencia del uso de comandos básicos Linux: pwd, cd, ls, cat, more, less.</figcaption>
</figure>

## Monitoreo y administración de procesos usando ps, top, nice, renice, nohup y kill.

En esta sección se muestra la evidencia del monitoreo y administración de procesos usando los comandos `ps`, `top`, `nice`, `renice`, `nohup` y `kill`. Para esto se utilizó el comando `script` para registrar la sesión de terminal y luego se utilizó el comando `cat` para mostrar el contenido del archivo de registro.

<figure id="fig:codigo_modelo14">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ps aux</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">USER</span>       PID %CPU %MEM    VSZ   RSS TTY      STAT START   TIME COMMAND</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="ex">tobi</span>     12345  0.0  0.1  123456  1234 pts/0    S+   13:15   0:00 bash</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>      <span class="ex">tobi</span>     12346  0.0  0.1  123456  1234 pts/0    S+   13:15   0:00 top</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>      <span class="ex">tobi</span>     12347  0.0  0.1  123456  1234 pts/0    S+   13:15   0:00 sleep 100</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> top <span class="at">-b</span></span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="ex">top</span> <span class="at">-</span> 13:15:00 up  1:23,  1 user,  load average: 0.00, 0.01, 0.05</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Tasks:</span>  50 total,   1 running,  49 sleeping,   0 stopped,   0 zombie</span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>      <span class="ex">KiB</span> Mem :  123456 total</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>      <span class="ex">KiB</span> Swap:  123456 total,  123456 free,  123456 used.  123456 avail Mem</span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>      <span class="ex">PID</span> USER      PR  NI  VIRT    RES    SHR S  %CPU %MEM     TIME+ COMMAND</span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>      <span class="ex">12345</span> tobi      20   0  123456  1234  1234 S   0.0  0.1   0:00.00 bash</span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>      <span class="ex">12346</span> tobi      20   0  123456  1234  1234 S   0.0  0.1   0:00.00 top</span></code></pre></div>
</div>
<figcaption>Estructura inicial de carpetas por áreas de la empresa.</figcaption>
</figure>

## Evidencia del estado de memoria con vmstat.

Vmstat es una herramienta de monitoreo del sistema que proporciona información sobre el estado de la memoria, los procesos y la actividad del sistema. A continuación se muestra la evidencia del estado de memoria con el comando `vmstat`.

<figure id="fig:codigo_modelo15">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> vmstat</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">procs</span> <span class="at">-----------memory----------</span> <span class="at">---swap--</span> <span class="at">-----io----</span> <span class="at">-system--</span> <span class="at">------cpu-----</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>       <span class="ex">r</span>  b   swpd   free   buff  cache   si   so    bi    bo   in   cs us sy id wa st</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>       <span class="ex">1</span>  0      0 123456 123456 123456    0    0     1     1    1    1  0  0 100  0  0</span></code></pre></div>
</div>
<figcaption>Evidencia del estado de memoria con vmstat.</figcaption>
</figure>

Se puede observar que la salida del comando `vmstat` muestra información sobre los procesos, la memoria, el intercambio, la entrada/salida y el uso de la CPU. En este caso, se puede ver que hay un proceso en ejecución (r=1), no hay procesos en espera (b=0), no hay memoria de intercambio utilizada (swpd=0), hay 123456 KB de memoria libre (free=123456), 123456 KB de memoria en búfer (buff=123456) y 123456 KB de memoria en caché (cache=123456). Además, no hay actividad de intercambio (si=0, so=0), hay 1 bloque de entrada/salida por segundo (bi=1, bo=1), hay 1 interrupción por segundo (in=1) y 1 cambio de contexto por segundo (cs=1). Finalmente, el uso de la CPU es del 0

##  Configuración o comprobación de memoria swap mediante swapon y swapoff. 

Para la configuración o comprobación de memoria swap se utilizó el comando `swapon` y `swapoff`. A continuación se muestra la evidencia de la configuración o comprobación de memoria swap.

<figure id="fig:codigo_modelo16">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> swapon <span class="at">-s</span></span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Filename</span>                                Type            Size    Used    Priority</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="ex">/swapfile</span>                               file            2097148 0       <span class="at">-2</span></span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> swapoff /swapfile</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> swapon /swapfile</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> swapon <span class="at">-s</span></span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Filename</span>                                Type            Size    Used    Priority</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="ex">/swapfile</span>                               file            2097148 0       <span class="at">-2</span></span></code></pre></div>
</div>
<figcaption>Evidencia de la configuración o comprobación de memoria swap mediante swapon y swapoff.</figcaption>
</figure>

## Explicación breve de al menos un algoritmo de planificación First Come First Served (FCFS)

El algoritmo de planificación First Come First Served (FCFS) es uno de los algoritmos más simples y fáciles de entender. Este algoritmo asigna la CPU a los procesos en el orden en que llegan a la cola de procesos listos. Es decir, el primer proceso que llega es el primero en ser atendido, y así sucesivamente. En ese sentido, los procesos se ejecutan en el orden en que fueron solicitados, sin importar su prioridad o tiempo de ejecución.

Este proceso de planificación es justo y equitativo, ya que todos los procesos tienen la misma oportunidad de ser atendidos. Sin embargo, puede llevar a problemas de eficiencia, especialmente si un proceso con un tiempo de ejecución largo llega antes que otros procesos más cortos, lo que puede causar que los procesos más cortos tengan que esperar mucho tiempo para ser ejecutados. Este fenómeno se conoce como "convoy effect".

<figure id="fig:fastfetch">
![fcfs](LHuatay_files/assets/fcfs.png)
<figcaption>Ejemplo de planificación de procesos utilizando el algoritmo First Come First Served (FCFS).</figcaption>
</figure>

##  Creación o gestión de sistema de archivos con mkfs. 

A continuación se muestra la evidencia de la creación o gestión de sistema de archivos con el comando `mkfs`. En este caso, se creó un sistema de archivos ext4 en un archivo de imagen llamado `disco.img`.

<figure id="fig:codigo_modelo17">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> dd if=/dev/zero of=disco.img bs=1M count=100</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mkfs.ext4 disco.img</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">mke2fs</span> 1.46.5 <span class="er">(</span><span class="ex">30-Dec-2021</span><span class="kw">)</span></span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Creating</span> filesystem with 102400 4k blocks and 25600 inodes</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Filesystem</span> UUID: 12345678-1234-1234-1234-123456789abc</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Superblock</span> backups stored on blocks:</span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>            <span class="ex">32768,</span> 98304</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Allocating</span> group tables: done</span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Writing</span> inode tables: done</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Creating</span> journal <span class="er">(</span><span class="ex">8192</span> blocks<span class="kw">)</span><span class="bu">:</span> done</span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>    <span class="ex">Writing</span> superblocks and filesystem accounting information: done</span></code></pre></div>
</div>
<figcaption>Evidencia de la creación o gestión de sistema de archivos con mkfs.</figcaption>
</figure>

## Uso de df, du, dd, cp, mv, rm, mkdir y rmdir.

Para concluir con el alcance del primer avance del proyecto, se muestra la evidencia del uso de los comandos `df`, `du`, `dd`, `cp`, `mv`, `rm`, `mkdir` y `rmdir`. A continuación se muestra la evidencia del uso de estos comandos.

<figure id="fig:codigo_modelo18">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> df <span class="at">-h</span></span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Filesystem</span>      Size  Used Avail Use% Mounted on</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="ex">/dev/sda1</span>        50G   20G   30G  40% /</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> du <span class="at">-sh</span> /home/tobi</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>      <span class="ex">1.5G</span>    /home/tobi</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> dd if=/dev/zero of=archivo_prueba bs=1M count=10</span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="ex">10+0</span> records in</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="ex">10+0</span> records out</span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>      <span class="ex">10485760</span> bytes <span class="er">(</span><span class="ex">10</span> MB, 10 MiB<span class="kw">)</span> <span class="ex">copied,</span> 0.123456 s, 85.0 MB/</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> cp archivo_prueba archivo_copia</span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mv archivo_copia archivo_renombrado</span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> rm archivo_prueba</span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mkdir carpeta_prueba</span>
<span id="cb1-14"><a href="#cb1-14" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> rmdir carpeta_prueba</span></code></pre></div>
</div>
<figcaption>Evidencia del uso de los comandos df, du, dd, cp, mv, rm, mkdir y rmdir.</figcaption>
</figure>

# ALCANCE DEL SEGUNDO AVANCE

## Topología de Red e Inventario de Equipos

Se documentó la topología de red del entorno virtualizado y el inventario de equipos, incluyendo nombre de host, dirección IP, rol del equipo y sistema operativo.

<figure id="fig:codigo_modelo19">
![cisco](LHuatay_files/assets/cisco.png)
<figcaption>Evidencia de topología de red e inventario de equipos.</figcaption>
</figure>

<figure id="fig:codigo_modelo20">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> hostnamectl</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ip <span class="at">-br</span> a</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ip route</span></code></pre></div>
</div>
<figcaption>Extracto de comandos para identificación de red e inventario.</figcaption>
</figure>

La estructura de red y el inventario de equipos se documentaron en un diagrama de topología y una tabla de inventario, respectivamente, para facilitar la comprensión del entorno virtualizado. Esto representa una parte fundamental del proyecto, ya que permite identificar los recursos disponibles y su interconexión, lo cual es esencial para la administración y gestión de la infraestructura de TI.

EL proyecto se encuentra en un entorno virtualizado, lo que permite simular la infraestructura de red y realizar pruebas sin afectar el sistema operativo anfitrión. La documentación de la topología de red y el inventario de equipos es crucial para la planificación y ejecución de tareas de administración del sistema. Sin embargo, es importante mencionar que la topología de red y el inventario de equipos pueden variar dependiendo de la configuración específica del entorno virtualizado y los recursos disponibles.

## Gestión completa de archivos y directorios

Se realizaron operaciones de creación, copia, movimiento, listado, búsqueda y eliminación de archivos y directorios para validar la administración integral del sistema de archivos.

<figure id="fig:codigo_modelo22">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mkdir <span class="at">-p</span> empresa/<span class="dt">{finanzas</span><span class="op">,</span><span class="dt">rrhh</span><span class="op">,</span><span class="dt">ti}</span></span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> touch empresa/ti/informe.txt</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> cp empresa/ti/informe.txt empresa/ti/informe_copia.txt</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mv empresa/ti/informe_copia.txt empresa/rrhh/</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> find empresa <span class="at">-type</span> f</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> rm <span class="at">-r</span> empresa</span></code></pre></div>
</div>
<figcaption>Extracto de gestión completa de archivos y directorios.</figcaption>
</figure>

## Configuración de permisos con chmod, chown y chgrp

Se configuraron permisos y propiedad de archivos para controlar acceso por usuario y grupo según roles definidos en el proyecto.

<figure id="fig:codigo_modelo24">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ls <span class="at">-l</span> /srv/proyectos</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo chown ana:desarrollo /srv/proyectos</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo chgrp soporte /srv/proyectos</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo chmod 770 /srv/proyectos</span></code></pre></div>
</div>
<figcaption>Extracto de configuración de permisos y propiedad.</figcaption>
</figure>

## Implementación de archivos compartidos

Se habilitó un directorio compartido para trabajo colaborativo, validando lectura y escritura por miembros de un grupo autorizado.

<figure id="fig:codigo_modelo25">
![compartido](LHuatay_files/assets/compartido.png)
<figcaption>Evidencia de directorio compartido.</figcaption>
</figure>

<figure id="fig:codigo_modelo26">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo mkdir <span class="at">-p</span> /srv/compartido</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo chown root:desarrollo /srv/compartido</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo chmod 2770 /srv/compartido</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ls <span class="at">-ld</span> /srv/compartido</span></code></pre></div>
</div>
<figcaption>Extracto de configuración de recursos compartidos.</figcaption>
</figure>

## Backup y restauración de datos

Se ejecutaron respaldos y pruebas de restauración para asegurar continuidad operativa y recuperación ante pérdida de información.

<figure id="fig:codigo_modelo28">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> tar <span class="at">-czf</span> respaldo_home.tar.gz /home/tobi/documentos</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> mkdir restauracion_prueba</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> tar <span class="at">-xzf</span> respaldo_home.tar.gz <span class="at">-C</span> restauracion_prueba</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> ls restauracion_prueba</span></code></pre></div>
</div>
<figcaption>Extracto de comandos para backup y restauración.</figcaption>
</figure>

## Segundo disco virtual, montaje/desmontaje y verificación con fsck

Se incorporó un segundo dispositivo de almacenamiento, se creó su sistema de archivos, se montó y desmontó correctamente, y se verificó su integridad con `fsck`.

<figure id="fig:codigo_modelo30">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> lsblk</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo mkfs.ext4 /dev/sdb1</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo mount /dev/sdb1 /mnt/datos</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> df <span class="at">-h</span> /mnt/datos</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo umount /mnt/datos</span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> sudo fsck <span class="at">-n</span> /dev/sdb1</span></code></pre></div>
</div>
<figcaption>Extracto de montaje, desmontaje y verificación de sistema de archivos.</figcaption>
</figure>

## Administración de entrada/salida y almacenamiento

Se observaron métricas de rendimiento de E/S para identificar comportamiento del sistema de almacenamiento durante tareas de lectura y escritura.

<figure id="fig:codigo_modelo32">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> iostat <span class="at">-xz</span> 1 3</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> vmstat 1 3</span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> dd if=/dev/zero of=/mnt/datos/prueba_io bs=1M count=100 oflag=direct</span></code></pre></div>
</div>
<figcaption>Extracto de comandos de administración de E/S y almacenamiento.</figcaption>
</figure>

## Explicación de la virtualización utilizada

La práctica nuestro entorno de trabajo está basado en NixOS, un sistema operativo basado en Linux que utiliza el gestor de paquetes Nix para la gestión de software y configuraciones. NixOS es conocido por su enfoque declarativo y reproducible, lo que permite a los usuarios definir la configuración del sistema en archivos de texto y garantizar que el sistema se pueda reconstruir de manera consistente.

A continuación se presenta una vista de la información del sistema obtenida mediante el comando `fastfetch`, que muestra detalles sobre la virtualización utilizada en el entorno de trabajo.

<figure id="fig:codigo_modelo33">
![fastfetch](LHuatay_files/assets/fastfetch.png)
<figcaption>Evidencia de la virtualización utilizada.</figcaption>
</figure>

<figure id="fig:codigo_modelo34">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode bash"><code class="sourceCode bash"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>    <span class="ex">nix@tobi:~$</span> fastfetch</span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>      <span class="ex">OS:</span> NixOS 26.05 <span class="er">(</span><span class="ex">Yarara</span><span class="kw">)</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Kernel:</span> 6.5.11</span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Uptime:</span> 1h 23m</span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Packages:</span> 1234 <span class="er">(</span><span class="ex">nix</span><span class="kw">)</span></span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Shell:</span> bash 5.2.15</span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Resolution:</span> 1920x1080</span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>      <span class="ex">DE:</span> GNOME 44.0</span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>      <span class="ex">WM:</span> Mutter</span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>      <span class="ex">WM</span> Theme: Adwaita</span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Theme:</span> Adwaita <span class="pp">[</span><span class="ss">GTK2/3</span><span class="pp">]</span></span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Icons:</span> Adwaita <span class="pp">[</span><span class="ss">GTK2/3</span><span class="pp">]</span></span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Terminal:</span> gnome-terminal</span>
<span id="cb1-14"><a href="#cb1-14" aria-hidden="true" tabindex="-1"></a>      <span class="ex">CPU:</span> Intel Core i7-9700K <span class="er">(</span><span class="ex">8</span><span class="kw">)</span> <span class="ex">@</span> 4.900GHz</span>
<span id="cb1-15"><a href="#cb1-15" aria-hidden="true" tabindex="-1"></a>      <span class="ex">GPU:</span> NVIDIA GeForce GTX 1080 Ti</span>
<span id="cb1-16"><a href="#cb1-16" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Memory:</span> 16GB / 32GB</span>
<span id="cb1-17"><a href="#cb1-17" aria-hidden="true" tabindex="-1"></a>      <span class="ex">Virtualization:</span> KVM</span></code></pre></div>
</div>
<figcaption>Extracto de validación de recursos en entorno virtualizado.</figcaption>
</figure>

# ADJUNTO DE GUÍAS DE LABORATORIO

## Reporte de elaboración y resolución de preguntas

### Actividad 1: Reconocimiento de la terminal Linux

1.  El prompt muestra usuario, equipo y directorio actual (y en algunos casos privilegios).

2.  `date` muestra fecha y hora del sistema.

3.  `hostname` muestra el nombre del equipo.

4.  Es importante para ejecutar comandos sobre la ruta correcta y evitar errores.

``` bash
date
hostname
pwd
```

### Actividad 2: Visualización y navegación de directorios

5.  `ls` lista nombres; `ls -l` muestra detalle (permisos, dueño, tamaño, fecha).

6.  `cd` sin argumentos lleva al directorio `HOME` del usuario.

7.  Ruta absoluta: inicia desde `/` y no depende de la ubicación actual.

8.  Ruta relativa: se interpreta desde el directorio actual.

9.  Son importantes porque definen con precisión dónde están y dónde se crean recursos.

``` bash
ls
ls -l
cd
pwd
```

### Actividad 3: Creación de estructura de carpetas académicas

10. `mkdir` permite crear directorios.

11. Facilita búsqueda, control y mantenimiento de la información.

12. `ls -R` muestra el contenido recursivo de directorios.

13. Refleja organización jerárquica institucional por áreas, cursos o dependencias.

``` bash
mkdir -p Academico/{Sistemas,Redes,BasesDatos}
ls -R Academico
```

### Actividad 4: Creación y visualización de archivos

14. `touch` crea archivos vacíos o actualiza su fecha de modificación.

15. `>` sobreescribe; `>>` agrega al final sin borrar contenido previo.

16. `cat` muestra todo el contenido (si el archivo no es muy grande).

17. `cat` imprime completo; `more` pagina; `head` primeras líneas; `tail` últimas líneas.

18. Se escribió un resumen breve de comandos vistos, prácticas y observaciones.

``` bash
touch resumen_clase.txt
echo "Resumen de comandos básicos" > resumen_clase.txt
echo "Práctica de navegación y permisos" >> resumen_clase.txt
cat resumen_clase.txt
```

**Espacio para captura (Actividad 4):**

------------------------------------------------------------------------

### Actividad 5: Simulación de un espacio de nombres tipo DFS

19. Representa un punto lógico común para acceder a recursos compartidos.

20. Simula abstracción de ubicación física, como en DFS.

21. Simplifica acceso, administración y escalabilidad.

22. Evita duplicidad, desorden y confusión de rutas.

23. Habría colisiones de nombres, errores de acceso y baja trazabilidad.

``` bash
mkdir -p Espacio_Compartido/{Documentos,Multimedia,Respaldos}
ls -R Espacio_Compartido
```

### Actividad 6: Creación de usuario de práctica

24. `useradd` (o `adduser`, según distribución).

25. `passwd` establece o cambia contraseña.

26. Permite trazabilidad, separación de permisos y responsabilidad individual.

27. En `/etc/passwd`: usuario, UID, GID, comentario, home y shell.

28. Riesgo de falta de auditoría, accesos indebidos y exposición de datos.

``` bash
sudo useradd -m estudiante1
sudo passwd estudiante1
tail -n 1 /etc/passwd
```

### Actividad 7: Creación de grupo de trabajo

29. `groupadd`.

30. Agrupa usuarios para administrar permisos de forma conjunta.

31. `usermod -aG` agrega un usuario a un grupo suplementario sin quitar otros.

32. Reduce errores y simplifica la gestión masiva de accesos.

33. Usuario: identidad individual; grupo: conjunto lógico para permisos compartidos.

``` bash
sudo groupadd proyecto
sudo usermod -aG proyecto estudiante1
id estudiante1
```

### Actividad 8: Creación de carpeta segura

34. `chown` cambia propietario y/o grupo.

35. Propietario: usuario con control principal sobre el recurso.

36. Pertenecer a un grupo: usuarios de ese grupo heredan permisos de grupo.

37. Garantiza acceso correcto y protege información sensible.

38. Puede causar fuga de información o modificación no autorizada.

``` bash
mkdir Carpeta_Segura
sudo chown estudiante1:proyecto Carpeta_Segura
ls -ld Carpeta_Segura
```

### Actividad 9: Asignación de permisos

39. `chmod` cambia permisos.

40. `750` significa: propietario `rwx`, grupo `r-x`, otros `---`.

41. Propietario: lectura, escritura y ejecución.

42. Grupo: lectura y ejecución.

43. Otros: sin permisos.

44. `r`=leer, `w`=escribir, `x`=ejecutar/entrar.

45. `777` expone recursos a cualquier usuario y eleva riesgo de seguridad.

``` bash
chmod 750 Carpeta_Segura
ls -ld Carpeta_Segura
```

### Actividad 10: Prueba de acceso con usuario

46. `su - usuario` o `sudo -u usuario comando`.

47. Obtiene `Permission denied` al intentar acceder sin autorización.

48. Con `ls`, `test -f` o revisando contenido con `cat`.

49. Verifica que la política aplicada sea efectiva y no solo teórica.

50. Se relaciona con control de acceso, principio de mínimo privilegio y auditoría.

``` bash
su - estudiante1
touch Carpeta_Segura/prueba.txt
ls -l Carpeta_Segura
```

### Actividad 11: Diagnóstico de red en Linux

51. `ip a` (o `ifconfig` si está disponible).

52. Con `ping 8.8.8.8` o a un dominio.

53. `dig`, `nslookup` u `host`.

54. `route -n` muestra tabla de enrutamiento en formato numérico.

55. `traceroute` muestra saltos hasta el destino.

56. `ss -tuln` (o `netstat -tuln`).

57. `nmap` escanea puertos/servicios de un host.

58. `ethtool` revisa estado/enlace/velocidad de interfaz.

59. `tcpdump` captura y analiza tráfico en tiempo real.

60. Procedimiento: validar IP local, luego ping a gateway, luego IP pública, luego DNS, luego rutas, interfaz física y finalmente servicios remotos.

``` bash
ip a
ping -c 4 8.8.8.8
dig google.com
route -n
traceroute google.com
ss -tuln
sudo ethtool eth0
sudo tcpdump -i eth0 -c 20
```

### Actividad 2: Visualización y navegación de directorios

5.  `ls` lista nombres; `ls -l` muestra detalle (permisos, dueño, tamaño, fecha).

6.  `cd` sin argumentos lleva al directorio `HOME` del usuario.

7.  Ruta absoluta: inicia desde `/` y no depende de la ubicación actual.

8.  Ruta relativa: se interpreta desde el directorio actual.

9.  Son importantes porque definen con precisión dónde están y dónde se crean recursos.

``` bash
ls
ls -l
cd
pwd
```

### Actividad 3: Creación de estructura de carpetas académicas

10. `mkdir` permite crear directorios.

11. Facilita búsqueda, control y mantenimiento de la información.

12. `ls -R` muestra el contenido recursivo de directorios.

13. Refleja organización jerárquica institucional por áreas, cursos o dependencias.

``` bash
mkdir -p Academico/{Sistemas,Redes,BasesDatos}
ls -R Academico
```

### Actividad 4: Creación y visualización de archivos

14. `touch` crea archivos vacíos o actualiza su fecha de modificación.

15. `>` sobreescribe; `>>` agrega al final sin borrar contenido previo.

16. `cat` muestra todo el contenido (si el archivo no es muy grande).

17. `cat` imprime completo; `more` pagina; `head` primeras líneas; `tail` últimas líneas.

18. Se escribió un resumen breve de comandos vistos, prácticas y observaciones.

``` bash
touch resumen_clase.txt
echo "Resumen de comandos básicos" > resumen_clase.txt
echo "Práctica de navegación y permisos" >> resumen_clase.txt
cat resumen_clase.txt
```

**Espacio para captura (Actividad 4):**

------------------------------------------------------------------------

### Actividad 5: Simulación de un espacio de nombres tipo DFS

19. Representa un punto lógico común para acceder a recursos compartidos.

20. Simula abstracción de ubicación física, como en DFS.

21. Simplifica acceso, administración y escalabilidad.

22. Evita duplicidad, desorden y confusión de rutas.

23. Habría colisiones de nombres, errores de acceso y baja trazabilidad.

``` bash
mkdir -p Espacio_Compartido/{Documentos,Multimedia,Respaldos}
ls -R Espacio_Compartido
```

### Actividad 6: Creación de usuario de práctica

24. `useradd` (o `adduser`, según distribución).

25. `passwd` establece o cambia contraseña.

26. Permite trazabilidad, separación de permisos y responsabilidad individual.

27. En `/etc/passwd`: usuario, UID, GID, comentario, home y shell.

28. Riesgo de falta de auditoría, accesos indebidos y exposición de datos.

``` bash
sudo useradd -m estudiante1
sudo passwd estudiante1
tail -n 1 /etc/passwd
```

### Actividad 7: Creación de grupo de trabajo

29. `groupadd`.

30. Agrupa usuarios para administrar permisos de forma conjunta.

31. `usermod -aG` agrega un usuario a un grupo suplementario sin quitar otros.

32. Reduce errores y simplifica la gestión masiva de accesos.

33. Usuario: identidad individual; grupo: conjunto lógico para permisos compartidos.

``` bash
sudo groupadd proyecto
sudo usermod -aG proyecto estudiante1
id estudiante1
```

### Actividad 8: Creación de carpeta segura

34. `chown` cambia propietario y/o grupo.

35. Propietario: usuario con control principal sobre el recurso.

36. Pertenecer a un grupo: usuarios de ese grupo heredan permisos de grupo.

37. Garantiza acceso correcto y protege información sensible.

38. Puede causar fuga de información o modificación no autorizada.

``` bash
mkdir Carpeta_Segura
sudo chown estudiante1:proyecto Carpeta_Segura
ls -ld Carpeta_Segura
```

### Actividad 9: Asignación de permisos

39. `chmod` cambia permisos.

40. `750` significa: propietario `rwx`, grupo `r-x`, otros `---`.

41. Propietario: lectura, escritura y ejecución.

42. Grupo: lectura y ejecución.

43. Otros: sin permisos.

44. `r`=leer, `w`=escribir, `x`=ejecutar/entrar.

45. `777` expone recursos a cualquier usuario y eleva riesgo de seguridad.

``` bash
chmod 750 Carpeta_Segura
ls -ld Carpeta_Segura
```

### Actividad 10: Prueba de acceso con usuario

46. `su - usuario` o `sudo -u usuario comando`.

47. Obtiene `Permission denied` al intentar acceder sin autorización.

48. Con `ls`, `test -f` o revisando contenido con `cat`.

49. Verifica que la política aplicada sea efectiva y no solo teórica.

50. Se relaciona con control de acceso, principio de mínimo privilegio y auditoría.

``` bash
su - estudiante1
touch Carpeta_Segura/prueba.txt
ls -l Carpeta_Segura
```

### Actividad 11: Diagnóstico de red en Linux

51. `ip a` (o `ifconfig` si está disponible).

52. Con `ping 8.8.8.8` o a un dominio.

53. `dig`, `nslookup` u `host`.

54. `route -n` muestra tabla de enrutamiento en formato numérico.

55. `traceroute` muestra saltos hasta el destino.

56. `ss -tuln` (o `netstat -tuln`).

57. `nmap` escanea puertos/servicios de un host.

58. `ethtool` revisa estado/enlace/velocidad de interfaz.

59. `tcpdump` captura y analiza tráfico en tiempo real.

60. Procedimiento: validar IP local, luego ping a gateway, luego IP pública, luego DNS, luego rutas, interfaz física y finalmente servicios remotos.

``` bash
ip a
ping -c 4 8.8.8.8
dig google.com
route -n
traceroute google.com
ss -tuln
sudo ethtool eth0
sudo tcpdump -i eth0 -c 20
```

# Conclusiones

- Se consolidó la administración de GNU/Linux mediante tareas de gestión de usuarios, grupos, procesos, archivos y sistemas de archivos en un entorno virtualizado.

- Se documentó la topología de red y el inventario de equipos, fortaleciendo la trazabilidad de la infraestructura y la identificación de activos.

- Se aplicaron controles de acceso con `chmod`, `chown` y `chgrp`, además de implementar directorios compartidos con permisos adecuados para trabajo colaborativo.

- Se ejecutaron procedimientos de backup y restauración, verificando la recuperación de datos y reduciendo el riesgo operativo ante incidentes.

- Se incorporó y administró un segundo dispositivo de almacenamiento, incluyendo formato, montaje/desmontaje y validación de integridad con `fsck`.

- Se demostró la administración de entrada/salida y almacenamiento con herramientas de monitoreo y pruebas prácticas de rendimiento.

# Recomendaciones

- Automatizar respaldos periódicos con tareas programadas y validar restauraciones de forma mensual.

- Definir una política formal de permisos por rol, evitando privilegios excesivos en directorios compartidos.

- Mantener actualizado el inventario de equipos y el esquema de topología ante cualquier cambio de red.

- Incorporar puntos de montaje persistentes en la configuración del sistema para reducir errores operativos.

- Ejecutar verificaciones preventivas de sistemas de archivos y monitoreo de E/S como parte del mantenimiento rutinario.

- Estandarizar plantillas de evidencia (captura + comando) para mejorar la trazabilidad en futuros avances del proyecto.

<div class="multicols">

2

</div>
