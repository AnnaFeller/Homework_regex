import java.util.regex.Matcher;
import java.util.regex.Pattern;


    public class Pattern_Matcher {


        public static void main(String[] args) {
            String str = "Don't trouble trouble untill trouble troubles you";
            String rex = "[tT]rouble\\w*";// Ttrouble......
            System.out.println(str.matches(rex));
            System.out.println("troublefgdgsdg".matches(rex));
            Pattern p = Pattern.compile(rex);//Pattern — «шаблон поиска»
            Matcher m = p.matcher(str);//Matcher — «поисковик»
            while (m.find()) {
                System.out.println("Found: " + m.group()+" " + m.start() + "..." + m.end());
            }

            //m.group()	найденный кусок текста,m.start() индекс начала,m.end() индекс конца
            String rr = "abc";
            Pattern p1 = Pattern.compile(rr, Pattern.CASE_INSENSITIVE);//игнорирует регистр
            System.out.println(p1.matcher("abc").matches());
            System.out.println(p1.matcher("ABC").matches());
            /*
             * Флаг Когда нужен CASE_INSENSITIVE почти всегда MULTILINE работа с логами
             * DOTALL многострочный текст COMMENTS сложные regex UNICODE_CASE кириллица,
             * языки UNICODE_CHARACTER_CLASS международный ввод LITERAL безопасный поиск
             * CANON_EQ экзотика UNIX_LINES Unix-файлы
             *
             */


//            Pattern.CASE_INSENSITIVE   // игнор регистра
//            Pattern.MULTILINE         // ^ и $ для многострочного текста
//            Pattern.DOTALL            // . видит перенос строки
//            Pattern.COMMENTS          // можно писать комментарии в regex
//            Pattern.UNICODE_CASE      // языки, кириллица
//            Pattern.UNICODE_CHARACTER_CLASS // международные символы
        }


    }


