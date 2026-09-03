public class Main {
    public static void main(String[] args) {
        double rubles = 30002.7;
        double rateUSD = 78.5;
        double dollars = rubles / rateUSD;
        System.out.println("У вас на счету " + rubles + " рублей." + " В долларах это " + dollars + " долларов.Так держать!");
        //Задание 2
        String weather = "Дождь";
        if (weather.equals("Дождь")) {
            System.out.println("Беру с собой зонт");
        } else {
            System.out.println("Иду налегке");
        }
        System.out.println("Люблю гулять!");
        int eggs=5;
        if (eggs>3){
            System.out.println("Рекоендую пригтовить омлет.");
        } else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита!");


    }
}