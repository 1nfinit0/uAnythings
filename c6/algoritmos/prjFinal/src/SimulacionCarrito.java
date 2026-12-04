public class SimulacionCarrito {

  // Mapa de la pista (7 filas x 15 columnas)
  // # = Pared / Obstáculo (█)
  // . = Camino libre (·)
  // C = Posición inicial del Carrito (🏎️)
  // G = Meta / Goal (🏁)
  private static final String[] MAPA_BASE = {
    "###############", // 0
    "#...#........G#", // 1
    "#.#.#.###.#####", // 2
    "C.#...###.#####", // 3
    "#.#.#.###.#####", // 4
    "###.......#...#", // 5
    "###############"  // 6
  };

  private final int velocidadMs;

  public SimulacionCarrito() {
    this.velocidadMs = 150; // 150 ms por paso
  }

  public SimulacionCarrito(int velocidadMs) {
    this.velocidadMs = velocidadMs;
  }

  public void ejecutar() {
    ListaSimple listaRuta = new ListaSimple();
    int intento = 1;
    boolean objetivoAlcanzado = false;

    System.out.println("==========================================================");
    System.out.println("  INICIANDO SIMULACIÓN DE RECORRIDO DEL CARRITO CON LISTA");
    System.out.println("==========================================================");
    pausa(500);

    while (!objetivoAlcanzado) {
      int filActual = 3;
      int colActual = 1;
      int pasoId = 0;
      int ultimoColObstaculo = -1;
      boolean choco = false;

      System.out.println("\n----------------------------------------------------------");
      System.out.println("  🏎️  INICIANDO INTENTO #" + intento);
      System.out.println("  Ruta actual en ListaSimple:");
      System.out.println("  " + listaRuta.mostrarLista());
      System.out.println("----------------------------------------------------------");
      pausa(500);

      while (!choco && !objetivoAlcanzado) {
        imprimirEstado(MAPA_BASE, filActual, colActual, intento, listaRuta, "Avanzando...");
        pausa(velocidadMs);

        // Verificamos si llegamos a la meta
        if (filActual == 1 && colActual == 13) {
          objetivoAlcanzado = true;
          imprimirEstado(MAPA_BASE, filActual, colActual, intento, listaRuta, "🎉 ¡LLEGADA A LA META CON ÉXITO!");
          System.out.println("\n==========================================================");
          System.out.println("  🏁 ¡SIMULACIÓN COMPLETADA EN " + intento + " INTENTO(S)! 🏁");
          System.out.println("  Ruta final óptima almacenada en ListaSimple:");
          System.out.println("  " + listaRuta.mostrarLista());
          System.out.println("==========================================================");
          break;
        }

        // Detectar si hay un obstáculo enfrente a la derecha
        if (colActual + 1 < MAPA_BASE[0].length() && MAPA_BASE[filActual].charAt(colActual + 1) == '#' && colActual != ultimoColObstaculo) {
          pasoId++;
          ultimoColObstaculo = colActual;

          Nodo nodoExistente = listaRuta.buscarPorId(pasoId);
          String decision;

          if (nodoExistente != null) {
            decision = nodoExistente.getNombre();
            System.out.println("  [MEMORIA ListaSimple] Paso " + pasoId + ": Aplicando decisión guardada -> " + decision);
          } else {
            // Método rándom para elegir ARRIBA o ABAJO
            boolean elegirArriba = Math.random() < 0.5;
            decision = elegirArriba ? "ARRIBA" : "ABAJO";

            Nodo nuevoNodo = new Nodo(pasoId, decision, pasoId * 10.0);
            listaRuta.agregarFinal(nuevoNodo);
            System.out.println("  [RÁNDOM] Paso " + pasoId + ": Obstáculo detectado. Decisión rándom -> " + decision);
          }

          pausa(velocidadMs);

          if (decision.equals("ARRIBA")) {
            int targetFil = filActual - 1;
            if (targetFil >= 0 && MAPA_BASE[targetFil].charAt(colActual) == '#') {
              // Colisión al intentar subir
              choco = true;
              imprimirChoque(MAPA_BASE, targetFil, colActual, intento, listaRuta, pasoId, decision);
              actualizarDecision(listaRuta, pasoId, "ABAJO");
            } else {
              filActual = targetFil;
              // Subir hasta tener paso libre a la derecha
              while (filActual > 0 && MAPA_BASE[filActual].charAt(colActual + 1) == '#') {
                if (MAPA_BASE[filActual - 1].charAt(colActual) == '#') {
                  choco = true;
                  imprimirChoque(MAPA_BASE, filActual - 1, colActual, intento, listaRuta, pasoId, decision);
                  actualizarDecision(listaRuta, pasoId, "ABAJO");
                  break;
                }
                filActual--;
              }
            }
          } else { // ABAJO
            int targetFil = filActual + 1;
            if (targetFil < MAPA_BASE.length && MAPA_BASE[targetFil].charAt(colActual) == '#') {
              // Colisión al intentar bajar
              choco = true;
              imprimirChoque(MAPA_BASE, targetFil, colActual, intento, listaRuta, pasoId, decision);
              actualizarDecision(listaRuta, pasoId, "ARRIBA");
            } else {
              filActual = targetFil;
              // Bajar hasta tener paso libre a la derecha
              while (filActual < MAPA_BASE.length - 1 && MAPA_BASE[filActual].charAt(colActual + 1) == '#') {
                if (MAPA_BASE[filActual + 1].charAt(colActual) == '#') {
                  choco = true;
                  imprimirChoque(MAPA_BASE, filActual + 1, colActual, intento, listaRuta, pasoId, decision);
                  actualizarDecision(listaRuta, pasoId, "ARRIBA");
                  break;
                }
                filActual++;
              }
            }
          }

          if (choco) {
            System.out.println("  💥 [CHOQUE] Intento #" + intento + " fallido.");
            System.out.println("  Se ha corregido la decisión del Paso " + pasoId + " en ListaSimple para el siguiente intento.");
            pausa(800);
            intento++;
          }
        } else {
          // Avanzar normalmente hacia la derecha
          colActual++;
        }
      }
    }
  }

  private void actualizarDecision(ListaSimple lista, int pasoId, String nuevaDecision) {
    Nodo n = lista.buscarPorId(pasoId);
    if (n != null) {
      n.setNombre(nuevaDecision);
    }
  }

  private void imprimirEstado(String[] mapa, int carFil, int carCol, int intento, ListaSimple lista, String accion) {
    limpiarPantalla();
    System.out.println("==========================================================");
    System.out.println("  INTENTO #" + intento + " | Estado: " + accion);
    System.out.println("  Contenido de ListaSimple:");
    System.out.println("  " + lista.mostrarLista());
    System.out.println("----------------------------------------------------------");

    for (int r = 0; r < mapa.length; r++) {
      StringBuilder sb = new StringBuilder("  ");
      for (int c = 0; c < mapa[r].length(); c++) {
        if (r == carFil && c == carCol) {
          sb.append("🏎️ ");
        } else {
          char celda = mapa[r].charAt(c);
          if (celda == '#') sb.append("█ ");
          else if (celda == 'G') sb.append("🏁");
          else sb.append("· ");
        }
      }
      System.out.println(sb.toString());
    }
    System.out.println("==========================================================");
  }

  private void imprimirChoque(String[] mapa, int crashFil, int crashCol, int intento, ListaSimple lista, int pasoId, String decision) {
    limpiarPantalla();
    System.out.println("==========================================================");
    System.out.println("  💥 CHOQUE OCURRIDO EN INTENTO #" + intento);
    System.out.println("  Paso #" + pasoId + " falló al ir hacia: " + decision);
    System.out.println("  Contenido de ListaSimple:");
    System.out.println("  " + lista.mostrarLista());
    System.out.println("----------------------------------------------------------");

    for (int r = 0; r < mapa.length; r++) {
      StringBuilder sb = new StringBuilder("  ");
      for (int c = 0; c < mapa[r].length(); c++) {
        if (r == crashFil && c == crashCol) {
          sb.append("💥");
        } else {
          char celda = mapa[r].charAt(c);
          if (celda == '#') sb.append("█ ");
          else if (celda == 'G') sb.append("🏁");
          else sb.append("· ");
        }
      }
      System.out.println(sb.toString());
    }
    System.out.println("==========================================================");
  }

  private void limpiarPantalla() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }

  private void pausa(int ms) {
    try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
