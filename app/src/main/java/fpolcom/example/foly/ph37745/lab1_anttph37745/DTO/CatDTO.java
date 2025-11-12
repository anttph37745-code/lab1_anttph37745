package fpolcom.example.foly.ph37745.lab1_anttph37745.DTO;

public class CatDTO {
    int id;
    String name;

    public CatDTO() {
    }

    public CatDTO(int id, String name) {
        this.id = id;
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
