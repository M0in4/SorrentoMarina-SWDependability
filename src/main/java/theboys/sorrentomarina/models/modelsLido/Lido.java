package theboys.sorrentomarina.models.modelsLido;
/**
 * @author theboys
 */
public /*@ nullable_by_default @*/ class Lido {
  private /*@ spec_public @*/ int id;
  private /*@ spec_public @*/ String nome;
  private /*@ spec_public @*/ String indirizzo;
  private /*@ spec_public @*/ String telefono;
  private /*@ spec_public @*/ String email;
  private /*@ spec_public @*/ String logo;
  private /*@ spec_public @*/ float prezzo_singolo;
  private /*@ spec_public @*/ int num_righe;
  private /*@ spec_public @*/ int num_colonne;
  private /*@ spec_public @*/ int id_servizi;
  private /*@ spec_public @*/ int id_resp_ente;

  //@ public invariant id >= 0;
  //@ public invariant prezzo_singolo >= 0;
  //@ public invariant num_righe >= 0;
  //@ public invariant num_colonne >= 0;
  //@ public invariant id_servizi >= 0;
  //@ public invariant id_resp_ente >= 0;

  /**
   * Costruttore crea un lido vuoto
   */
  /*@ public normal_behavior
    @   ensures id == 0 && prezzo_singolo == 0 && num_righe == 0 && num_colonne == 0 &&
    @     id_servizi == 0 && id_resp_ente == 0;
    @*/
  public Lido() {
    super();
  }

  /**
   * Costruttore crea un lido con parametri
   *
   * @param id
   * @param nome
   * @param indirizzo
   * @param telefono
   * @param email
   * @param logo
   * @param prezzo_singolo
   * @param num_righe
   * @param num_colonne
   * @param id_servizi
   * @param id_resp_ente
   */
  /*@ public normal_behavior
    @   requires id >= 0 && prezzo_singolo >= 0 && num_righe >= 0 && num_colonne >= 0 && id_servizi >= 0 && id_resp_ente >= 0;
    @   ensures this.id == id && this.nome == nome && this.indirizzo == indirizzo &&
    @     this.telefono == telefono && this.email == email && this.logo == logo &&
    @     this.prezzo_singolo == prezzo_singolo && this.num_righe == num_righe &&
    @     this.num_colonne == num_colonne && this.id_servizi == id_servizi &&
    @     this.id_resp_ente == id_resp_ente;
    @*/
  public Lido(int id, String nome, String indirizzo, String telefono, String email, String logo, float prezzo_singolo, int num_righe, int num_colonne, int id_servizi, int id_resp_ente) {
    this.id = id;
    this.nome = nome;
    this.indirizzo = indirizzo;
    this.telefono = telefono;
    this.email = email;
    this.logo = logo;
    this.prezzo_singolo = prezzo_singolo;
    this.num_righe = num_righe;
    this.num_colonne = num_colonne;
    this.id_servizi = id_servizi;
    this.id_resp_ente = id_resp_ente;
  }

  /**
   * Metodo to string
   *
   * @return String - stringa che riassume lo stato del lido
   */
  @Override
  //@ skipesc
  public String toString() {
    return "Lido[id=" + this.id + ", nome=" + this.nome + ", indirizzo=" + this.indirizzo + ", telefono=" + this.telefono + ", email=" + this.email + ", prezzo_singolo=" + this.prezzo_singolo + "]";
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

  //@ ensures \result == nome;
  public /*@ pure @*/ String getNome() {
    return nome;
  }

  /*@ public normal_behavior
    @   assignable this.nome;
    @   ensures this.nome == nome;
    @*/
  public void setNome(String nome) {
    this.nome = nome;
  }

  //@ ensures \result == indirizzo;
  public /*@ pure @*/ String getIndirizzo() {
    return indirizzo;
  }

  /*@ public normal_behavior
    @   assignable this.indirizzo;
    @   ensures this.indirizzo == indirizzo;
    @*/
  public void setIndirizzo(String indirizzo) {
    this.indirizzo = indirizzo;
  }

  //@ ensures \result == telefono;
  public /*@ pure @*/ String getTelefono() {
    return telefono;
  }

  /*@ public normal_behavior
    @   assignable this.telefono;
    @   ensures this.telefono == telefono;
    @*/
  public void setTelefono(String telefono) {
    this.telefono = telefono;
  }

  //@ ensures \result == email;
  public /*@ pure @*/ String getEmail() {
    return email;
  }

  /*@ public normal_behavior
    @   assignable this.email;
    @   ensures this.email == email;
    @*/
  public void setEmail(String email) {
    this.email = email;
  }

  //@ ensures \result == logo;
  public /*@ pure @*/ String getLogo() {
    return logo;
  }

  /*@ public normal_behavior
    @   assignable this.logo;
    @   ensures this.logo == logo;
    @*/
  public void setLogo(String logo) {
    this.logo = logo;
  }

  //@ ensures \result == prezzo_singolo;
  public /*@ pure @*/ float getPrezzo_singolo() {
    return prezzo_singolo;
  }

  /*@ public normal_behavior
    @   requires prezzo_singolo >= 0;
    @   assignable this.prezzo_singolo;
    @   ensures this.prezzo_singolo == prezzo_singolo;
    @*/
  public void setPrezzo_singolo(float prezzo_singolo) {
    this.prezzo_singolo = prezzo_singolo;
  }

  //@ ensures \result == num_righe;
  public /*@ pure @*/ int getNum_righe() {
    return num_righe;
  }

  /*@ public normal_behavior
    @   requires num_righe >= 0;
    @   assignable this.num_righe;
    @   ensures this.num_righe == num_righe;
    @*/
  public void setNum_righe(int num_righe) {
    this.num_righe = num_righe;
  }

  //@ ensures \result == num_colonne;
  public /*@ pure @*/ int getNum_colonne() {
    return num_colonne;
  }

  /*@ public normal_behavior
    @   requires num_colonne >= 0;
    @   assignable this.num_colonne;
    @   ensures this.num_colonne == num_colonne;
    @*/
  public void setNum_colonne(int num_colonne) {
    this.num_colonne = num_colonne;
  }

  //@ ensures \result == id_servizi;
  public /*@ pure @*/ int getId_servizi() {
    return id_servizi;
  }

  /*@ public normal_behavior
    @   requires id_servizi >= 0;
    @   assignable this.id_servizi;
    @   ensures this.id_servizi == id_servizi;
    @*/
  public void setId_servizi(int id_servizi) {
    this.id_servizi = id_servizi;
  }

  //@ ensures \result == id_resp_ente;
  public /*@ pure @*/ int getId_resp_ente() {
    return id_resp_ente;
  }

  /*@ public normal_behavior
    @   requires id_resp_ente >= 0;
    @   assignable this.id_resp_ente;
    @   ensures this.id_resp_ente == id_resp_ente;
    @*/
  public void setId_resp_ente(int id_resp_ente) {
    this.id_resp_ente = id_resp_ente;
  }
}