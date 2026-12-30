import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args)
    {
        Actor maksimAverin = new Actor("Максим", "Аверин", Gender.MALE, 180);
        Actor marinaAleksandrova = new Actor("Марина", "Александрова", Gender.FEMALE, 161);
        Actor mariaAronova = new Actor("Мария", "Аронова", Gender.FEMALE, 165);

        Director konstantinStanislavskiy = new Director("Константин", "Станиславский",Gender.MALE,
                2);
        Director olegEfremov = new Director("Олег", "Ефремов",Gender.MALE, 2);

//        MusicalShow yuriPoteenko("Юрий Потеенко");
//        Ballet leonidYakobson("Леонид Якубсон");

//        ArrayList<Actor> operaShow = new ArrayList<>();
//        operaShow.add(maksimAverin);
//        operaShow.add(mariaAronova);
//
//        ArrayList<Actor> classicShowActors = new ArrayList<>();
//        classicShowActors.add(maksimAverin);
//
//        ArrayList<Actor> balletShow = new ArrayList<>();
//        balletShow.add(mariaAronova);
//        balletShow.add(marinaAleksandrova);

        Show classicShow = new Show("Обычный спектакль", 120, konstantinStanislavskiy, new ArrayList<>());
            classicShow.addActor(maksimAverin);
            classicShow.addActor(marinaAleksandrova);
        System.out.println("Список актёров обычно спектакля: ");
        classicShow.printActors();



        Opera opera = new Opera("Опера", 200, olegEfremov, new ArrayList<>(),"Юрий Потеенко",
                "Текст либретто",16);
            opera.addActor(maksimAverin);
            opera.addActor(mariaAronova);
        System.out.println("Список актёров оперы: ");
        opera.printActors();
        opera.printLibretto();

        opera.replaceActor(marinaAleksandrova, "Аверин");
        System.out.println("Обновленный Список актёров оперы: ");
        opera.printActors();



        Ballet ballet = new Ballet("Баллет", 150, olegEfremov, new ArrayList<>(), "Леонид Якубсон",
                "Текст либретто", "Юрий Григорович");
            ballet.addActor(mariaAronova);
            ballet.addActor(marinaAleksandrova);
            ballet.printLibretto();

        System.out.println("Список актёров баллета: ");
        ballet.printActors();
        ballet.replaceActor(maksimAverin, "Хабенский");

    }
}
//Создать трёх актеров и двух режиссёров. Также создайте одного автора музыки и одного хореографа
//Создать три спектакля: обычный, оперный и балет
//Распределить актёров по спектаклям. Используйте для этого метод добавления нового актёра в спектакль. Один актёр может участвовать в нескольких спектаклях.
//Для каждого спектакля выведите на экран список актёров.
//Замените актёра в одном из спектаклей на актёра из другого спектакля и ещё раз выведите для него список актёров.
//Попробуйте заменить в другом спектакле несуществующего актёра
//Для оперного и балетного спектакля выведите на экран текст либретто.