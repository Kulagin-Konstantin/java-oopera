import java.util.Objects;

public class Actor extends Person {
    int height; //рост

    public Actor(String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    @Override
    public String toString() {
        return "Actor{"
                + "name='" + name + "', "
                + "surname='" + surname +"', "
                + "height=(" + height + ")"
                + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return Objects.equals(name, actor.name) &&
                Objects.equals(surname, actor.surname) &&
                (height == actor.height);
    }

    @Override
    public int hashCode() {
        int hash = 17;
        if (name != null) {
            hash = hash + name.hashCode();
        }
        hash = hash * 31;

        if (surname != null) {
            hash = hash + surname.hashCode();
        }
        hash = hash * 31;
        hash = (hash + height)* 31;

        return hash;

    }

}
