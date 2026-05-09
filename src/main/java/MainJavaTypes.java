public class MainJavaTypes {
    public static void  main(String[] args)
    {
        System.out.println("Hallo Java");

        //primitive type
        //целые числа

        int a = 5; // a-> [][][][][] 4 Byte
        byte b = 127; // b-> [] 1 Byte
        short c = 34; // c-> [][] 2 Byte
        char n = '%'; // character n-> [][]
        long m = 2149000000L; // m -> 8*[] byte


        //Дробные числа

        double t = 34.4; // t-> 8*[] byte
        float g = 3.4F; // g-> [][][][]

        boolean x = true; // x-> []

        // Reference

        String s = "Hello Java";

        int k = 8;

        int h = k;

        String str = "Hallo";
        String str1 = str;
        String str2 = str1;

        System.out.println("str= Hallo:");
        System.out.println("str= " + str);
        System.out.println("str1= " + str1);
        System.out.println("str2= " + str2);
        System.out.println(" ");

        str = "Bye";

        System.out.println("str= Bye:");

        System.out.println("str= " + str);
        System.out.println("str1= " + str1);
        System.out.println("str2= " + str2);
        System.out.println(" ");
        System.out.println(" ");

        str2 = str;
        System.out.println("str2= str:");
        System.out.println("str= " + str);
        System.out.println("str1= " + str1);
        System.out.println("str2= " + str2);

        str1 = null;

     }
}
