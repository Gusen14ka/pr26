class Base {
    final void showMessage() { // final-метод
        System.out.println("Это финальный метод");
    }
}

final class Derived extends Base {
    // Попытка переопределить final-метод вызовет ошибку компиляции
    /*
    void showMessage() {  
        System.out.println("Пытаемся переопределить"); 
    }
    */
}

// Попытка создать подкласс вызовет ошибку компиляции
/*
class SubClass extends Derived {}
*/


public class Main {
    public static void main(String[] args) {
        Derived c = new Derived();
        c.showMessage(); // вызов метода родителя
    }
}
