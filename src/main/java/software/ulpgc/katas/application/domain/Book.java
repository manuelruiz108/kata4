package software.ulpgc.katas.domain;

public record Book(String id, String title, String author) {
    public Book validate() {
        if (title == null || title.isBlank() || author == null || author.isBlank()) {
            throw new IllegalArgumentException("El título y el autor son obligatorios");
        }
        return this;
    }

    public Book withId(String id) {
        return new Book(id, title.trim(), author.trim());
    }
}