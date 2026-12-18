package theboys.sorrentomarina.models.modelsLido;

/**
 * @author theboys
 */
public class Servizio {
  private /*@ spec_public @*/ int id;
  private /*@ spec_public @*/ boolean bar;
  private /*@ spec_public @*/ boolean ristorante;
  private /*@ spec_public @*/ boolean animazione;
  private /*@ spec_public @*/ boolean wifi;
  private /*@ spec_public @*/ boolean cabina;
  private /*@ spec_public @*/ boolean beach_volley;
  private /*@ spec_public @*/ boolean canoa;

  //@ public invariant id >= 0;

  /**
   * Costruttore di servizi vuoto
   */
  /*@ public normal_behavior
    @   ensures id == 0 && !bar && !ristorante && !animazione && !wifi
    @     && !cabina && !beach_volley && !canoa;
    @*/
  public Servizio() {
    super();
  }

  /**
   * Costruttore di servizi con parametri
   *
   * @param id
   * @param bar
   * @param ristorante
   * @param animazione
   * @param wifi
   * @param cabina
   * @param beach_volley
   * @param canoa
   */
  /*@ public normal_behavior
    @   requires id >= 0;
    @   ensures this.id == id && this.bar == bar && this.ristorante == ristorante
    @     && this.animazione == animazione && this.wifi == wifi && this.cabina == cabina
    @     && this.beach_volley == beach_volley && this.canoa == canoa;
    @*/
  public Servizio(int id, boolean bar, boolean ristorante, boolean animazione, boolean wifi, boolean cabina, boolean beach_volley, boolean canoa) {
    this.id = id;
    this.bar = bar;
    this.ristorante = ristorante;
    this.animazione = animazione;
    this.wifi = wifi;
    this.cabina = cabina;
    this.beach_volley = beach_volley;
    this.canoa = canoa;
  }

  /**
   * Costruttore di sevizi con un unico valore
   * @param b
   */
  /*@ public normal_behavior
    @   ensures id == 0 && bar == b && ristorante == b && animazione == b && wifi == b
    @     && cabina == b && beach_volley == b && canoa == b;
    @*/
  public Servizio(boolean b) {
    this.bar = b;
    this.ristorante = b;
    this.animazione = b;
    this.wifi = b;
    this.cabina = b;
    this.beach_volley = b;
    this.canoa = b;
  }

  /**
   * Costruttore di servizi con parametri escluso id
   *
   * @param bar
   * @param ristorante
   * @param animazione
   * @param wifi
   * @param cabina
   * @param beach_volley
   * @param canoa
   */
  /*@ public normal_behavior
    @   ensures id == 0 && this.bar == bar && this.ristorante == ristorante
    @     && this.animazione == animazione && this.wifi == wifi && this.cabina == cabina
    @     && this.beach_volley == beach_volley && this.canoa == canoa;
    @*/
  public Servizio(boolean bar, boolean ristorante, boolean animazione, boolean wifi, boolean cabina, boolean beach_volley, boolean canoa) {
    this.bar = bar;
    this.ristorante = ristorante;
    this.animazione = animazione;
    this.wifi = wifi;
    this.cabina = cabina;
    this.beach_volley = beach_volley;
    this.canoa = canoa;
  }

  /**
   * Verifica che tutti i servizi siano settati a false
   *
   * @return boolean
   */
  /*@ public normal_behavior
    @   ensures \result <==> !(bar || ristorante || animazione || wifi || cabina
    @     || beach_volley || canoa);
    @ pure
    @*/
  public boolean isAllFalse() {
    if (!(this.bar || this.ristorante || this.animazione || this.wifi || this.cabina || this.beach_volley || this.canoa)) {
      return true;
    } else {
      return false;
    }
  }

  // Getter methods
  //@ ensures \result == id;
  public /*@ pure @*/ int getId() {
    return id;
  }

  //@ ensures \result == bar;
  public /*@ pure @*/ boolean isBar() {
    return bar;
  }

  //@ ensures \result == ristorante;
  public /*@ pure @*/ boolean isRistorante() {
    return ristorante;
  }

  //@ ensures \result == animazione;
  public /*@ pure @*/ boolean isAnimazione() {
    return animazione;
  }

  //@ ensures \result == wifi;
  public /*@ pure @*/ boolean isWifi() {
    return wifi;
  }

  //@ ensures \result == cabina;
  public /*@ pure @*/ boolean isCabina() {
    return cabina;
  }

  //@ ensures \result == beach_volley;
  public /*@ pure @*/ boolean isBeach_volley() {
    return beach_volley;
  }

  //@ ensures \result == canoa;
  public /*@ pure @*/ boolean isCanoa() {
    return canoa;
  }

  // Setter methods
  /*@ public normal_behavior
    @   requires id >= 0;
    @   assignable this.id;
    @   ensures this.id == id;
    @*/
  public void setId(int id) {
    this.id = id;
  }

  /*@ public normal_behavior
    @   assignable this.bar;
    @   ensures this.bar == bar;
    @*/
  public void setBar(boolean bar) {
    this.bar = bar;
  }

  /*@ public normal_behavior
    @   assignable this.ristorante;
    @   ensures this.ristorante == ristorante;
    @*/
  public void setRistorante(boolean ristorante) {
    this.ristorante = ristorante;
  }

  /*@ public normal_behavior
    @   assignable this.animazione;
    @   ensures this.animazione == animazione;
    @*/
  public void setAnimazione(boolean animazione) {
    this.animazione = animazione;
  }

  /*@ public normal_behavior
    @   assignable this.wifi;
    @   ensures this.wifi == wifi;
    @*/
  public void setWifi(boolean wifi) {
    this.wifi = wifi;
  }

  /*@ public normal_behavior
    @   assignable this.cabina;
    @   ensures this.cabina == cabina;
    @*/
  public void setCabina(boolean cabina) {
    this.cabina = cabina;
  }

  /*@ public normal_behavior
    @   assignable this.beach_volley;
    @   ensures this.beach_volley == beach_volley;
    @*/
  public void setBeach_volley(boolean beach_volley) {
    this.beach_volley = beach_volley;
  }

  /*@ public normal_behavior
    @   assignable this.canoa;
    @   ensures this.canoa == canoa;
    @*/
  public void setCanoa(boolean canoa) {
    this.canoa = canoa;
  }
}
