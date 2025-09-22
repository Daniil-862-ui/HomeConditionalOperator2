//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        System.out.println("Задача 1:");
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Для вашей OS, к сожалению, приложение еще не разработанно");
        }

        //Задача 2
        System.out.println("--------------------");
        System.out.println("Задача 2:");
        int clientDeviceYear = 2005;
        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Для вашей OS, к сожалению, приложение еще не разработанно");
        }

        //Задача 3
        System.out.println("--------------------");
        System.out.println("Задача 3:");
        int year = 20001;
        if (year <= 1584) {
            System.out.println("Год должен быть больше 1584");
            return;
        }
        boolean isLeapYear;
        if (year % 400 == 0) {
            isLeapYear = true;
        } else if (year % 100 == 0) {
            isLeapYear = false;
        } else if (year % 4 == 0) {
            isLeapYear = true;
        } else {
            isLeapYear = false;
        }
        if (isLeapYear) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }

        //Задача 4
        System.out.println("--------------------");
        System.out.println("Задача 4:");
        int deliveryDistance = 75;
        int deliveryDays = 1;
        if (deliveryDistance >= 0 && deliveryDistance <= 20) {
            System.out.println("Доставка в пределах 20 км занимает: " + deliveryDays + " день");
        } else if (deliveryDistance > 20 && deliveryDistance < 60) {
            deliveryDays += 1;
            System.out.println("Доставка в пределах от 20 км до 60 км км занимает: " + deliveryDays + " дня");
        } else if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            deliveryDays += 2;
            System.out.println("Доставка в пределах 20 км занимает: " + deliveryDays + " дня");
        } else if (deliveryDistance >= 100) {
            System.out.println("Свыше 100 км доставки нет!");
        } else {
            System.out.println("Ошибка расчетов, проверьть правильность указанного расстояния");
        }

        //Задача 5
        System.out.println("--------------------");
        System.out.println("Задача 5:");
        int monthNumber = 12;
        String seasonName = "";
        String monthName = "";

        if (monthNumber > 12 || monthNumber < 0) {
            System.out.println("Такой месяц еще не существует =(");
            return;
        }
        switch (monthNumber) {
            case 12:
                monthName = "Декабрь";
                seasonName = "Зимний сезон";
                break;
            case 1:
                monthName = "Январь";
                seasonName = "Зимний сезон";
                break;
            case 2:
                monthName = "Февраль";
                seasonName = "Зимний сезон";
                break;
            case 3:
                monthName = "Март";
                seasonName = "Весенний сезон";
                break;
            case 4:
                monthName = "Апрель";
                seasonName = "Весенний сезон";
                break;
            case 5:
                monthName = "Май";
                seasonName = "Весенний сезон";
                break;
            case 6:
                monthName = "Июнь";
                seasonName = "Летний сезон";
                break;
            case 7:
                monthName = "Июль";
                seasonName = "Летний сезон";
                break;
            case 8:
                monthName = "Август";
                seasonName = "Летний сезон";
                break;
            case 9:
                monthName = "Сентябрь";
                seasonName = "Осенний сезон";
                break;
            case 10:
                monthName = "Октябрь, у ученика день рождения!";
                seasonName = "Осенний сезон";
                break;
            case 11:
                monthName = "Ноябрь";
                seasonName = "Осенний сезон";
                break;
            default:
                System.out.println("Такой месяц еще не существует =(");
        }
        System.out.println("Месяц: " + monthName);
        System.out.println("Сезон: " + seasonName);
        System.out.println("--------------------");
    }
}