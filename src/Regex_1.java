import java.util.Arrays;

public class Regex_1 {

//    str.matches(regex)

    public static void main(String[] args){
        System.out.println("1233345".matches("\\d+")); //если есть только цифры(проверяет)
        System.out.println("asdaesd".matches("\\D+"));//если нет цифр(проверяет)
        String[] strs = "a,b; c".split("[,;\\s]+");//\\s =пробел использует для заменны символов б если есть несколько то добвить +
        System.out.println(Arrays.toString(strs));
        System.out.println("abc12bc".replaceAll("\\d+","!"));//заменяет
        System.out.println("abc12bc".replaceFirst("\\d","!"));//заменяет первое
        System.out.println("ASD".matches("\\p{Upper}+"));
        System.out.println("ASD".matches("[A-Z]+"));



    }
}
