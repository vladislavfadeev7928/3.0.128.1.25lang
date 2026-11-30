
Упражнение 1.1.
Программа для преобразования галлонов в литры .
Назовите этот файл GalToLit.java.
*/
class GalToLit {
public static void main(String[] args) {
 // хранит количество галлонов
 // хранит результат преобразования в литры
 // начать с 10 галлонов
 // преобразование в литры
  double gallons;
  // Изменения
  double liters;
  gallons = 10;
  liters = gallons * 3.7854;
  System.out.println(gallons + " галлонов соответствует " + liters + " литрам.");
 }
}