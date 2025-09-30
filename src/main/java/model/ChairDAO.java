package model;

import java.util.Date;

// Модель данных кафедры
public class ChairDAO {
    private int id;
    private int IdFaculty;
    private String NameChair; // переименовано для логики
    private String ShotNameChair;

    private String disciplineTitle;
    private String facultyName; // лучше назвать facultyId, но оставлю как есть

    // Конструкторы
    public ChairDAO() {}

    public ChairDAO(int id, int IdFaculty, String NameChair, String ShotNameChair) {
        this.id = id;
        this.IdFaculty = IdFaculty;
        this.NameChair = NameChair;
        this.ShotNameChair = ShotNameChair;
      
    }

    // Геттеры и сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdFaculty() {
        return IdFaculty;
    }

    public void setIdFaculty(int IdFaculty) {
        this.IdFaculty = IdFaculty;
    }

    public String getNameChair() {
        return NameChair;
    }

    public void setNameChair(String NameChair) {
        this.NameChair = NameChair;
    }

    public String getShotNameChair() {
        return ShotNameChair;
    }

    public void setShotNameChair(String ShotNameChair) {
        this.ShotNameChair = ShotNameChair;
    }

   

    public String getDisciplineTitle() {
        return disciplineTitle;
    }

    public void setDisciplineTitle(String disciplineTitle) {
        this.disciplineTitle = disciplineTitle;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    // Метод setExtraField, если нужен, можно оставить или убрать
    public void setExtraField(String param1, String param2) {
        // Реализуйте по необходимости
    }
}