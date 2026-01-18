import com.sun.source.tree.BreakTree;

public class StringExpressions {
        public static boolean isTrue(String string) {

            return string.matches("[tT]rue");
        }


        public static boolean isProgrammingName(String string) {
            // TODO Auto-generated method stub
            return string.matches("^[_a-z][_A-Za-z0-9]*$");
        }


        public static boolean isThreeDigitsNumber(String string) {
            // TODO Auto-generated method stub
            return string.matches("^\\d{3}$");
        }


        public static boolean isIPv4(String string) {
            String gr1 = "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)";//0-255
            String rex = String.format("((%s)\\.){3}(%s)", gr1, gr1);
//		String rex = String.format("((%1$s)\\.){3}(%1$s)", gr1);
            return string.matches(rex);
        }

//-----HW------------------
    public static boolean isNumber(String string){
        if(string == null)
            return false;
        return string.matches("-?(0|[1-9]\\d*)(\\.\\d+)?");

    }
    public static boolean isEmailCoIlMailRu(String s) {
        if (s == null) return false;
        return s.matches("[^\\s,]+@[a-zA-Z0-9-]+(\\.co\\.il|\\.mail\\.ru)");
    }






















    }
//[] \\w *

//[^\s,]+ один или больше любых символов,кроме пробелов и запятых


