import java.math.BigInteger;
import java.util.Scanner;

public class RSA {
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = 17, q = 29;
        int n = p * q;
        int phi = (p - 1) * (q - 1);
        int e = 3; // ✅ Changed to a valid value (coprime with phi)

        BigInteger E = BigInteger.valueOf(e);
        BigInteger PHI = BigInteger.valueOf(phi);
        BigInteger D = E.modInverse(PHI); // Works now

        System.out.println("Public Key (e, n) = (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n) = (" + D + ", " + n + ")");

        System.out.print("Enter a number to encrypt (less than " + n + "): ");
        int message = sc.nextInt();

        BigInteger M = BigInteger.valueOf(message);
        BigInteger N = BigInteger.valueOf(n);

        BigInteger cipher = M.modPow(E, N);
        BigInteger decrypted = cipher.modPow(D, N);

        System.out.println("Encrypted message: " + cipher);
        System.out.println("Decrypted message: " + decrypted);
    }
}
