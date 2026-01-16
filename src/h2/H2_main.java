package h2;

public class H2_main {

    private static long[] cache = new long[1000];

    public static void main(String[] args) {
       
        benchmark(40);
    }

    public static void benchmark(int n) {
     
        long startA = System.nanoTime();
        long resA = fibonacci(n);
        long endA = System.nanoTime();
        System.out.println("Result (fibonacci): " + resA);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (endA - startA));

    
        long startB = System.nanoTime();
        long resB = fibonacciCached(n);
        long endB = System.nanoTime();
        System.out.println("Result (fibonacciCached): " + resB);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (endB - startB));

      
        long startC = System.nanoTime();
        long resC = fibonacciIterative(n);
        long endC = System.nanoTime();
        System.out.println("Result (fibonacciIterative): " + resC);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (endC - startC));
    }

    public static long fibonacci(int n) {
        if (n <= 2) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n <= 2) return 1;
        
       
        if (n < cache.length && cache[n] != 0) {
            return cache[n];
        }
        
        long result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
      
        if (n < cache.length) {
            cache[n] = result;
        }
        
        return result;
    }

    public static long fibonacciIterative(int n) {
        if (n <= 2) return 1;
        long a = 1, b = 1, fib = 1;
        for (int i = 3; i <= n; i++) {
            fib = a + b;
            a = b;
            b = fib;
        }
        return fib;
    }
}