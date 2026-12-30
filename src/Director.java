public class Director extends Person {
    int numberOfShows; //количество поставленных спектаклей

    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return "Director{"
                + "name='" + name + "', "
                + "surname='" + surname + "'."
                + "}";
    }



}


/*@Override
public String toString() {
    return "Address{" // имя класса
            + "city='" + city + "', " // поле1='значение1'
            + "street='" + street + "', " // поле2='значение2'
            + "houseNumber=" + houseNumber // поле3=значение3
            + "}";
}*/