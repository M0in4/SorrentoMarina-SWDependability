package theboys.sorrentomarina.models.modelsPrenotazione;

/**
 * @author theboys
 */
public class Ombrellone {

  private /*@ spec_public @*/ int id;
  private /*@ spec_public @*/ int num_riga;
  private /*@ spec_public @*/ int num_colonna;
  private /*@ spec_public @*/ int id_prenotazione;

  //@ public invariant id >= 0;
  //@ public invariant num_riga >= 0;
  //@ public invariant num_colonna >= 0;
  //@ public invariant id_prenotazione >= 0;

  /**
   * Costruttore crea un ombrellone vuoto
   */
  /*@ public normal_behavior
    @   ensures id == 0 && num_riga == 0 && num_colonna == 0 && id_prenotazione == 0;
    @*/
  public Ombrellone() {
    super();
  }

  /**
   * Costruttore crea un ombrellone con parametri
   *
   * @param id
   * @param num_riga
   * @param num_colonna
   * @param id_prenotazione
   */
  /*@ public normal_behavior
    @   requires id >= 0 && num_riga >= 0 && num_colonna >= 0 && id_prenotazione >= 0;
    @   ensures this.id == id && this.num_riga == num_riga && this.num_colonna == num_colonna &&
    @     this.id_prenotazione == id_prenotazione;
    @*/
  public Ombrellone(int id,int num_riga,int num_colonna,int id_prenotazione) {
    this.id=id;
    this.num_riga=num_riga;
    this.num_colonna=num_colonna;
    this.id_prenotazione=id_prenotazione;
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

  //@ ensures \result == num_riga;
  public /*@ pure @*/ int getNum_riga() {
    return num_riga;
  }

  /*@ public normal_behavior
    @   requires num_riga >= 0;
    @   assignable this.num_riga;
    @   ensures this.num_riga == num_riga;
    @*/
  public void setNum_riga(int num_riga) {
    this.num_riga = num_riga;
  }

  //@ ensures \result == num_colonna;
  public /*@ pure @*/ int getNum_colonna() {
    return num_colonna;
  }

  /*@ public normal_behavior
    @   requires num_colonna >= 0;
    @   assignable this.num_colonna;
    @   ensures this.num_colonna == num_colonna;
    @*/
  public void setNum_colonna(int num_colonna) {
    this.num_colonna = num_colonna;
  }

  //@ ensures \result == id_prenotazione;
  public /*@ pure @*/ int getId_prenotazione() {
    return id_prenotazione;
  }

  /*@ public normal_behavior
    @   requires id_prenotazione >= 0;
    @   assignable this.id_prenotazione;
    @   ensures this.id_prenotazione == id_prenotazione;
    @*/
  public void setId_prenotazione(int id_prenotazione) {
    this.id_prenotazione = id_prenotazione;
  }

  @Override
  //@ skipesc
  public String toString() {
    return "Ombrellone(id=" + id + ", num_riga=" + num_riga + ", num_colonna=" + num_colonna + ", id_prenotazione=" + id_prenotazione + ")";
  }
}
