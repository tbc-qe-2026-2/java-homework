package ge.tbc.testautomation.runners;

import ge.tbc.testautomation.annotationsAndStreams.Analyzable;
import ge.tbc.testautomation.annotationsAndStreams.VariableNameAnnotation;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        Field[] fields = Analyzable.class.getDeclaredFields();

        Predicate<Field> nameMatches = field -> {
            VariableNameAnnotation annotation = field.getAnnotation(VariableNameAnnotation.class);
            return annotation != null
                    && annotation.name().equals(capitalize(field.getName()));
        };

        List<Field> matching = Arrays.stream(fields)
                .filter(nameMatches)
                .toList();

        List<Field> notMatching = Arrays.stream(fields)
                .filter(nameMatches.negate())
                .toList();

        System.out.println("Matching:");
        matching.forEach(f -> System.out.println("  " + f.getName()));

        System.out.println("Not matching:");
        notMatching.forEach(f -> System.out.println("  " + f.getName()));

        // 7) გამოუყენებელი ცვლადები, warning-ის გარეშე
        @SuppressWarnings("unused") int unusedNumber = 42;
        @SuppressWarnings("unused") String unusedText = "hello";
        @SuppressWarnings("unused") double unusedDecimal = 3.14;
        @SuppressWarnings("unused") boolean unusedFlag = true;
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
