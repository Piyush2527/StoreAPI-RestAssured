package pojo;

public class Geolocation {
	private String lat;
	private String lonng;
	
	//Constructor
	public Geolocation(String lat,String lonng) {
		this.lat=lat;
		this.lonng=lonng;
	}

	//Getters and Setters
	public String getLat() {
		return lat;
	}

	public void setLat(String lat) {
		this.lat = lat;
	}

	public String getLonng() {
		return lonng;
	}

	public void setLonng(String lonng) {
		this.lonng = lonng;
	}
	
	
	
	
}
