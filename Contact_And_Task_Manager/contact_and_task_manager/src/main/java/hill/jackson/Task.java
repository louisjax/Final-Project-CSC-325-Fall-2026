package hill.jackson;

public class Task extends Item{
    private String name;
    private String description;
    private Boolean is_completed;

    public Task(String name, String description, Boolean b) {
        setName(name);
        setDescription(description);
        setBoolean(b);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public void setBoolean(Boolean b) {
        this.is_completed = b;
    }

    public Boolean getBoolean() {
        return this.is_completed;
    }

    public void complete() {
        setBoolean(true);
    }

    public String build() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getName() + "<->");
        sb.append(this.getDescription() + "<->");
        sb.append(this.getBoolean() + "<->");

        return sb.toString();
    }

    @Override 
    public String toString() {
        return this.name + " | " + this.description + " | " + this.is_completed;
    }
}
