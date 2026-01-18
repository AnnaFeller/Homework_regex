public class HtmlBuilder {

    public static String buildList(String[] items) {
        if (items == null || items.length == 0) return "<ul></ul>";

        StringBuilder sb = new StringBuilder();
        sb.append("<ul>\n");
        for (String item : items) {
            sb.append("  <li>").append(item).append("</li>\n");
        }
        sb.append("</ul>");
        return sb.toString();
    }

    // Для теста
    public static void main(String[] args) {
        String[] items = {"milk", "butter", "bread"};
        System.out.println(buildList(items));
    }
}
