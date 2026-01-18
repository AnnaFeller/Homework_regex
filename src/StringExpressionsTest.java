
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringExpressionsTest {


    @Test
    public void matcherTrue() {
        assertTrue(StringExpressions.isTrue("true"));
        assertTrue(StringExpressions.isTrue("True"));
        assertFalse(StringExpressions.isTrue("TRue"));
        assertFalse(StringExpressions.isTrue("truetrue"));
        assertFalse(StringExpressions.isTrue("trrue"));
    }

    @Test
    public void programmingNameTest() {
        assertTrue(StringExpressions.isProgrammingName("__"));
        assertTrue(StringExpressions.isProgrammingName("abc1"));
        assertTrue(StringExpressions.isProgrammingName("lmnpr"));
        assertTrue(StringExpressions.isProgrammingName("ab_1"));
        assertTrue(StringExpressions.isProgrammingName("cd23456"));
        assertTrue(StringExpressions.isProgrammingName("_"));
        assertFalse(StringExpressions.isProgrammingName("ab c"));
        assertFalse(StringExpressions.isProgrammingName("1abc"));
        assertFalse(StringExpressions.isProgrammingName("Abc"));
        assertFalse(StringExpressions.isProgrammingName("fr#3"));
        assertFalse(StringExpressions.isProgrammingName("ab+c"));
        assertFalse(StringExpressions.isProgrammingName("lmt&"));
    }
    @Test
    public void matcherThreeDigitsNumber()
    {
        assertEquals(true, StringExpressions.isThreeDigitsNumber("123"));
        assertEquals(true, StringExpressions.isThreeDigitsNumber("905"));
        assertEquals(false, StringExpressions.isThreeDigitsNumber("1o3"));
        assertEquals(false, StringExpressions.isThreeDigitsNumber("13"));
        assertEquals(false, StringExpressions.isThreeDigitsNumber("1234"));
    }

    @Test
    public void isIPv4Test() {
        assertTrue(StringExpressions.isIPv4("1.2.3.4"));
        assertTrue(StringExpressions.isIPv4("255.0.13.40"));
        assertTrue(StringExpressions.isIPv4("0.0.0.0"));
        assertTrue(StringExpressions.isIPv4("255.255.255.255"));
        //-------------------------------------------------
        assertFalse(StringExpressions.isIPv4("256.255.255.255"));
        assertFalse(StringExpressions.isIPv4("-2.255.255.255"));
        assertFalse(StringExpressions.isIPv4("255.255.255.255."));
        assertFalse(StringExpressions.isIPv4("255.255.255"));
        assertFalse(StringExpressions.isIPv4(".56.255.255.255"));
    }

    //---------------HW--------------------------------------
    @Test
    public void isNumberTest(){
        assertTrue(StringExpressions.isNumber("4"));
        assertTrue(StringExpressions.isNumber("1342839795"));
        assertTrue(StringExpressions.isNumber("3.14"));
        assertTrue(StringExpressions.isNumber("43333.333"));
        assertTrue(StringExpressions.isNumber("-43333.333"));
        assertTrue(StringExpressions.isNumber("-4"));
        assertTrue(StringExpressions.isNumber("0"));
        assertTrue(StringExpressions.isNumber("0.2345"));
        assertTrue(StringExpressions.isNumber("-0.2345"));
        assertFalse(StringExpressions.isNumber("4..12"));
        assertFalse(StringExpressions.isNumber("4c12"));
        assertFalse(StringExpressions.isNumber("x12"));
        assertFalse(StringExpressions.isNumber("4 12"));
        assertFalse(StringExpressions.isNumber("4,12"));
        assertFalse(StringExpressions.isNumber("011"));
        assertFalse(StringExpressions.isNumber("-011"));


    }
    @Test
    void emailAddressTest()
    {
        assertTrue(StringExpressions.isEmailCoIlMailRu("t%u@12.co.il"));
        assertTrue(StringExpressions.isEmailCoIlMailRu("t#u@t.mail.ru"));
        assertTrue(StringExpressions.isEmailCoIlMailRu("12_5-6*@y.co.il"));
        assertFalse(StringExpressions.isEmailCoIlMailRu("t,u@12.co.il"));// , - disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("t u@12.co.il"));// space disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@1#2.co.il"));// after @ the symbol # disallowed
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@12.mail1ru"));// neither .co.il nor mail.ru
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@12co.il"));// neither .co.il nor mail.ru		assertFalse(StringExpressions.isEmailCoIlMailRu("ttu12.co.il"));// no @
        assertFalse(StringExpressions.isEmailCoIlMailRu("ttu@1_2.co.il"));// after @ the symbol _ disallowed
    }

}

