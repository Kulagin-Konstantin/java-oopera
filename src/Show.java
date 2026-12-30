import java.util.ArrayList;

public class Show { //спектакль
    String title; //название
    int duration; //длительность в минутах
    Director director; //режиссёр
    ArrayList<Actor> listOfActors; //список актёров

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printDirectorInfo() {
        System.out.println("Режиссёр: "+ director);
    }

    public void printActors() {
        if(listOfActors != null) {
            System.out.println("Список всех актёров: ");
            for (Actor actor : listOfActors) {
                System.out.println(actor);
            }
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Данный актер уже добавлен.");
        } else {
            listOfActors.add(actor);
            System.out.println(actor + " успешно добавлен!");
        }
    }

    public void replaceActor(Actor newActor, String surname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if(listOfActors.get(i).surname.equals(surname)) {
                listOfActors.set(i,newActor);
                return;
            }
        }
        System.out.println("Данного актёра нет в списках.");
    }

}

/*Заменить одного актёра в спектакле на другого (на вход подаётся объект нового актёра и фамилия того, которого он заменяет).
Если актёр с такой фамилией отсутствует, должно выводиться предупреждающее сообщение. Порядок актёров в списке значения не имеет.
Заменить одного актёра в спектакле на другого. Здесь могут быть разные варианты реализации.
Можно найти актёра для замены, удалить его из списка с помощью метода remove класса ArrayList,
а затем добавить нового в конец списка. А можно сразу обновить актёра на том же месте, используя метод !!set!!
*/