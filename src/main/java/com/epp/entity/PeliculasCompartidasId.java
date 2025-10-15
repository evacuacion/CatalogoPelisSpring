package com.epp.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
@Embeddable
public class PeliculasCompartidasId implements Serializable{
		
		
	    private String pelicula;
	    private String remitente;
	    private String destinatario;
	    
		public String getPelicula() {
			return pelicula;
		}
		public void setPelicula(String pelicula) {
			this.pelicula = pelicula;
		}
		public String getRemitente() {
			return remitente;
		}
		public void setRemitente(String remitente) {
			this.remitente = remitente;
		}
		public String getDestinatario() {
			return destinatario;
		}
		public void setDestinatario(String destinatario) {
			this.destinatario = destinatario;
		}
		public PeliculasCompartidasId(String pelicula, String remitente, String destinatario) {
			super();
			this.pelicula = pelicula;
			this.remitente = remitente;
			this.destinatario = destinatario;
		}
		public PeliculasCompartidasId() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
		@Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (o == null || getClass() != o.getClass()) return false;
	        PeliculasCompartidasId that = (PeliculasCompartidasId) o;
	        return Objects.equals(pelicula, that.pelicula) &&
	               Objects.equals(remitente, that.remitente) &&
	               Objects.equals(destinatario, that.destinatario);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(pelicula, remitente, destinatario);
	    }
}
