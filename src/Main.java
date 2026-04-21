public class Main {
    public static void main(String[] args) {
        Container container = new Container();

        container.add(10);
        container.add(20);
        container.add(30);

        System.out.println(container.get(1));

        container.delete(20);

        System.out.println(container.get(1));

        System.out.println(container.getSize());
    }
}
