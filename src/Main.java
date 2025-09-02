public class Main {
    public static void main(String[] args) {
        int priceTicket = 15_000;
        // стоимость билета
        int BonusRubles = 20;
        //количество рублей для одной мили
        int numberMiles = priceTicket / BonusRubles;
        // итоговое число начисленных миль
        System.out.println("Вам начислено: " + numberMiles + " бонусных миль");
    }
}