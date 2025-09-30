
public class WrapperClassMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        // Integer
        Integer intObj1 = Integer.valueOf(10); // Preferred way
        Integer intObj2 = Integer.valueOf("20");
        int intValue = intObj1.intValue();
        String intString = intObj1.toString();
        int parsedInt = Integer.parseInt("30");
        System.out.println("Integer: " + intObj1 + ", " + intObj2 + ", " + intValue + ", " + intString + ", " + parsedInt);

        // Long
        Long longObj1 = Long.valueOf(100L);
        Long longObj2 = Long.valueOf("200");
        long longValue = longObj1.longValue();
        String longString = longObj1.toString();
        long parsedLong = Long.parseLong("300");
        System.out.println("Long: " + longObj1 + ", " + longObj2 + ", " + longValue + ", " + longString + ", " + parsedLong);

        // Float
        Float floatObj1 = Float.valueOf(3.14f);
        Float floatObj2 = Float.valueOf("2.71");
        float floatValue = floatObj1.floatValue();
        String floatString = floatObj1.toString();
        float parsedFloat = Float.parseFloat("1.618");
        System.out.println("Float: " + floatObj1 + ", " + floatObj2 + ", " + floatValue + ", " + floatString + ", " + parsedFloat);


        // Double
        Double doubleObj1 = Double.valueOf(2.71828);
        Double doubleObj2 = Double.valueOf("3.14159");
        double doubleValue = doubleObj1.doubleValue();
        String doubleString = doubleObj1.toString();
        double parsedDouble = Double.parseDouble("1.414");
        System.out.println("Double: " + doubleObj1 + ", " + doubleObj2 + ", " + doubleValue + ", " + doubleString + ", " + parsedDouble);

        // Byte
        Byte byteObj1 = Byte.valueOf((byte) 127);
        Byte byteObj2 = Byte.valueOf("100");
        byte byteValue = byteObj1.byteValue();
        String byteString = byteObj1.toString();
        byte parsedByte = Byte.parseByte("50");
        System.out.println("Byte: " + byteObj1 + ", " + byteObj2 + ", " + byteValue + ", " + byteString + ", " + parsedByte);

        // Short
        Short shortObj1 = Short.valueOf((short) 32767);
        Short shortObj2 = Short.valueOf("2000");
        short shortValue = shortObj1.shortValue();
        String shortString = shortObj1.toString();
        short parsedShort = Short.parseShort("1000");
        System.out.println("Short: " + shortObj1 + ", " + shortObj2 + ", " + shortValue + ", " + shortString + ", " + parsedShort);

        // Boolean
        Boolean boolObj1 = Boolean.valueOf(true);
        Boolean boolObj2 = Boolean.valueOf("false"); // Case-insensitive
        boolean boolValue = boolObj1.booleanValue();
        String boolString = boolObj1.toString();
        boolean parsedBoolean = Boolean.parseBoolean("TRUE"); // Case-insensitive
        System.out.println("Boolean: " + boolObj1 + ", " + boolObj2 + ", " + boolValue + ", " + boolString + ", " + parsedBoolean);

        // Character
        Character charObj1 = Character.valueOf('A');
        Character charObj2 = Character.valueOf('z');
        char charValue = charObj1.charValue();
        String charString = charObj1.toString();
        System.out.println("Character: " + charObj1 + ", " + charObj2 + ", " + charValue + ", " + charString);

        // Demonstrating autoboxing and unboxing
        int autoBoxedInt = intObj1; // Unboxing
        Integer unBoxedInt = autoBoxedInt; // Autoboxing
        
     // Autoboxing
        Integer myInt = 10;

        // Unboxing
        int primitiveInt = myInt;

        System.out.println("Autoboxing/Unboxing: " + autoBoxedInt + ", " + unBoxedInt);

        // Comparison using equals() (important!)
        Integer anotherIntObj1 = Integer.valueOf(10);
        System.out.println("Integer comparison (equals): " + intObj1.equals(anotherIntObj1)); // true (content comparison)
        System.out.println("Integer comparison (==): " + (intObj1 == anotherIntObj1)); // false (reference comparison)

        // hashCode()
        System.out.println("Hash code of intObj1: " + intObj1.hashCode());


	}

}
