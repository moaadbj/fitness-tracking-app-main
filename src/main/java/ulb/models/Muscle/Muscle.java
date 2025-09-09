package ulb.models.Muscle;

public class Muscle {

    private int id;

    private String name;

    public Muscle(String name) { this.setName(name); }

    public Muscle(int id, String name) {
        this(name);
        this.setId(id);
    }

    public int getId() { return this.id; }

    public String getName() { return this.name; }

    public boolean equals(Muscle tmp) { return this.name.equals(tmp.name); }

    public void setId(final int newId) throws IllegalArgumentException {
        if (newId <= 0) {
            throw new IllegalArgumentException("The id must be a positive integer.");
        }
        this.id = newId;
    }

    public boolean equals(String muscleName) { return this.name.equals(muscleName); }

    private void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }
}
