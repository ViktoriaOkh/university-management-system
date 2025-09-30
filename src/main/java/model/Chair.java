package model;

public class Chair {
    private int id;
    private int idFaculty;
    private String nameChair;
    private String shortNameChair; // Исправлено на shortNameChair
    
    // Конструкторы
    public Chair() {}
    
    public Chair(int id, int idFaculty, String nameChair, String shortNameChair) {
        this.id = id;
        this.idFaculty = idFaculty;
        this.nameChair = nameChair;
        this.shortNameChair = shortNameChair;
    }
    
    // Геттеры и сеттеры
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getIdFaculty() {
        return idFaculty;
    }
    
    public int getIdDiscipline() {
        return idFaculty;
    }
    
    public void setIdFaculty(int idFaculty) {
        this.idFaculty = idFaculty;
    }
    
    public String getNameChair() {
        return nameChair;
    }
    
    public void setNameChair(String nameChair) {
        this.nameChair = nameChair;
    }
    
    public String getShortNameChair() { // Исправлено на getShortNameChair
        return shortNameChair;
    }

    public void setShortNameChair(String shortNameChair) { // Исправлено на setShortNameChair
        this.shortNameChair = shortNameChair;
    }
 // Добавьте в класс Chair
    private String facultyName; // для отображения названия факультета

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    
	public void setExtraField(String string, String string2) {
		// TODO Auto-generated method stub
		
	}
}
