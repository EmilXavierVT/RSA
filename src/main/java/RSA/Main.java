package RSA;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Scanner;

public class Main {
    static final long MAX_SAFE_MODULUS = 3_037_000_499L;

    public static void main(String[] args) {
        int p = 9067;
        int q = 9091;
        int n = p * q;
        int eulersTotient = (p - 1) * (q - 1);
        int e = gcd(eulersTotient);
        int d = findD(e, eulersTotient);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Bob! enter your message here:");

        String msg = scanner.nextLine();

       // String msg = "HELLO! This is a longer message with Danish letters: æ, ø and å.";
        long[] encrypted = encryptMessage(msg, e, n);
        String decrypted = decryptMessage(encrypted, d, n);

        System.out.println("e = " + e + ", phi = " + eulersTotient);
        System.out.println("Bob's message: " + msg);
//        System.out.println("What Eva sees: " + Arrays.toString(encrypted));
        System.out.println("Alice receives: " + decrypted);
    }

    public static long[] encryptMessage(String message, int e, int n) {
        if (n <= 255) {
            throw new IllegalArgumentException("n must be greater than 255 to encrypt every byte value");
        }

        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        long[] encrypted = new long[bytes.length];

        // Encrypt each UTF-8 byte as a separate RSA block.
        for (int i = 0; i < bytes.length; i++) {
            int value = Byte.toUnsignedInt(bytes[i]);
            encrypted[i] = encrypt(value, e, n);
        }
        
        // Store each encrypted number as 8 bytes.
        ByteBuffer buffer = ByteBuffer.allocate(encrypted.length * Long.BYTES);

        for (long number : encrypted) {
            buffer.putLong(number);
        }

// Represent those bytes as printable text.
        String encryptedText = Base64.getEncoder()
                .encodeToString(buffer.array());

        System.out.println("What Eva sees: " + encryptedText);

        return encrypted;
    }

    public static String decryptMessage(long[] encrypted, int d, int n) {
        byte[] decrypted = new byte[encrypted.length];

        for (int i = 0; i < encrypted.length; i++) {
            decrypted[i] = (byte) decrypt(encrypted[i], d, n);
        }

        // Restore all bytes before decoding characters that use multiple bytes.
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    private static long modPow(long base, long exponent, long modulus) {

        if (exponent <0){
            throw new IllegalArgumentException("exponent skal være positiv");
        }

        if (modulus<1 || modulus>MAX_SAFE_MODULUS){
            throw new IllegalArgumentException("modulud skal være mellem 1 og "+ MAX_SAFE_MODULUS);
        }

        if (base<0){
            throw new IllegalArgumentException("base skal være positiv");
        }

        long result = 1% modulus;
        base = base % modulus;

        while (exponent>0){
            if (exponent %2==1){
                result=(result*base)%modulus;
            }

            base =(base*base)%modulus;

            exponent =exponent/2;
        }
        return result;


    }
    static int findD(int e, int phi) {
        for (int d = 1; d < phi; d++) {
            if (((long) e * d) % phi == 1) {
                return d;
            }
        }

        throw new IllegalArgumentException("e and phi must be coprime");
    }

    public static long encrypt(long message, int e, int n){


       return modPow(message, e, n);
    }


    public static long decrypt(long cipher, int d, int n){

       return modPow(cipher, d, n);
    }

        public static int gcd(int phi){

//        Random rdn = new Random();
//        int random = rdn.nextInt(0,phi-1);
        for(int i=2; i <phi;i++){

            int a = i;
            int b = phi;

            while(b != 0){
                int remainder = a % b;
                a = b;
                b = remainder;
            }

            if(a==1){return i;}


        }
        return 0;

        }
}


//        byte[] bytes = msg.getBytes();
//        StringBuilder binary = new StringBuilder();
//        for (byte b : bytes)
//        {
//            int val = b;
//            for (int i = 0; i < 8; i++)
//            {
//                binary.append((val & 128) == 0 ? 0 : 1);
//                val <<= 1;
//            }
//            binary.append(' ');
//        }
//        System.out.println("'" + msg + "' to binary: " + binary);
