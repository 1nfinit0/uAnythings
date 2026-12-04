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
