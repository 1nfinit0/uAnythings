<div class="center">

Docente: **Miguel Ángel, Robledo Coveñas**  

</div>

<div class="center">

**Índice**

</div>

# Introducción

En el ámbito de la ingeniería de software, la refactorización de código suele significar un proceso que no genera cambios en la funcionalidad o comportamiento de un sistema, sin emabrgo si se realiza de manera correcta, se tiene prueba clara de que mejora la calidad del código, eficiencia, mantenibilidad y legibilidad especialmente cuando se orienta a la implementación de patrones de diseño o la aplicación de principios como lo es SOLID.

Un ejemplo de esto último lo explica , según el autor, la aplicación de principios SOLID en un sistema heredado con 20 años de deuda técnica, permitió mejorar la mantenibilidad y legibilidad del código, además de reducir la complejidad y el acoplamiento entre clases. Por otro lado, demuestra cómo la automatización de refactorizaciones relacionadas con la inyección de dependencias y la aplicación del patrón Factory Method reporta mejoras de hasta 19,11% en la capacidad de prueba mediante refactorizaciones hacia patrones creacionales.

En ese sentido, el presente informe de proyecto tiene como objetivo principal la refactorización de un sistema de nóminas, aplicando patrones de diseño y principios SOLID, con el fin de mejorar la calidad del código y la eficiencia del sistema. Para ello, se realizará un análisis detallado del código existente, identificando áreas de mejora y aplicando las técnicas de refactorización adecuadas.

# Problemática

Se presenta el caso de un sistema de nóminas que ha sido desarrollado y mantenido durante varios años, acumulando una considerable deuda técnica. El código existente carece de una estructura clara y presenta un alto grado de acoplamiento entre las clases, lo que dificulta su mantenimiento y evolución. Además, la falta de aplicación de principios SOLID y patrones de diseño ha llevado a una disminución en la calidad del código, afectando la eficiencia y la legibilidad del sistema.

## Definciencias del código original

Aquí se explica cada deficiencia de código original asociado a la refactorización.

## Necesidad de la refactorización

<figure id="fig:codigo_modelo9">
<div class="minipage">
<div class="sourceCode" id="cb1" data-frame="lines" data-linenos="" data-breaklines="" data-fontsize="\small"><pre class="sourceCode java"><code class="sourceCode java"><span id="cb1-1"><a href="#cb1-1" aria-hidden="true" tabindex="-1"></a>  <span class="kw">public</span> <span class="dt">double</span> <span class="fu">calculateGrossSalary</span><span class="op">(</span>Employee employee<span class="op">)</span> <span class="op">{</span></span>
<span id="cb1-2"><a href="#cb1-2" aria-hidden="true" tabindex="-1"></a>  <span class="co">// DEFICIENCIA OCP + STRATEGY:</span></span>
<span id="cb1-3"><a href="#cb1-3" aria-hidden="true" tabindex="-1"></a>  <span class="co">//</span></span>
<span id="cb1-4"><a href="#cb1-4" aria-hidden="true" tabindex="-1"></a>  <span class="co">// La clase conoce todos los tipos de trabajador</span></span>
<span id="cb1-5"><a href="#cb1-5" aria-hidden="true" tabindex="-1"></a>  <span class="co">// y sus respectivos algoritmos de calculo.</span></span>
<span id="cb1-6"><a href="#cb1-6" aria-hidden="true" tabindex="-1"></a>  <span class="co">//</span></span>
<span id="cb1-7"><a href="#cb1-7" aria-hidden="true" tabindex="-1"></a>  <span class="co">// Si agregamos un trabajador por comision,</span></span>
<span id="cb1-8"><a href="#cb1-8" aria-hidden="true" tabindex="-1"></a>  <span class="co">// tendremos que modificar este metodo.</span></span>
<span id="cb1-9"><a href="#cb1-9" aria-hidden="true" tabindex="-1"></a>    <span class="cf">if</span> <span class="op">(</span>employee<span class="op">.</span><span class="fu">getType</span><span class="op">().</span><span class="fu">equals</span><span class="op">(</span><span class="st">&quot;MONTHLY&quot;</span><span class="op">))</span> <span class="op">{</span></span>
<span id="cb1-10"><a href="#cb1-10" aria-hidden="true" tabindex="-1"></a>      <span class="cf">return</span> employee<span class="op">.</span><span class="fu">getBaseSalary</span><span class="op">();</span></span>
<span id="cb1-11"><a href="#cb1-11" aria-hidden="true" tabindex="-1"></a>    <span class="op">}</span> <span class="cf">else</span> <span class="cf">if</span> <span class="op">(</span>employee<span class="op">.</span><span class="fu">getType</span><span class="op">().</span><span class="fu">equals</span><span class="op">(</span><span class="st">&quot;HOURLY&quot;</span><span class="op">))</span> <span class="op">{</span></span>
<span id="cb1-12"><a href="#cb1-12" aria-hidden="true" tabindex="-1"></a>      <span class="cf">return</span> employee<span class="op">.</span><span class="fu">getHourlyRate</span><span class="op">()</span></span>
<span id="cb1-13"><a href="#cb1-13" aria-hidden="true" tabindex="-1"></a>           <span class="op">*</span> employee<span class="op">.</span><span class="fu">getHoursWorked</span><span class="op">();</span></span>
<span id="cb1-14"><a href="#cb1-14" aria-hidden="true" tabindex="-1"></a>    <span class="op">}</span> <span class="cf">else</span> <span class="op">{</span></span>
<span id="cb1-15"><a href="#cb1-15" aria-hidden="true" tabindex="-1"></a>      <span class="cf">throw</span> <span class="kw">new</span> <span class="bu">IllegalArgumentException</span><span class="op">(</span></span>
<span id="cb1-16"><a href="#cb1-16" aria-hidden="true" tabindex="-1"></a>          <span class="st">&quot;Tipo de trabajador desconocido&quot;</span></span>
<span id="cb1-17"><a href="#cb1-17" aria-hidden="true" tabindex="-1"></a>      <span class="op">);</span></span>
<span id="cb1-18"><a href="#cb1-18" aria-hidden="true" tabindex="-1"></a>    <span class="op">}</span></span>
<span id="cb1-19"><a href="#cb1-19" aria-hidden="true" tabindex="-1"></a>  <span class="op">}</span></span></code></pre></div>
</div>
<figcaption>Ejemplo de código Java que muestra la lógica anterior a al aplicación de principios SOLID.</figcaption>
</figure>

# Propuesta de Solución

Aquí se explica la propuesta de solución para refactorizar el código del sistema de nóminas, aplicando principios SOLID y patrones de diseño.

## Objetivo puntual de cada refactorizaicón

## Funcionalidad del sistema que se refactoriza

## Arquitectura y organización de clases

### Diagrama UML original del sistema

### Diagrama UML refactorizado del sistema

### Diagramas UML de cada patrón

# Aplicaición de principios SOLID

Cada fragmento de código sin factorizar y refactorizado explicando la aplicación de cada principio.

## Single Responsability Principle

## Open/clone Principle

## Liskov Substitution Principle

## Interface Segregation Principle

## Dependency Inversion Principle

# Implementación de los patrones de diseño

## Factory Method

## Adapter

## Strategy

# Implementación y Funcionamiento

## Descripción de la ejecución

## Resultados

# Comparación

## Modularidad y manteninbilidad

# Conclusiones

<div class="multicols">

2

</div>
