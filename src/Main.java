public class Main {
    public static void main(String[] args) {
        Controller controller=new Controller();
        MainController mainController=new MainController(controller);
        controller.addWepon(mainController);
        helicopter helicopter1=new helicopter(controller);
        controller.addWepon(helicopter1);
        controller.addWepon(new Tank(controller));
        controller.addWepon(new Submarine(controller));

    }
}
