public class RestaurantOrder {

    public static int calculateTotal(String order) {
        if (order == null || order.isEmpty()) return 0;

        int total = 0;
        String[] items = order.split(",\\s*"); // "\\s*" убирает пробел после запятой

        for (String item : items) {
            String[] parts = item.split(":");
            if (parts.length == 2) {
                try {
                    int price = Integer.parseInt(parts[1]); // берём число
                    total += price;
                } catch (NumberFormatException e) {
                }
            }
        }

        return total;
    }

    public static void main(String[] args) {
        String order = "Soup_bouyabese:20, Soup_bouyabese:20, Machete_steak:100, Coffee_espresso:10, Croisan:12";
        System.out.println(calculateTotal(order));
    }
}
