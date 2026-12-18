package theboys.sorrentomarina.models.modelsPrenotazione;

/**
 * @author theboys
 */
public /*@ nullable_by_default @*/ class Prenotazione {
  private /*@ spec_public @*/ int id;
  private /*@ spec_public @*/ String data_inizio;
  private /*@ spec_public @*/ String data_fine;
  private /*@ spec_public @*/ int num_posti;
  private /*@ spec_public @*/ float costo;
  private /*@ spec_public @*/ String codice;
  private /*@ spec_public @*/ int id_lido;
  private /*@ spec_public @*/ int id_turista;

  //@ public invariant id >= 0;
  //@ public invariant num_posti >= 0;
  //@ public invariant costo >= 0;
  //@ public invariant id_lido >= 0;
  //@ public invariant id_turista >= 0;

  /**
   * Costruttore crea una prenotazione vuota
   */
  /*@ public normal_behavior
    @   ensures id == 0 && num_posti == 0 && costo == 0 && id_lido == 0 && id_turista == 0;
    @*/
  public Prenotazione() {super();  }

  /**
   * Costruttore crea una prenotazione con paramentri
   *
   * @param id
   * @param data_inizio
   * @param data_fine
   * @param num_posti
   * @param costo
   * @param id_lido
   * @param id_turista
   */
  /*@ public normal_behavior
    @   requires id >= 0 && num_posti >= 0 && costo >= 0 && id_lido >= 0 && id_turista >= 0;
    @   ensures this.id == id && this.data_inizio == data_inizio &&
    @     this.data_fine == data_fine && this.num_posti == num_posti && this.costo == costo &&
    @     this.codice == codice && this.id_lido == id_lido && this.id_turista == id_turista;
    @*/
  public Prenotazione(int id, String data_inizio, String data_fine, int num_posti, float costo, String codice, int id_lido, int id_turista) {
    this.id = id;
    this.data_inizio = data_inizio;
    this.data_fine = data_fine;
    this.num_posti = num_posti;
    this.costo = costo;
    this.codice = codice;
    this.id_lido = id_lido;
    this.id_turista = id_turista;
  }

  /**
   * Costruttore crea una prenotazione con paramentri escluso id
   *
   * @param data_inizio
   * @param data_fine
   * @param num_posti
   * @param costo
   * @param id_lido
   * @param id_turista
   */
  /*@ public normal_behavior
    @   requires num_posti >= 0 && costo >= 0 && id_lido >= 0 && id_turista >= 0;
    @   ensures this.data_inizio == data_inizio && this.data_fine == data_fine &&
    @     this.num_posti == num_posti && this.costo == costo && this.codice == codice &&
    @     this.id_lido == id_lido && this.id_turista == id_turista && id == 0;
    @*/
  public Prenotazione(String data_inizio, String data_fine, int num_posti, float costo, String codice, int id_lido, int id_turista) {
    this.data_inizio = data_inizio;
    this.data_fine = data_fine;
    this.num_posti = num_posti;
    this.costo = costo;
    this.codice = codice;
    this.id_lido = id_lido;
    this.id_turista = id_turista;
  }


  // Generated getter and setter methods
  //@ ensures \result == id;
  public /*@ pure @*/ int getId() {
    return id;
  }

  /*@ public normal_behavior
    @   requires id >= 0;
    @   assignable this.id;
    @   ensures this.id == id;
    @*/
  public void setId(int id) {
    this.id = id;
  }

  //@ ensures \result == data_inizio;
  public /*@ pure @*/ String getData_inizio() {
    return data_inizio;
  }

  /*@ public normal_behavior
    @   assignable this.data_inizio;
    @   ensures this.data_inizio == data_inizio;
    @*/
  public void setData_inizio(String data_inizio) {
    this.data_inizio = data_inizio;
  }

  //@ ensures \result == data_fine;
  public /*@ pure @*/ String getData_fine() {
    return data_fine;
  }

  /*@ public normal_behavior
    @   assignable this.data_fine;
    @   ensures this.data_fine == data_fine;
    @*/
  public void setData_fine(String data_fine) {
    this.data_fine = data_fine;
  }

  //@ ensures \result == num_posti;
  public /*@ pure @*/ int getNum_posti() {
    return num_posti;
  }

  /*@ public normal_behavior
    @   requires num_posti >= 0;
    @   assignable this.num_posti;
    @   ensures this.num_posti == num_posti;
    @*/
  public void setNum_posti(int num_posti) {
    this.num_posti = num_posti;
  }

  //@ ensures \result == costo;
  public /*@ pure @*/ float getCosto() {
    return costo;
  }

  /*@ public normal_behavior
    @   requires costo >= 0;
    @   assignable this.costo;
    @   ensures this.costo == costo;
    @*/
  public void setCosto(float costo) {
    this.costo = costo;
  }

  //@ ensures \result == codice;
  public /*@ pure @*/ String getCodice() {
    return codice;
  }

  /*@ public normal_behavior
    @   assignable this.codice;
    @   ensures this.codice == codice;
    @*/
  public void setCodice(String codice) {
    this.codice = codice;
  }

  //@ ensures \result == id_lido;
  public /*@ pure @*/ int getId_lido() {
    return id_lido;
  }

  /*@ public normal_behavior
    @   requires id_lido >= 0;
    @   assignable this.id_lido;
    @   ensures this.id_lido == id_lido;
    @*/
  public void setId_lido(int id_lido) {
    this.id_lido = id_lido;
  }

  //@ ensures \result == id_turista;
  public /*@ pure @*/ int getId_turista() {
    return id_turista;
  }

  /*@ public normal_behavior
    @   requires id_turista >= 0;
    @   assignable this.id_turista;
    @   ensures this.id_turista == id_turista;
    @*/
  public void setId_turista(int id_turista) {
    this.id_turista = id_turista;
  }

  @Override
  //@ skipesc
  public String toString() {
    return "Prenotazione(id=" + id + ", data_inizio=" + data_inizio + ", data_fine=" + data_fine + 
           ", num_posti=" + num_posti + ", costo=" + costo + ", codice=" + codice + 
           ", id_lido=" + id_lido + ", id_turista=" + id_turista + ")";
  }
}
