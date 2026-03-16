//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1" + "\n");
        String firstName = "Ivan ";
        String middleName = "Ivanovich ";
        String lastName = "Ivanov ";
        String fullName = lastName + firstName + middleName;
        System.out.println("Ф. И. О. сотрудника - " + fullName);
        System.out.println();

        System.out.println("Задача 2" + "\n");
        String fullNameUpper = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника" +
                " для заполнения отчета — " + fullNameUpper);
        System.out.println();

        System.out.println("Задача 3" + "\n");
        String newFullName = "Мизёва Елена Валерьевна";
        char oldChar = 'ё';
        char newChar = 'е';
        String fullNameWithE = newFullName.replace(oldChar, newChar);
        System.out.println("Данные Ф. И. О. сотрудника - " + fullNameWithE);
    }
}