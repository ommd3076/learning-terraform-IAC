import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

public class AppTest {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        int sum = a + b;
        System.out.println("Testing java application");
        System.out.println("Value of a = " + a);
        System.out.println("Value of b = " + b);
        System.out.println("Sum = " + sum);

        if (sum != 300) {
            throw new RuntimeException("Test failed: expected sum 300, got " + sum);
        }

        String appOutput = captureAppOutput();
        if (!"java application running successfully".equals(appOutput.trim())) {
            throw new RuntimeException("Test failed: unexpected App output: " + appOutput);
        }

        System.out.println("Test passed.");
    }

    private static String captureAppOutput() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8.name())) {
            System.setOut(capture);
            App.main(new String[0]);
            return buffer.toString(StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 encoding unavailable", e);
        } finally {
            System.setOut(originalOut);
        }
    }
}
