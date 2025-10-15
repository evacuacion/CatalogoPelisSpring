package com.epp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PeliculaDTO {
	@JsonProperty("imdbID")
    private String imdbID;

    @JsonProperty("Title")
    private String title;

    @JsonProperty("Director")
    private String director;

    @JsonProperty("Year")
    private String year;

    @JsonProperty("Runtime")
    private String runtime;

    @JsonProperty("imdbRating")
    private String rated;

    @JsonProperty("Plot")
    private String plot;

    @JsonProperty("Poster")
    private String poster;

    public String toString() {
        return "PeliculaDTO{" +
               "imdbID='" + imdbID + '\'' +
               ", titulo='" + title + '\'' +
               ", director='" + director + '\'' +
               ", anio=" + year +
               ", duracion='" + runtime + '\'' +
               ", puntuacion='" + rated + '\'' +
               ", descripcion='" + plot + '\'' +
               ", poster='" + poster + '\'' +
               '}';
    }    
	
	public PeliculaDTO(String imdbID, String title, String director, String year, String runtime, String rated,
			String plot, String poster) {
		super();
		this.imdbID = imdbID;
		this.title = title;
		this.director = director;
		this.year = year;
		this.runtime = runtime;
		this.rated = rated;
		this.plot = plot;
		this.poster = poster;
	}

	public String getImdbID() {
		return imdbID;
	}

	public void setImdbID(String imdbID) {
		this.imdbID = imdbID;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public String getRuntime() {
		return runtime;
	}

	public void setRuntime(String runtime) {
		this.runtime = runtime;
	}

	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getPlot() {
		return plot;
	}
	public void setPlot(String plot) {
		this.plot = plot;
	}
	public String getPoster() {
		return poster;
	}
	public void setPoster(String poster) {
		this.poster = poster;
	}
	public String getRated() {
		return rated;
	}
	
	public void setRated(String rated) {
		this.rated=rated;
	}
	
	public PeliculaDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

}
