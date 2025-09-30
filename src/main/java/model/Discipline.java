package model;

// Модель данных для дисциплин
public class Discipline {
    private int id;
    private int IdCurriculum;
    private int IdChair;
    private String NameDiscipline;
    private String Course;
    private String Semester;
    private String Lecture;
    private String Laboratory;
    private String Practical;
    private String Examen;
    private String SetOff;
    
    // Конструкторы
    public Discipline() {}
    
    public Discipline(int id, int IdCurriculum, int IdChair, String NameDiscipline, String Course, String Semester, String Lecture, String Laboratory, String Practical, String Examen, String SetOff) {
        this.id = id;
        this.IdCurriculum = IdCurriculum;
        this.IdChair = IdChair;
        this.NameDiscipline = NameDiscipline;
        this.Course = Course;
        this.Semester = Semester;
        this.Lecture = Lecture;
        this.Laboratory = Laboratory;
        this.Practical = Practical;
        this.Examen = Examen;
        this.SetOff = SetOff;
    }
    
    // Геттеры и сеттеры
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getIdCurriculum() {
        return IdCurriculum;
    }
    
    public void setIdCurriculum(int IdCurriculum) {
        this.IdCurriculum = IdCurriculum;
    }
    
    public int getIdChair() {
        return IdChair;
    }
    
    public void setIdChair(int IdChair) {
        this.IdChair = IdChair;
    }
    
    public String getNameDiscipline() {
        return NameDiscipline;
    }
    
    public void setNameDiscipline(String NameDiscipline) {
        this.NameDiscipline = NameDiscipline;
    }
    
    public String getCourse() {
        return Course;
    }
    
    public void setCourse(String Course) {
        this.Course = Course;
    }
    public String getSemester() {
        return Semester;
    }
    
    public void setSemester(String Semester) {
        this.Semester = Semester;
    }
    public String getLecture() {
        return Lecture;
    }
    
    public void setLecture(String Lecture) {
        this.Lecture = Lecture;
    }
    public String getLaboratory() {
        return Laboratory;
    }
    
    public void setLaboratory(String Laboratory) {
        this.Laboratory = Laboratory;
    }
    public String getPractical() {
        return Practical;
    }
    
    public void setPractical(String Practical) {
        this.Practical = Practical;
    }
    public String getExamen() {
        return Examen;
    }
    
    public void setExamen(String Examen) {
        this.Examen = Examen;
    }
    public String getSetOff() {
        return SetOff;
    }
    
    public void setSetOff(String SetOff) {
        this.SetOff = SetOff;
    }
    
}