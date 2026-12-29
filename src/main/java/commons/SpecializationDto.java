package commons;

public class SpecializationDto {

    private final Integer id;
    private final String name;

    public SpecializationDto(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
