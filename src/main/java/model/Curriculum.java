package model;

public class Curriculum {
    private int id;
    private String academicYear;
    private String speciality;  // Исправлено с specialization на speciality
    private String qualification;
    private String formEducation;  // Исправлено с educationForm на formEducation
    private String nameCurriculum;  // Исправлено с planName на nameCurriculum
    private String course;
    
    // Конструкторы
    public Curriculum() {}
    
    public Curriculum(int id, String academicYear, String speciality, String qualification, 
                     String formEducation, String nameCurriculum, String course) {
        this.id = id;
        this.academicYear = academicYear;
        this.speciality = speciality;
        this.qualification = qualification;
        this.formEducation = formEducation;
        this.nameCurriculum = nameCurriculum;
        this.course = course;
    }
    
    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    
    public String getSpeciality() { return speciality; }  // Исправлено
    public void setSpeciality(String speciality) { this.speciality = speciality; }  // Исправлено
    
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    
    public String getFormEducation() { return formEducation; }  // Исправлено
    public void setFormEducation(String formEducation) { this.formEducation = formEducation; }  // Исправлено
    
    public String getNameCurriculum() { return nameCurriculum; }  // Исправлено
    public void setNameCurriculum(String nameCurriculum) { this.nameCurriculum = nameCurriculum; }  // Исправлено
    
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}