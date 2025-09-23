//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println((" Задача 1 "));

        byte cat = 1;
        System.out.println("Значение переменной cat с типом byte равно " + cat);

        short apple = 1000;
        System.out.println("Значение переменной apple  с типом short равно " + apple);

        int mouse = 100000;
        System.out.println("Значение переменной mouse  с типом  int равно " + mouse);

        long money = 10000000L;
        System.out.println("Значение переменной money с типом long равно " + money);

        float pen = 10.36f;
        System.out.println("Значение переменной pen с типом float равно " + pen);

        double air = 43.3565262689;
        System.out.println("Значение переменной air с типом double равно " + air);


        System.out.println(" Задача 2 ");

        float type = 27.12f;
        long red = 987678965549L;
        double green = 2.786;
        short one = 569;
        int balance = -159;
        int shot = 27897;
        byte age = 67;


        System.out.println(" Задача 3 ");

        byte teacherLP = 23;
        byte teacherAS = 27;
        byte teacherEA = 30;
        int list = 480;

        int rachet = list / (teacherAS + teacherEA + teacherLP);
        System.out.println("На каждого ученика рассчитано " + rachet + " листов бумаги");


        System.out.println(" Задача 4 ");

       byte speed = 16 / 2;

       int bottle1 = speed * 20;
       System.out.println("За 20 минут машина произвела " + bottle1 + " штук бутылок");

       int bottle2 = speed * ( 60 * 24 );
       System.out.println("За сутки машина произвела " + bottle2 + " штук бутылок");

       int bottle3 = speed * ( 60 * 24 * 3 );
       System.out.println("За 3 дня машина произвела " + bottle3 + " шиук бутылок");

       int bottle4 = speed * ( 60 * 24 * 30);
       System.out.println("За месяц машина произвела " + bottle4 + " штук бутылок");


        System.out.println(" Задача 5 ");

        int bankWhite = 2;
        int bankBrown = 4;

        int classes = 120 / ( bankWhite + bankBrown );

        bankWhite = bankWhite * classes;
        bankBrown = bankBrown * classes;

        System.out.println("В школе, где " + classes + " классов, нужно " + bankWhite + " белой краски и " + bankBrown + " банок коричневой краски");


        System.out.println(" Задача 6 ");

        int banana = 80;
        int milk = 105;
        int iceCream = 100;
        int agg = 70;

        double receptInG = 5 * banana + 2 * milk + 2 * iceCream + 4 * agg;
        double receptInKG = receptInG / 1000;

        System.out.println("Вес завтрака " + receptInG + " грамм, или " + receptInKG + " килограмм");

        System.out.println(" Задача 7 ");

        float weight = 7f;
        float weightLoss1 = 250 / 1000f;
        float weightLoss2 = 500 / 1000f;

        float dayW1 = weight / weightLoss1;
        float dayW2 = weight / weightLoss2;
        float dayMiddle = ( dayW1 + dayW2 ) / 2;

        System.out.println("Потребуется " + dayW1 + " дней если худеть по 250 грамм, или " + dayW2 + " дней если худеть по 500 грамм. В среднем займёт " + dayMiddle + " дней на похудение");


        System.out.println(" Задача 8 ");

        int masha = 67760;
        float mashaUp = masha * 1.1f;
        int yearM = masha * 12;
        float yearMUp = mashaUp * 12f;
        float differenceM = yearMUp - yearM;

        System.out.println("Маша теперь получает " + mashaUp + " рублей. Годовой доход вырос на " + differenceM + " рублей");

        int denis = 83690;
        float denisUp = denis * 1.1f;
        int yearD = denis * 12;
        float yearDUp = denisUp * 12f;
        float differenceD = yearDUp - yearD;

        System.out.println("Денис теперь получает " + denisUp + " рублей. Годовой доход вырос на " + differenceD + " рублей");

        int kris = 76230;
        float krisUp = kris * 1.1f;
        int yearK = kris * 12;
        float yearKUp = krisUp * 12f;
        float differenceK = yearKUp - yearK;

        System.out.println("Кристина теперь получает " + krisUp + " рублей. Годовой доход вырос на " + differenceK + " рублей");


















    }
}