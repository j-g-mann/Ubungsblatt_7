package h3;

public class Mensch {
	
	String name;
	int gebJahr, alter;
	
	
	public void setName(String n) {
		name = n;
	}
	
	public void setGebJahr(int y) {
		gebJahr = y;
	}
	
	public void setAlter() {
		alter = 2025 - gebJahr;
	}
	
	public String getName() {
		return name;
	}
	
	public int getGebJahr() {
		return gebJahr;
	}
	
	public int getAlter() {
		return alter;
	}

}
