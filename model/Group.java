package ua.model;

public record Group(Long id, String name) implements Comparable<Group> {

    public Group {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id must be > 0");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
    }

    @Override
    public int compareTo(Group other) {
        return this.id.compareTo(other.id);
    }

    @Override
    public String toString() {
        return "Group{id=" + id + ", name='" + name + "'}";
    }
}
