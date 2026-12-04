public class ListaSimple {

  public Nodo cab;
  public Nodo fin;

  public ListaSimple() {
    cab = fin = null;
  }

  public String mostrarLista() {
    String mensaje = "";
    if (cab == null) {
      return "Lista vacía";
    }

    for (Nodo i = cab; i != null; i = i.sig) {
      mensaje += i.toString() + "-->";
    }
    return mensaje;
  }

  public void agregarInicio(Nodo nuevo) {
    if (cab == null) {
      cab = nuevo;
      fin = nuevo;
      nuevo.sig = null;
    } else {
      nuevo.sig = cab;
      cab = nuevo;
    }
  }

  public void agregarFinal(Nodo nuevo) {
    if (cab == null) {
      cab = nuevo;
      fin = nuevo;
    } else {
      fin.sig = nuevo;
      fin = nuevo;
    }
  }

  public void eliminarInicio() {
    if (cab != null) {
      cab = cab.sig;
      if (cab == null) {
        fin = null;
      }
    }
  }

  public void eliminarFinal() {
    if (cab != null) {
      if (cab == fin) {
        cab = fin = null;
      } else {
        for (Nodo i = cab; i.sig != null; i = i.sig) {
          if (i.sig == fin) {
            fin = i;
            i.sig = null;
            break;
          }
        }
      }
    }
  }

  // Método auxiliar para buscar la decisión de un paso específico
  public Nodo buscarPorId(int id) {
    for (Nodo i = cab; i != null; i = i.sig) {
      if (i.getId() == id) {
        return i;
      }
    }
    return null;
  }
}
