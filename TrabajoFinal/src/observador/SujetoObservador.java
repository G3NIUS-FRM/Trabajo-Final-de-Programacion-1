package observador;

import java.util.ArrayList;
import java.util.List;

public abstract class SujetoObservador {

  private final List<Observador> observadores = new ArrayList<>();

  public void suscribir(Observador observador) {
    if (!observadores.contains(observador)) {
      observadores.add(observador);
    }
  }

  public void cancelar(Observador observador) {
    observadores.remove(observador);
  }

  protected void notificar() {
    for (Observador observador : new ArrayList<>(observadores)) {
      observador.alActualizar();
    }
  }
}
