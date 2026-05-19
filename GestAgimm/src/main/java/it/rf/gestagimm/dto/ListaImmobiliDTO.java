package it.rf.gestagimm.dto;

public class ListaImmobiliDTO {
	private Long idTipoContr;
	private String comune;
	private String via;
	private Long idImmobile;
	private String descrizione;
	private Double metriQuadri;
	private Integer nVani;
	private Boolean occupato;
	private Long idCliente;
	private Integer importo;
	
	public ListaImmobiliDTO(Long idTipoContr, String comune, String via, Long idImmobile, String descrizione,
			Double metriQuadri, Integer nVani, Boolean occupato, Integer importo) {
		super();
		this.idTipoContr = idTipoContr;
		this.comune = comune;
		this.via = via;
		this.idImmobile = idImmobile;
		this.descrizione = descrizione;
		this.metriQuadri = metriQuadri;
		this.nVani = nVani;
		this.occupato = occupato;
		this.importo = importo;
	}
	public Integer getImporto() {
		return importo;
	}
	public void setImporto(Integer importo) {
		this.importo = importo;
	}
	public ListaImmobiliDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ListaImmobiliDTO(Long idTipoContr, Long idImmobile, String comune, String via, String descrizione, Double metriQuadri,
			Integer nVani, Boolean occupato, Long idCliente, String nomeCliente, String cognomeCliente,
			String cfCliente) {
		super();
		this.idTipoContr = idTipoContr;
		this.comune = comune;
		this.via = via;
		this.idImmobile = idImmobile;
		this.descrizione = descrizione;
		this.metriQuadri = metriQuadri;
		this.nVani = nVani;
		this.occupato = occupato;
		this.idCliente = idCliente;
		this.nomeCliente = nomeCliente;
		this.cognomeCliente = cognomeCliente;
		this.cfCliente = cfCliente;
	}
	public Long getIdTipoContr() {
		return idTipoContr;
	}
	public void setIdTipoContr(Long idTipoContr) {
		this.idTipoContr = idTipoContr;
	}
	public Long getIdImmobile() {
		return idImmobile;
	}
	public void setIdImmobile(Long idImmobile) {
		this.idImmobile = idImmobile;
	}
	public Long getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}
	private String nomeCliente;
	private String cognomeCliente;
	private String cfCliente;
	public String getComune() {
		return comune;
	}
	public void setComune(String comune) {
		this.comune = comune;
	}
	public String getVia() {
		return via;
	}
	public void setVia(String via) {
		this.via = via;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public Double getMetriQuadri() {
		return metriQuadri;
	}
	public void setMetriQuadri(Double metriQuadri) {
		this.metriQuadri = metriQuadri;
	}
	public Integer getnVani() {
		return nVani;
	}
	public void setnVani(Integer nVani) {
		this.nVani = nVani;
	}
	public Boolean getOccupato() {
		return occupato;
	}
	public void setOccupato(Boolean occupato) {
		this.occupato = occupato;
	}
	public String getNomeCliente() {
		return nomeCliente;
	}
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}
	public String getCognomeCliente() {
		return cognomeCliente;
	}
	public void setCognomeCliente(String cognomeCliente) {
		this.cognomeCliente = cognomeCliente;
	}
	public String getCfCliente() {
		return cfCliente;
	}
	public void setCfCliente(String cfCliente) {
		this.cfCliente = cfCliente;
	}
	
	
	
}
